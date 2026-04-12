package com.campusportal.campusportal.repository;

import com.campusportal.campusportal.model.TeamMember;
import com.campusportal.campusportal.model.Project;
import com.campusportal.campusportal.model.User;
import com.google.cloud.firestore.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class TeamMemberRepository {

    @Autowired
    private Firestore firestore;

    private final String COLLECTION = "team_members";

    public TeamMember save(TeamMember member) {
        if (member.getId() == null) {
            DocumentReference docRef = firestore.collection(COLLECTION).document();
            member.setId(docRef.getId());
        }
        firestore.collection(COLLECTION).document(member.getId()).set(member);
        return member;
    }

    public TeamMember findById(String id) {
        try {
            DocumentSnapshot doc = firestore.collection(COLLECTION).document(id).get().get();
            return doc.exists() ? doc.toObject(TeamMember.class) : null;
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TeamMember> findByProject(Project project) {
        try {
            return firestore.collection(COLLECTION)
                    .whereEqualTo("project.id", project.getId())
                    .get().get().toObjects(TeamMember.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<TeamMember> findByUser(User user) {
        try {
            return firestore.collection(COLLECTION)
                    .whereEqualTo("user.name", user.getName())
                    .get().get().toObjects(TeamMember.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<TeamMember> findByProjectAndStatus(Project project, String status) {
        try {
            return firestore.collection(COLLECTION)
                    .whereEqualTo("project.id", project.getId())
                    .whereEqualTo("status", status)
                    .get().get().toObjects(TeamMember.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public List<TeamMember> findByStatus(String status) {
        try {
            return firestore.collection(COLLECTION)
                    .whereEqualTo("status", status)
                    .get().get().toObjects(TeamMember.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void delete(TeamMember member) {
        firestore.collection(COLLECTION).document(member.getId()).delete();
    }
}