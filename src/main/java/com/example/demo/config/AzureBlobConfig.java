package com.example.demo.config;

import com.azure.storage.blob.BlobServiceClient;
import com.azure.storage.blob.BlobServiceClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AzureBlobConfig {

    // Your Azure Storage connection string
    private static final String CONNECTION_STRING = "DefaultEndpointsProtocol=https;AccountName=musicstream;AccountKey=FYKTDaRgzmwrlSfxuYRezlC6R9/4Pf59OpWnWuLFY2fbTAz/yPLuQc+N2usTFV2AuOWQiY7UWTDd+AStIurn9Q==;EndpointSuffix=core.windows.net";

    @Bean
    public BlobServiceClient blobServiceClient() {
        return new BlobServiceClientBuilder()
                .connectionString(CONNECTION_STRING)
                .buildClient();
    }
}
