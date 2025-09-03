package com.example.findit;

import com.amazonaws.mobileconnectors.dynamodbv2.dynamodbmapper.*;

@DynamoDBTable(tableName = "Users")
public class dynamodbmapper {
    private String userId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    @DynamoDBHashKey(attributeName = "userId")
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    @DynamoDBAttribute(attributeName = "firstName")
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    @DynamoDBAttribute(attributeName = "lastName")
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    @DynamoDBAttribute(attributeName = "email")
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    @DynamoDBAttribute(attributeName = "phone")
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
