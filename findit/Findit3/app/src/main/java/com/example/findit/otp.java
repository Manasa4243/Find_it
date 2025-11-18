package com.example.findit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserPool;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.GenericHandler;
import com.amazonaws.services.dynamodbv2.AmazonDynamoDBClient;
import com.amazonaws.services.dynamodbv2.model.AttributeValue;
import com.amazonaws.services.dynamodbv2.model.PutItemRequest;
import com.example.findit.aws.AwsCognitoConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class otp extends AppCompatActivity {

    private EditText etOtp;
    private Button btnVerify;
    private CognitoUserPool userPool;

    // ✅ User details passed from signup
    private String username, firstName, lastName, email, phone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.otp);

        etOtp = findViewById(R.id.etOtp);
        btnVerify = findViewById(R.id.btnVerify);

        // ✅ Get values from signup page
        Intent intent = getIntent();
        username = intent.getStringExtra("username");
        firstName = intent.getStringExtra("firstName");
        lastName = intent.getStringExtra("lastName");
        email = intent.getStringExtra("email");
        phone = intent.getStringExtra("phone");

        userPool = new CognitoUserPool(
                this,
                AwsCognitoConfig.USER_POOL_ID,
                AwsCognitoConfig.APP_CLIENT_ID,
                AwsCognitoConfig.APP_CLIENT_SECRET,
                AwsCognitoConfig.REGION
        );

        btnVerify.setOnClickListener(v -> verifyOtp());
    }

    private void verifyOtp() {
        String otpCode = etOtp.getText().toString().trim();

        if (otpCode.isEmpty()) {
            Toast.makeText(this, "Enter OTP", Toast.LENGTH_SHORT).show();
            return;
        }

        CognitoUser user = userPool.getUser(username);

        user.confirmSignUpInBackground(otpCode, false, new GenericHandler() {
            @Override
            public void onSuccess() {
                Toast.makeText(otp.this, "OTP Verified Successfully!", Toast.LENGTH_SHORT).show();

                // ✅ Store details into DynamoDB
                saveUserToDynamoDB();
            }

            @Override
            public void onFailure(Exception exception) {
                Toast.makeText(otp.this, "OTP Verification failed: " + exception.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void saveUserToDynamoDB() {
        try {
            AmazonDynamoDBClient dynamoDBClient = new AmazonDynamoDBClient(AwsCognitoConfig.getCredentialsProvider(this));

            // Generate unique userId
            String userId = UUID.randomUUID().toString();

            // ✅ Map user details
            Map<String, AttributeValue> item = new HashMap<>();
            item.put("userId", new AttributeValue(userId));
            item.put("firstname", new AttributeValue(firstName));
            item.put("lastname", new AttributeValue(lastName));
            item.put("email", new AttributeValue(email));
            item.put("phone", new AttributeValue(phone));

            PutItemRequest request = new PutItemRequest()
                    .withTableName("YourDynamoDBTableName") // ⚡ Replace with your actual table name
                    .withItem(item);

            dynamoDBClient.putItem(request);

            Toast.makeText(this, "User saved to DynamoDB!", Toast.LENGTH_LONG).show();

            // ✅ Redirect after signup success
            startActivity(new Intent(otp.this, signin.class));
            finish();

        } catch (Exception e) {
            Toast.makeText(this, "Failed to save user: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
