package com.example.findit;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserAttributes;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUserPool;
import com.amazonaws.mobileconnectors.cognitoidentityprovider.handlers.SignUpHandler;
import com.amazonaws.services.cognitoidentityprovider.model.SignUpResult;
import com.example.findit.aws.AwsCognitoConfig;

public class signup extends AppCompatActivity {

    private EditText etFirstName, etLastName, etEmail, etPhone, etPassword;  // ✅ Added etPhone
    private CognitoUserPool userPool;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup);  // make sure you have signup.xml layout

        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);   // ✅ Added phone input
        etPassword = findViewById(R.id.etPassword);
        Button btnSignup = findViewById(R.id.btnSignUp);

        userPool = new CognitoUserPool(
                this,
                AwsCognitoConfig.USER_POOL_ID,
                AwsCognitoConfig.APP_CLIENT_ID,
                AwsCognitoConfig.APP_CLIENT_SECRET,
                AwsCognitoConfig.REGION
        );

        btnSignup.setOnClickListener(v -> signUpUser());
    }

    private void signUpUser() {
        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();  // ✅ Capture phone
        String password = etPassword.getText().toString().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        CognitoUserAttributes attrs = new CognitoUserAttributes();
        attrs.addAttribute("given_name", firstName);
        attrs.addAttribute("family_name", lastName);
        attrs.addAttribute("email", email);
        attrs.addAttribute("phone_number", "+91" + phone);  // ✅ Added phone for Cognito (E.164 format)

        userPool.signUpInBackground(email, password, attrs, null, new SignUpHandler() {
            @Override
            public void onSuccess(com.amazonaws.mobileconnectors.cognitoidentityprovider.CognitoUser user, SignUpResult signUpResult) {
                Toast.makeText(signup.this, "Signup successful! Check your email for OTP.", Toast.LENGTH_LONG).show();

                // ✅ Pass all details to OTP screen
                Intent intent = new Intent(signup.this, otp.class);
                intent.putExtra("username", email);
                intent.putExtra("firstName", firstName);
                intent.putExtra("lastName", lastName);
                intent.putExtra("email", email);
                intent.putExtra("phone", phone);
                startActivity(intent);
            }

            @Override
            public void onFailure(Exception exception) {
                Toast.makeText(signup.this, "Signup failed: " + exception.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}
