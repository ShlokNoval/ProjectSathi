package com.campusportal.campusportal.repository;

import com.campusportal.campusportal.model.Milestone;
import com.campusportal.campusportal.model.Project;
import com.google.cloud.firestore.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class MilestoneRepository {

    @Autowired
    private Firestore firestore;

    private final String COLLECTION = "milestones";

    public Milestone save(Milestone milestone) {
        if (milestone.getId() == null) {
            DocumentReference docRef = firestore.collection(COLLECTION).document();
            milestone.setId(docRef.getId());
        }
        firestore.collection(COLLECTION).document(milestone.getId()).set(milestone);
        return milestone;
    }

    public List<Milestone> findByProject(Project project) {
        try {
            return firestore.collection(COLLECTION)
                    .whereEqualTo("project.id", project.getId())
                    .get().get().toObjects(Milestone.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void delete(Milestone milestone) {
        firestore.collection(COLLECTION).document(milestone.getId()).delete();
    }
}
