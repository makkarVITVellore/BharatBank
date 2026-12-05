package com.bharatbank.accounts.controller;

import com.bharatbank.accounts.constants.AccountsConstants;
import com.bharatbank.accounts.dto.CustomerDto;
import com.bharatbank.accounts.dto.ErrorResponseDto;
import com.bharatbank.accounts.dto.ResponseDto;
import com.bharatbank.accounts.service.AccountsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
        name="CRUD REST APIs for Accounts service of BharatBank",
        description = "(APIs to create and update details of an account/customer of BharatBank)"
)
@RestController
@RequestMapping(path = "/account", produces = MediaType.APPLICATION_JSON_VALUE) //study
@AllArgsConstructor
@Validated
public class AccountsController {

    /*@Validated was earlier used on a controller class to enable validation of individual controller method
     parameters,such as @RequestParam and @PathVariable, using constraints like @Pattern, @Min, etc.
    Now post Spring Boot 3.2, we no longer need @Validated because Spring Boot automatically validates
    these fields based on the annotations (e.g. Min, Max, Pattern).*/

    private AccountsService accountsService;

    /*The @RestController internally is a combination of @Controller and @ResponseBody. The
    * @ResponseBody annotation tells Spring Boot to write whatever is returned by the corresponding
    * controller method to the HTTP response body. For this internally, Spring Boot uses an appropriate
    * implementation of HttpMessageConverter. For example - if we are returning a Java object
    * and in the HTTP request header, the Accept field is application/json,
    * and we have added spring-boot-starter-web (which internally uses Jackson libraries)
    * , then MappingJackson2HttpMessageConverter is used.However, if we are returning simple String,
    * then StringHttpMessageConverter is used (like in our endpoint). Spring selects the appropriate
    * message converter based on the return type.*/
    @GetMapping("/sayHello")
    public String sayHello(){
        return "Hello World!";
    }

    @Operation(
            summary = "Create Account REST API",
            description = "REST API to create a new customer and his/her account in BharatBank",
            responses = {
                @ApiResponse(
                        responseCode = "201",
                        description = "HTTP Status CREATED"
                ),
                @ApiResponse(
                        responseCode = "400",
                        description = "HTTP Status BAD REQUEST",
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
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto
                                                     customerDto){ //make a short note on ResponseEntity

        accountsService.createAccount(customerDto);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new ResponseDto(AccountsConstants.STATUS_201,
                         AccountsConstants.MESSAGE_201));
    }

    @Operation(
            summary = "Update Account Details REST API",
            description = "REST API to update Customer or Account details"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "HTTP Status OK"
            ),
            @ApiResponse(
                    responseCode = "417",
                    description = "HTTP Status Expectation Failed",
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
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto){
        boolean isUpdated = accountsService.updateAccount(customerDto);
        if(isUpdated){
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new ResponseDto(AccountsConstants.STATUS_200,
                            AccountsConstants.MESSAGE_200));
        }

        return ResponseEntity
                .status(HttpStatus.EXPECTATION_FAILED)
                .body(new ResponseDto(AccountsConstants.STATUS_417,
                        AccountsConstants.MESSAGE_417_UPDATE));
    }
}
