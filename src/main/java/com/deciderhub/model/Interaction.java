package com.deciderhub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Interaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private ContentItem contentItem;
    @ManyToOne
    private AppUser user;
    private String mode;
    private String reaction;
    private Integer rating;
    @Column(length = 2000)
    private String commentText;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ContentItem getContentItem() { return contentItem; }
    public void setContentItem(ContentItem contentItem) { this.contentItem = contentItem; }
    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }
    public String getMode() { return mode; }
    public void setMode(String mode) { this.mode = mode; }
    public String getReaction() { return reaction; }
    public void setReaction(String reaction) { this.reaction = reaction; }
    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }
    public String getCommentText() { return commentText; }
    public void setCommentText(String commentText) { this.commentText = commentText; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}