package com.campusportal.campusportal.model;

import com.google.cloud.firestore.annotation.DocumentId;

public class TeamMember {

    @DocumentId
    private String id;

    private Project project;
    private User user;
    private String status = "PENDING";
    
    // Storing the URL to the file in Firebase Storage
    private String resumeUrl;
    
    private String resumeFileName;
    private String contactEmail;
    private String contactPhone;

    public TeamMember() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getResumeUrl() { return resumeUrl; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }
    public String getResumeFileName() { return resumeFileName; }
    public void setResumeFileName(String resumeFileName) { this.resumeFileName = resumeFileName; }
    public String getContactEmail() { return contactEmail; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
}