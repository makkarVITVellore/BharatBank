package com.bharatbank.accounts.controller;

import com.bharatbank.accounts.constants.AccountsConstants;
import com.bharatbank.accounts.dto.CustomerDto;
import com.bharatbank.accounts.dto.ErrorResponseDto;
import com.bharatbank.accounts.dto.ResponseDto;
import com.bharatbank.accounts.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
@Tag(
        name="CRUD REST APIs for Accounts service of BharatBank",
        description = "(APIs to fetch and delete details of a customer of BharatBank)"
)
@RestController
@RequestMapping(path = "/customer", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
@Validated
public class CustomerController {

    private CustomerService customerService;

    @Operation(
            summary = "Fetch Customer Details REST API",
            description = "REST API to fetch a Customer's details based on a mobile number",
            responses = {
                @ApiResponse(
                        responseCode = "200",
                        description = "HTTP Status OK"
                ),
                @ApiResponse(
                        responseCode = "404",
                        description = "HTTP Status Not Found",
                        content = @Content(
                                schema = @Schema(implementation = ErrorResponseDto.class)
                        )
                ),
                @ApiResponse(
                        responseCode = "500",
                        description = "HTTP Status Internal Server Error",
                        content = @Content(
                                schema = @Schema(implementation = ErrorResponseDto.class)
                        )
                )

            }
    )
    @GetMapping("/fetch")
    public ResponseEntity<CustomerDto> fetchCustomerDetails(@RequestParam
                                                                @Pattern(regexp = "^$|[0-9]{10}",
                                                                        message = "Mobile number must be of 10 digits")
                                                                String mobileNumber){
        CustomerDto customerDto = customerService.fetchCustomerDetails(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK)
                .body(customerDto);
    }

    @Operation(
            summary = "Delete Account & Customer Details REST API",
            description = "REST API to delete Customer & Account details based on a mobile number"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "HTTP Status Internal Server Error",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "HTTP Status Not Found",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )

        }
    )
    @DeleteMapping("/delete")
    public ResponseEntity<ResponseDto> deleteCustomerDetails(@RequestParam
                                                                 @Pattern(regexp = "^$|[0-9]{10}",
                                                                         message = "Mobile number must be of 10 digits")
                                                                 String mobileNumber){
        boolean isDeleted = customerService.deleteCustomerDetails(mobileNumber);
        if(isDeleted){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200,
                            AccountsConstants.MESSAGE_200));
        }

        //below code is redundant - to be removed
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ResponseDto(AccountsConstants.STATUS_500,
                        AccountsConstants.MESSAGE_500));
    }

}
