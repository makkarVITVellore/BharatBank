package com.bharatbank.accounts.service;

import com.bharatbank.accounts.dto.AccountsDto;
import com.bharatbank.accounts.dto.CustomerDto;
import com.bharatbank.accounts.entity.Accounts;
import com.bharatbank.accounts.entity.Customer;
import com.bharatbank.accounts.exceptions.ResourceNotFoundException;
import com.bharatbank.accounts.mapper.AccountsMapper;
import com.bharatbank.accounts.mapper.CustomerMapper;
import com.bharatbank.accounts.repository.AccountsRepository;
import com.bharatbank.accounts.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService{

    private CustomerRepository customerRepository;
    private AccountsRepository accountsRepository;

    /**
     * @param mobileNumber
     * @return {@link CustomerDto}
     * @throws ResourceNotFoundException if the customer or account is not found
     */
    @Override
    public CustomerDto fetchCustomerDetails(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer", "mobileNumber", mobileNumber)
                );

        Accounts account = accountsRepository.findByCustomerId(customer.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Account", "customerId", customer.getCustomerId().toString())
                );

        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
        customerDto.setAccountDetails(AccountsMapper.mapToAccountsDto(account, new AccountsDto()));
        return customerDto;
    }

    /**
     * @param mobileNumber
     * @return - Whether customer & its account is deleted successfully or not
     */
    @Override
    public boolean deleteCustomerDetails(String mobileNumber) {
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber",
                        mobileNumber));
        accountsRepository.deleteByCustomerId(customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());
        return true;
    }
}
