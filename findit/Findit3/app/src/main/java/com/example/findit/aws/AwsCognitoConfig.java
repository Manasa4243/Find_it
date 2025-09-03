package com.example.findit.aws;

import com.amazonaws.regions.Regions;

public final class AwsCognitoConfig {
    public static final String USER_POOL_ID = "us-east-1_vqbiLW9wV"; // TODO: replace
    public static final String APP_CLIENT_ID = "3u78e2iq9ojin9a53t1t96an7t"; // TODO: replace
    public static final String APP_CLIENT_SECRET = null; // usually null for Android
    public static final Regions REGION = Regions.US_EAST_1; // e.g. ap-south-1 (Mumbai)

    private AwsCognitoConfig() {}
}
