package com.campusportal.campusportal.repository;

import com.campusportal.campusportal.model.User;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Repository
public class UserRepository {

    @Autowired
    private Firestore firestore;

    private final String COLLECTION = "users";

    public User save(User user) {
        if (user.getId() == null) {
            DocumentReference docRef = firestore.collection(COLLECTION).document();
            user.setId(docRef.getId());
        }
        firestore.collection(COLLECTION).document(user.getId()).set(user);
        return user;
    }

    public User findById(String id) {
        try {
            DocumentSnapshot doc = firestore.collection(COLLECTION).document(id).get().get();
            return doc.exists() ? doc.toObject(User.class) : null;
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return null;
        }
    }

    public User findByName(String name) {
        try {
            QuerySnapshot querySnapshot = firestore.collection(COLLECTION)
                    .whereEqualTo("name", name)
                    .get().get();
            List<QueryDocumentSnapshot> documents = querySnapshot.getDocuments();
            return documents.isEmpty() ? null : documents.get(0).toObject(User.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return null;
        }
    }

    public User findByEmail(String email) {
        try {
            QuerySnapshot querySnapshot = firestore.collection(COLLECTION)
                    .whereEqualTo("email", email)
                    .get().get();
            List<QueryDocumentSnapshot> documents = querySnapshot.getDocuments();
            return documents.isEmpty() ? null : documents.get(0).toObject(User.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<User> findAll() {
        try {
            QuerySnapshot querySnapshot = firestore.collection(COLLECTION).get().get();
            return querySnapshot.toObjects(User.class);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return List.of();
        }
    }
}