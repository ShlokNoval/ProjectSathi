package com.campusportal.campusportal.service;

import com.google.cloud.storage.Blob;
import com.google.cloud.storage.Bucket;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class FileStorageService {

    @Autowired
    private Bucket bucket;

    public String uploadFile(MultipartFile file) throws IOException {
        String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        bucket.create(fileName, file.getBytes(), file.getContentType());
        return fileName;
    }

    public String getDownloadUrl(String fileName) {
        if (fileName == null || fileName.isEmpty()) return null;
        Blob blob = bucket.get(fileName);
        if (blob == null) return null;
        // Generate a signed URL valid for 7 days
        return blob.signUrl(7, TimeUnit.DAYS).toString();
    }

    public void deleteFile(String fileName) {
        if (fileName != null && !fileName.isEmpty()) {
            bucket.get(fileName).delete();
        }
    }
}
