package com.pandey.app;

import com.azure.identity.DefaultAzureCredentialBuilder;
import com.azure.storage.blob.BlobContainerClient;
import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;


//very easy
public class AzureConnection {
    public static void main(String[] args) {
        String accountUrl = "https://pandeysa123.blob.core.windows.net";
        String containerName = "my-new-container";

        try {
            // Authenticate and create a BlobServiceClient
            BlobServiceClient blobServiceClient = new BlobServiceClientBuilder()
                .endpoint(accountUrl)
                .credential(new DefaultAzureCredentialBuilder().build())
                .buildClient();

            // Get a reference to the container
            BlobContainerClient containerClient = blobServiceClient.getBlobContainerClient(containerName);

            // Create the container if it doesn't already exist
            containerClient.create();
            System.out.println("Container " + containerName + " created successfully!");

        } catch (Exception e) {
            System.err.println("Error creating container: " + e.getMessage());
        }
    }
}