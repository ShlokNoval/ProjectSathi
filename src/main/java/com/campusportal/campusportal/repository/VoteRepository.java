package com.campusportal.campusportal.repository;

import com.campusportal.campusportal.model.Vote;
import com.campusportal.campusportal.model.Project;
import com.campusportal.campusportal.model.User;
import com.google.cloud.firestore.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.concurrent.ExecutionException;

@Repository
public class VoteRepository {

    @Autowired
    private Firestore firestore;

    private final String COLLECTION = "votes";

    public Vote save(Vote vote) {
        if (vote.getId() == null) {
            DocumentReference docRef = firestore.collection(COLLECTION).document();
            vote.setId(docRef.getId());
        }
        firestore.collection(COLLECTION).document(vote.getId()).set(vote);
        return vote;
    }

    public Optional<Vote> findByProjectAndUser(Project project, User user) {
        try {
            QuerySnapshot querySnapshot = firestore.collection(COLLECTION)
                    .whereEqualTo("project.id", project.getId())
                    .whereEqualTo("user.name", user.getName())
                    .get().get();
            return querySnapshot.isEmpty() ? Optional.empty() : Optional.of(querySnapshot.getDocuments().get(0).toObject(Vote.class));
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    public int countByProject(Project project) {
        try {
            return (int) firestore.collection(COLLECTION)
                    .whereEqualTo("project.id", project.getId())
                    .count().get().get().getCount();
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public boolean existsByProjectAndUser(Project project, User user) {
        return findByProjectAndUser(project, user).isPresent();
    }
}