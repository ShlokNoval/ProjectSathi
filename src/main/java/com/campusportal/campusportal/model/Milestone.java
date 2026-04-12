package com.campusportal.campusportal.model;

import com.google.cloud.firestore.annotation.DocumentId;
import java.util.Date;

public class Milestone {

    @DocumentId
    private String id;

    private Project project;
    private String description;
    private Date date;

    public Milestone() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Project getProject() { return project; }
    public void setProject(Project project) { this.project = project; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
}