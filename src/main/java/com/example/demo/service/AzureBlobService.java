package com.example.demo.service;

import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.specialized.BlockBlobClient;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public class AzureBlobService {

    private final BlobServiceClient blobServiceClient;

    public AzureBlobService(BlobServiceClient blobServiceClient) {
        this.blobServiceClient = blobServiceClient;
    }

    public String uploadFile(MultipartFile file, String containerName) throws IOException {
        // Ensure container exists
        BlobContainerClient containerClient = blobServiceClient.getBlobContainerClient(containerName);
        if (!containerClient.exists()) {
            containerClient.create();
        }

        // Generate unique file name
        String fileName = UUID.randomUUID() + "-" + file.getOriginalFilename();

        // Get blob client
        BlockBlobClient blobClient = containerClient.getBlobClient(fileName).getBlockBlobClient();

        // Upload file
        blobClient.upload(file.getInputStream(), file.getSize(), true);

        // Return file URL
        return blobClient.getBlobUrl();
    }
}
