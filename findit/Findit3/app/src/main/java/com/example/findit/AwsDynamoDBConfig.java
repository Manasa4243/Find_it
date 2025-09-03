package com.example.findit;

import android.content.Context;

import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.mobileconnectors.dynamodbv2.dynamodbmapper.DynamoDBMapper;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClient;

public class AwsDynamoDBConfig {
    private static DynamoDBMapper dynamoDBMapper;

    public static DynamoDBMapper getMapper(Context context) {
        if (dynamoDBMapper == null) {
            // Use Identity Pool ID (not User Pool ID)
            CognitoCachingCredentialsProvider credentialsProvider = new CognitoCachingCredentialsProvider(
                    context,
                    "YOUR_IDENTITY_POOL_ID", // e.g., ap-south-1:xxxxxxx-xxxx-xxxx-xxxx-xxxxxxxx
                    Regions.AP_SOUTH_1       // Change to your region
            );

            AmazonDynamoDBClient dynamoDBClient = new AmazonDynamoDBClient(credentialsProvider);
            dynamoDBMapper = new DynamoDBMapper(dynamoDBClient);
        }
        return dynamoDBMapper;
    }
}
