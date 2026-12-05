package com.bharatbank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
@Schema(
        name = "Customer",
        description = "Schema to hold Customer and Account information"
)
public class CustomerDto {

    /*1. Study the difference between @NotEmpty and @NotNull annotation
    * 2. Understand the mobileNumber regex*/


    @NotEmpty(message = "Name cannot be null or empty")
    @Size(min=5, max=35, message = "The length of the customer name should be between 5 and 35")
    @Schema(
            description = "Customer's full name", example = "Jay Reddy"
    )
    private String name;

    @NotEmpty(message = "Email cannot be null or empty")
    @Email(message = "Email address is invalid")
    @Schema(
            description = "Customer's email address", example = "jayreddy@outlook.com"
    )
    private String email;

    @Pattern(regexp = "^$|[0-9]{10}", message = "Mobile number must be of 10 digits")
    @Schema(
            description = "Customer's mobile number", example = "9999111122"
    )
    private String mobileNumber;

    @Schema(
            description = "Account Details of the customer"
    )
    private AccountsDto accountDetails;
}
