package com.deciderhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import com.deciderhub.model.*;
import com.deciderhub.repository.*;
import com.deciderhub.service.NotificationService;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

@Controller
public class HubController {
    private final UserRepository userRepo;
    private final ContentRepository contentRepo;
    private final InteractionRepository interactionRepo;
    private final PasswordEncoder passwordEncoder;
    private final NotificationService notificationService;

    @Value("${app.admin.email}")
    private String adminEmail;

    @Value("${app.admin.password}")
    private String adminPassword;

    public HubController(UserRepository userRepo, ContentRepository contentRepo,
                         InteractionRepository interactionRepo, PasswordEncoder passwordEncoder,
                         NotificationService notificationService) {
        this.userRepo = userRepo;
        this.contentRepo = contentRepo;
        this.interactionRepo = interactionRepo;
        this.passwordEncoder = passwordEncoder;
        this.notificationService = notificationService;
    }

    @PostConstruct
    public void seedInitialData() {
        AppUser admin = userRepo.findByEmailIgnoreCase(adminEmail).orElseGet(AppUser::new);
        admin.setName("Admin");
        admin.setEmail(adminEmail);
        admin.setPassword(passwordEncoder.encode(adminPassword));
        admin.setRole("ADMIN");
        userRepo.save(admin);

        if (contentRepo.count() == 0) {
            ContentItem s = new ContentItem();
            s.setType("SCRIPT");
            s.setIdentityTag("📜 SCRIPT #01 · KANNADA SLANG & BUS STOP");
            s.setTitleEn("🚌 \"BA MAGA NINE AYTHE\" & The Transit Board");
            s.setTitleHi("🚌 \"बा मगा नाइन आयथे\" और ट्रांजिट बोर्ड");
            s.setBodyEn("Why a friendly Bengaluru street phrase on a modern teal bus shelter turns an ordinary 5-minute wait into a life philosophy.");
            s.setBodyHi("बेंगलुरु का एक प्यारा मुहावरा कैसे 5 मिनट के इंतज़ार को जीवन दर्शन में बदल देता है।");
            s.setDepthLore("At the Ba Maga Nine Aythe shelter, NEXT BUS: THE FLOW [5 mins] and DESTINATION: DECIDER HUB [3 mins] symbolize choosing clarity over chaos.");
            s.setPerspectiveNotes("Perspective 1: Patience turns waiting into creativity. Perspective 2: Every commuter is the main character of their own route.");
            s.setMediaUrl("/images/bus-stop.png");
            contentRepo.save(s);

            ContentItem v = new ContentItem();
            v.setType("VIDEO");
            v.setIdentityTag("🎬 VIDEO RELEASE · CHARACTER MOTION");
            v.setTitleEn("🎧 Cute & Smart Lord Ganesha: Tradition in Modern Shades");
            v.setTitleHi("🎧 प्यारे और स्मार्ट भगवान गणेश: आधुनिक अंदाज़ में परंपरा");
            v.setBodyEn("How purple-and-gold traditional silk, golden ornaments, dark sunglasses, and headphones blend timeless wisdom with modern rhythm.");
            v.setBodyHi("बैंगनी और सुनहरे पारंपरिक वस्त्र, काला चश्मा और हेडफ़ोन कैसे शाश्वत ज्ञान को आधुनिक लय से जोड़ते हैं।");
            v.setDepthLore("While Brahma walks past lost in cosmic schedules, Ganesha enjoys the present moment with music and effortless focus.");
            v.setPerspectiveNotes("Perspective 1: Joyful presence beats rushed anxiety. Perspective 2: Tradition evolves effortlessly across generations.");
            v.setMediaUrl("/images/login-bg.png");
            contentRepo.save(v);

            ContentItem t = new ContentItem();
            t.setType("THOUGHTS");
            t.setIdentityTag("💭 THOUGHTS · CHARACTER BREAKDOWN");
            t.setTitleEn("🐭 Cool Mushika in Streetwear: The Commuter Main Character");
            t.setTitleHi("🐭 स्ट्रीटवियर में कूल मूषक: कम्यूटर मेन कैरेक्टर");
            t.setBodyEn("Breaking down the anthropomorphic rat's floral shirt, cargo shorts, yellow kicks, and fearless big-city confidence.");
            t.setBodyHi("फ्लोरल शर्ट, कार्गो शॉर्ट्स और पीले स्नीकर्स में निडर आत्मविश्वास की कहानी।");
            t.setDepthLore("Small in stature yet bold in style—Mushika proves that attitude and curiosity carry you farther than size.");
            t.setPerspectiveNotes("Perspective 1: Confidence comes from owning your story. Perspective 2: Everyday street style tells a deeper cultural tale.");
            t.setMediaUrl("/images/bus-stop.png");
            contentRepo.save(t);

            ContentItem p = new ContentItem();
            p.setType("POST");
            p.setIdentityTag("📮 COMMUNITY POST · FUN MEME & PERSPECTIVE");
            p.setTitleEn("✨ Oblivious Brahma & The Cosmic Briefcase");
            p.setTitleHi("✨ ब्रह्मा जी और ब्रह्मांडीय ब्रीफ़केस");
            p.setBodyEn("Four heads, golden crowns, and a tailored purple suit—walking past the beat while carrying the blueprint of the universe.");
            p.setBodyHi("चार मुख, स्वर्ण मुकुट और बैंगनी सूट—ब्रह्मांड का नक्शा लिए चलते हुए।");
            p.setDepthLore("Even the creator of the cosmos gets caught up in busy routines—reminding us to pause, smile, and share what we love.");
            p.setPerspectiveNotes("Perspective 1: Busyness is not always awareness. Perspective 2: Humor bridges mythology and modern work life.");
            p.setMediaUrl("/images/login-bg.png");
            contentRepo.save(p);
        }
    }

    @GetMapping("/")
    public String landing() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/register")
    public String registerUser(@RequestParam String name,
                               @RequestParam String email,
                               @RequestParam String password,
                               HttpServletRequest request) {
        String cleanEmail = email.trim().toLowerCase();
        if (userRepo.findByEmailIgnoreCase(cleanEmail).isPresent()) {
            return "redirect:/login?exists=true";
        }

        String strongPasswordRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{6,}$";
        if (password == null || !password.matches(strongPasswordRegex)) {
            return "redirect:/login?weakPassword=true";
        }

        AppUser user = new AppUser();
        user.setName(name.trim());
        user.setEmail(cleanEmail);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(cleanEmail.equalsIgnoreCase(adminEmail) ? "ADMIN" : "USER");
        user.setLoginCount(user.getLoginCount() + 1);
        user.setLastLoginAt(LocalDateTime.now());
        userRepo.save(user);

        // Immediately authenticate into Spring Security session and redirect to /hub
        Authentication auth = new UsernamePasswordAuthenticationToken(
                user.getEmail(), null,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
        request.getSession(true).setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                SecurityContextHolder.getContext()
        );
        return "redirect:/hub";
    }

    @GetMapping("/hub")
    public String hub(@RequestParam(defaultValue = "en") String lang,
                      Authentication auth, Model model) {
        AppUser currentUser = userRepo.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        List<Interaction> userActions = interactionRepo.findAllByOrderByCreatedAtDesc().stream()
                .filter(i -> i.getUser() != null && i.getUser().getId().equals(currentUser.getId()))
                .toList();

        long commentCount = userActions.stream()
                .filter(i -> i.getCommentText() != null && !i.getCommentText().isBlank())
                .count();
        long savedCount = userActions.stream()
                .filter(i -> "SAVE".equalsIgnoreCase(i.getMode()))
                .count();

        model.addAttribute("user", currentUser);
        model.addAttribute("lang", lang);
        model.addAttribute("scripts", contentRepo.findByTypeOrderByCreatedAtDesc("SCRIPT"));
        model.addAttribute("videos", contentRepo.findByTypeOrderByCreatedAtDesc("VIDEO"));
        model.addAttribute("thoughts", contentRepo.findByTypeOrderByCreatedAtDesc("THOUGHTS"));
        model.addAttribute("posts", contentRepo.findByTypeOrderByCreatedAtDesc("POST"));
        model.addAttribute("savedCount", savedCount);
        model.addAttribute("commentCount", commentCount);
        model.addAttribute("recentCount", userActions.size());
        model.addAttribute("savedItems", userActions.stream()
                .filter(i -> "SAVE".equalsIgnoreCase(i.getMode()))
                .map(Interaction::getContentItem)
                .distinct()
                .toList());
        return "hub";
    }

    @GetMapping("/content/{id}")
    public String contentDetail(@PathVariable Long id,
                                @RequestParam(defaultValue = "DETAILS") String tab,
                                @RequestParam(defaultValue = "en") String lang,
                                Authentication auth, Model model) {
        AppUser currentUser = userRepo.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        ContentItem item = contentRepo.findById(id).orElseThrow();
        model.addAttribute("user", currentUser);
        model.addAttribute("item", item);
        model.addAttribute("tab", tab);
        model.addAttribute("lang", lang);
        model.addAttribute("interactions", interactionRepo.findByContentItemIdOrderByCreatedAtDesc(id));
        return "detail";
    }

    @PostMapping("/content/{id}/interact")
    public String postInteraction(@PathVariable Long id,
                                  @RequestParam String mode,
                                  @RequestParam(required = false) String reaction,
                                  @RequestParam(required = false) Integer rating,
                                  @RequestParam(required = false) String commentText,
                                  @RequestParam(defaultValue = "en") String lang,
                                  @RequestParam(required = false) String returnTo,
                                  Authentication auth) {
        AppUser user = userRepo.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        ContentItem item = contentRepo.findById(id).orElseThrow();

        Interaction inter = new Interaction();
        inter.setContentItem(item);
        inter.setUser(user);
        inter.setMode(mode);
        inter.setReaction(reaction);
        inter.setRating(rating);
        inter.setCommentText(commentText);
        interactionRepo.save(inter);

        String summary = "Action: " + mode
                + (reaction != null ? " | Loved Point/Reaction: " + reaction : "")
                + (rating != null ? " | Rating: " + rating + "/5" : "")
                + (commentText != null && !commentText.isBlank() ? " | Comment: " + commentText : "");
        notificationService.notifyAdmin(user.getName(), user.getEmail(), item.getTitleEn(), summary);

        if ("hub".equalsIgnoreCase(returnTo)) {
            return "redirect:/hub?lang=" + lang;
        }
        return "redirect:/content/" + id + "?tab=" + mode + "&lang=" + lang;
    }


    @Autowired(required = false)
    private JavaMailSender mailSender;

    private volatile String activeOtp;
    private volatile LocalDateTime otpExpiresAt;

    @PostMapping("/admin/send-otp")
    public String sendAdminOtp(Authentication auth) {
        if (auth == null || !auth.getName().equalsIgnoreCase(adminEmail)) {
            return "redirect:/hub?unauthorized";
        }
        String otp = String.format("%06d", new SecureRandom().nextInt(1_000_000));
        this.activeOtp = otp;
        this.otpExpiresAt = LocalDateTime.now().plusMinutes(5);

        if (mailSender != null) {
            try {
                SimpleMailMessage msg = new SimpleMailMessage();
                msg.setTo(adminEmail);
                msg.setSubject("Decider Hub Admin Upload OTP: " + otp);
                msg.setText("Your 6-digit OTP to publish a card on Decider Hub is: " + otp + "\nThis code expires in 5 minutes.");
                mailSender.send(msg);
            } catch (Exception e) {
                System.err.println("OTP email failed: " + e.getMessage());
                return "redirect:/admin?otpError";
            }
        }
        return "redirect:/admin?otpSent";
    }

    @GetMapping("/admin")
    public String adminDashboard(Authentication auth, Model model) {
        AppUser admin = userRepo.findByEmailIgnoreCase(auth.getName()).orElseThrow();
        List<ContentItem> allPosts = contentRepo.findAllByOrderByCreatedAtDesc();
        List<String> postLabels = new ArrayList<>();
        List<Long> postScores = new ArrayList<>();
        for (ContentItem p : allPosts) {
            postLabels.add(p.getTitleEn());
            postScores.add(interactionRepo.countByContentItemId(p.getId()));
        }

        model.addAttribute("admin", admin);
        model.addAttribute("users", userRepo.findAll());
        model.addAttribute("posts", allPosts);
        model.addAttribute("interactions", interactionRepo.findAllByOrderByCreatedAtDesc());
        model.addAttribute("postLabels", postLabels);
        model.addAttribute("postScores", postScores);
        return "admin";
    }

    @PostMapping("/admin/publish")
    public String publishContent(@RequestParam String type,
                                 @RequestParam(defaultValue = "K") String cardRank,
                                 @RequestParam String otp,
                                 @RequestParam(required = false) String publishAt,
                                 @RequestParam String identityTag,
                                 @RequestParam String titleEn,
                                 @RequestParam String titleHi,
                                 @RequestParam String bodyEn,
                                 @RequestParam String bodyHi,
                                 @RequestParam String depthLore,
                                 @RequestParam String perspectiveNotes,
                                 @RequestParam(required = false) MultipartFile mediaFile,
                                 @RequestParam(required = false) String seriesKey,
                                 @RequestParam(required = false) String introCharacter,
                                 @RequestParam(required = false) String introRole,
                                 @RequestParam(required = false) String introNote,
                                 @RequestParam(required = false) MultipartFile characterPng) throws Exception {
        if (activeOtp == null || otpExpiresAt == null || LocalDateTime.now().isAfter(otpExpiresAt) || !activeOtp.equals(otp.trim())) {
            return "redirect:/admin?invalidOtp";
        }
        activeOtp = null;
        otpExpiresAt = null;

        ContentItem item = new ContentItem();
        item.setType(type);
        item.setCardRank(cardRank.toUpperCase());
        if (publishAt != null && !publishAt.isBlank()) {
            item.setPublishAt(LocalDateTime.parse(publishAt));
        }
        item.setIdentityTag(identityTag);
        item.setTitleEn(titleEn);
        item.setTitleHi(titleHi);
        item.setBodyEn(bodyEn);
        item.setBodyHi(bodyHi);
        item.setDepthLore(depthLore);
        item.setPerspectiveNotes(perspectiveNotes);

        if (mediaFile != null && !mediaFile.isEmpty()) {
            Files.createDirectories(Paths.get("uploads"));
            String filename = System.currentTimeMillis() + "_" + mediaFile.getOriginalFilename();
            Files.copy(mediaFile.getInputStream(), Paths.get("uploads", filename), StandardCopyOption.REPLACE_EXISTING);
            item.setMediaUrl("/uploads/" + filename);
            if (seriesKey != null && !seriesKey.isBlank()) item.setSeriesKey(seriesKey.trim());
            if (introCharacter != null && !introCharacter.isBlank()) item.setIntroCharacter(introCharacter.trim());
            if (introRole != null && !introRole.isBlank()) item.setIntroRole(introRole.trim());
            if (introNote != null && !introNote.isBlank()) item.setIntroNote(introNote.trim());
            if (characterPng != null && !characterPng.isEmpty()) {
                String ctype = characterPng.getContentType();
                String orig = characterPng.getOriginalFilename() != null ? characterPng.getOriginalFilename().toLowerCase() : "";
                if (!"image/png".equalsIgnoreCase(ctype) && !orig.endsWith(".png")) {
                    throw new IllegalArgumentException("Character card must be a PNG file.");
                }
                java.nio.file.Path charDir = java.nio.file.Paths.get("uploads", "characters");
                java.nio.file.Files.createDirectories(charDir);
                String charName = java.util.UUID.randomUUID() + "-character.png";
                java.nio.file.Files.copy(
                    characterPng.getInputStream(),
                    charDir.resolve(charName),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
                );
                item.setCharacterPngUrl("/uploads/characters/" + charName);
            }
        }
        contentRepo.save(item);
        return "redirect:/admin?published";
    }
}