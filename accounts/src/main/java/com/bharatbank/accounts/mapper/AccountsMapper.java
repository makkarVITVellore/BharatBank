package com.bharatbank.accounts.mapper;

import com.bharatbank.accounts.dto.AccountsDto;
import com.bharatbank.accounts.entity.Accounts;

public class AccountsMapper {

    public static AccountsDto mapToAccountsDto(Accounts accounts, AccountsDto accountsDto) {
        accountsDto.setAccountNumber(accounts.getAccountNumber());
        accountsDto.setAccountType(accounts.getAccountType());
        accountsDto.setBranchAddress(accounts.getBranchAddress());
        return accountsDto;
    }

    public static Accounts mapToAccounts(AccountsDto accountsDto, Accounts accounts) {
        accounts.setAccountNumber(accountsDto.getAccountNumber());
        accounts.setAccountType(accountsDto.getAccountType());
        accounts.setBranchAddress(accountsDto.getBranchAddress());
        return accounts;
    }

    /*Instead of creating mapper classes ourselves we can use ModelMapper or MapStruct libraries.
    * (Recall that BOA Order Service was using MapStruct).
    * Creating our own mapper classes has one advantage - we have complete control over the mapping logic,
    * and we can modify the mapping logic easily. Also, if our mapping logic is a bit complex or if we want to
    *  customize our mapping logic, using our mapper classes makes more sense. For example, we don't want to
    * send the complete Aadhaar No. to the client. We only want to send the last 4 digits. So such masking
    * operations are easy to write manually in our own mapping class*/
}