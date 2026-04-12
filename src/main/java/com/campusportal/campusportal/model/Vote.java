package com.campusportal.campusportal.model;

import com.google.cloud.firestore.annotation.DocumentId;

public class Vote {

    @DocumentId
    private String id;

    private Project project;
    private User user;

    public Vote() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}