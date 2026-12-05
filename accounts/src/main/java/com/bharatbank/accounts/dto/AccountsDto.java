package com.bharatbank.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


@Data
@Schema(
        name = "Account",
        description = "Schema to hold account information"
)
public class AccountsDto {

    /*@Data annotation is a combination of multiple annotations  -
    * 1. @Getter - Getters for all fields
    * 2. @Setter - Setters for all non-final fields
    * 3. @RequiredArgsConstructor - a constructor for final fields and fields marked with @NonNull
    * 4. @ToString
    * 5. @EqualsAndHashCode */


    @NotEmpty(message = "accountNumber cannot be null or empty")
    @Pattern(regexp = "^$|[0-9]{10}", message = "Account number must be of 10 digits")
    @Schema(
            description = "Account number of a customer's account", example = "1010101010"
    )
    private Long accountNumber;


    @NotEmpty(message = "accountType cannot be null or empty")
    @Schema(
            description = "Type of account", example = "Savings"
    )
    private String accountType;


    @NotEmpty(message = "branchAddress cannot be null or empty")
    @Schema(
            description = "BharatBank branch address", example = "Sector 74, Gurgaon"
    )
    private String branchAddress;
}
