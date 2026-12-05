package com.bharatbank.accounts.constants;

public final class AccountsConstants {

    private AccountsConstants() {
        // to restrict instantiation
    }
    //static and final variables' names should be in uppercase
    //recall in OOE UI, we had a separate class for constants
    //study more why a separate class for constants is needed - possibly to avoid hard-coding values
    // & for standardization
    public static final String  SAVINGS = "Savings";
    public static final String  ADDRESS = "123 Main Street, New York";
    public static final String  STATUS_201 = "201";
    public static final String  MESSAGE_201 = "Account created successfully";
    public static final String  STATUS_200 = "200";
    public static final String  MESSAGE_200 = "Request processed successfully";
    public static final String  STATUS_417 = "417";
    public static final String  MESSAGE_417_UPDATE= "Update operation failed. Please try again or contact Dev team";
    public static final String  MESSAGE_417_DELETE= "Delete operation failed. Please try again or contact Dev team";
     public static final String  STATUS_500 = "500";
     public static final String  MESSAGE_500 = "An error occurred. Please try again or contact Dev team";

}