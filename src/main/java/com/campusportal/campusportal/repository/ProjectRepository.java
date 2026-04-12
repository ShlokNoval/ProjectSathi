package com.campusportal.campusportal.repository;

import com.campusportal.campusportal.model.Project;
import com.campusportal.campusportal.model.User;
import com.google.cloud.firestore.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class ProjectRepository {

    @Autowired
    private Firestore firestore;

    private final String COLLECTION = "projects";

    public Project save(Project project) {
        if (project.getId() == null) {
            DocumentReference docRef = firestore.collection(COLLECTION).document();
            project.setId(docRef.getId());
        }
        firestore.collection(COLLECTION).document(project.getId()).set(project);
        return project;
    }

    public Project findById(String id) {
        try {
            DocumentSnapshot doc = firestore.collection(COLLECTION).document(id).get().get();
            return doc.exists() ? doc.toObject(Project.class) : null;
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Project> findAll() {
        try {
            return firestore.collection(COLLECTION).get().get().toObjects(Project.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Project> findByCreatedBy(User user) {
        try {
            // In Firestore, we store the object, so we query by the nested 'id' field in createdBy
            return firestore.collection(COLLECTION)
                    .whereEqualTo("createdBy.name", user.getName())
                    .get().get().toObjects(Project.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Project> findByStatus(String status) {
        try {
            return firestore.collection(COLLECTION)
                    .whereEqualTo("status", status)
                    .get().get().toObjects(Project.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<Project> findByStatusOrCreatedBy(String status, User createdBy) {
        try {
            // Using Filter.or for a clean single query
            Query query = firestore.collection(COLLECTION).where(
                Filter.or(
                    Filter.equalTo("status", status),
                    Filter.equalTo("createdBy.name", createdBy.getName())
                )
            );
            return query.get().get().toObjects(Project.class);
        } catch (InterruptedException | ExecutionException e) {
            // Fallback for older SDKs or complex cases: merge lists
            List<Project> byStatus = findByStatus(status);
            List<Project> byUser = findByCreatedBy(createdBy);
            List<Project> merged = new ArrayList<>(byStatus);
            for (Project p : byUser) {
                if (merged.stream().noneMatch(mp -> mp.getId().equals(p.getId()))) {
                    merged.add(p);
                }
            }
            return merged;
        }
    }

    public List<Project> findByDomain(String domain) {
        try {
            return firestore.collection(COLLECTION)
                    .whereEqualTo("domain", domain)
                    .get().get().toObjects(Project.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public int countByStatus(String status) {
        try {
            return (int) firestore.collection(COLLECTION)
                    .whereEqualTo("status", status)
                    .count().get().get().getCount();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void delete(Project project) {
        firestore.collection(COLLECTION).document(project.getId()).delete();
    }
}
