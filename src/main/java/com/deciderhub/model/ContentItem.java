package com.deciderhub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ContentItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;
    private String cardRank; // K=Story, Q=Video, J=Means, A=Thought
    private String identityTag;
    private String titleEn;
    private String titleHi;
    @Column(length = 4000)
    private String bodyEn;
    @Column(length = 4000)
    private String bodyHi;
    @Column(length = 4000)
    private String depthLore;
    @Column(length = 4000)
    private String perspectiveNotes;
    private String mediaUrl;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime publishAt;
    private String seriesKey;
    private String introCharacter;
    private String introRole;
    private String introNote;
    private String characterPngUrl;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getCardRank() { return cardRank; }
    public void setCardRank(String cardRank) { this.cardRank = cardRank; }
    public String getIdentityTag() { return identityTag; }
    public void setIdentityTag(String identityTag) { this.identityTag = identityTag; }
    public String getTitleEn() { return titleEn; }
    public void setTitleEn(String titleEn) { this.titleEn = titleEn; }
    public String getTitleHi() { return titleHi; }
    public void setTitleHi(String titleHi) { this.titleHi = titleHi; }
    public String getBodyEn() { return bodyEn; }
    public void setBodyEn(String bodyEn) { this.bodyEn = bodyEn; }
    public String getBodyHi() { return bodyHi; }
    public void setBodyHi(String bodyHi) { this.bodyHi = bodyHi; }
    public String getDepthLore() { return depthLore; }
    public void setDepthLore(String depthLore) { this.depthLore = depthLore; }
    public String getPerspectiveNotes() { return perspectiveNotes; }
    public void setPerspectiveNotes(String perspectiveNotes) { this.perspectiveNotes = perspectiveNotes; }
    public String getMediaUrl() { return mediaUrl; }
    public void setMediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getPublishAt() { return publishAt; }
    public void setPublishAt(LocalDateTime publishAt) { this.publishAt = publishAt; }

    public String getSeriesKey() { return seriesKey; }
    public void setSeriesKey(String seriesKey) { this.seriesKey = seriesKey; }
    public String getIntroCharacter() { return introCharacter; }
    public void setIntroCharacter(String introCharacter) { this.introCharacter = introCharacter; }
    public String getIntroRole() { return introRole; }
    public void setIntroRole(String introRole) { this.introRole = introRole; }
    public String getIntroNote() { return introNote; }
    public void setIntroNote(String introNote) { this.introNote = introNote; }
    public String getCharacterPngUrl() { return characterPngUrl; }
    public void setCharacterPngUrl(String characterPngUrl) { this.characterPngUrl = characterPngUrl; }
}
