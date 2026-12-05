package com.bharatbank.accounts.service;

import com.bharatbank.accounts.constants.AccountsConstants;
import com.bharatbank.accounts.dto.AccountsDto;
import com.bharatbank.accounts.dto.CustomerDto;
import com.bharatbank.accounts.entity.Accounts;
import com.bharatbank.accounts.entity.Customer;
import com.bharatbank.accounts.exceptions.CustomerAlreadyExistsException;
import com.bharatbank.accounts.exceptions.ResourceNotFoundException;
import com.bharatbank.accounts.mapper.AccountsMapper;
import com.bharatbank.accounts.mapper.CustomerMapper;
import com.bharatbank.accounts.repository.AccountsRepository;
import com.bharatbank.accounts.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements AccountsService{

    private AccountsRepository accountsRepository;
    private CustomerRepository customerRepository;

      //added this temporarily to test a negative scenario
//    public AccountsServiceImpl(){
//
//    }

    //study why @Autowired isn't needed on these repository fields
    //also study for which type of methods - this Java doc should be generated

    /**
     * @param customerDto - {@link CustomerDto object}
     * @throws CustomerAlreadyExistsException if a customer with this mobile number already exists
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());
        Optional<Customer> customerOptional = customerRepository.
                findByMobileNumberAndEmail(customerDto.getMobileNumber(),
                        customerDto.getEmail());
        if(customerOptional.isPresent()){
            throw new CustomerAlreadyExistsException("Customer with same mobile number or " +
                    "email id already exists!"+customerDto.getMobileNumber() + " " +
                    customerDto.getEmail());
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Dev");
        Customer savedCustomer = customerRepository.save(customer);
        accountsRepository.save(createNewAccount(savedCustomer));
    }

    /**
     * @param customerDto
     * @return - Whether update was successful or not
     */
    @Override
    public boolean updateAccount(CustomerDto customerDto) {

        /*A user is allowed to update all details except the Account Number. If he tries to
        * send a different account number in the dto, he will get ResourceNotFoundException
        * and hence won't be able to update the same.*/

        boolean isUpdated = false;
        AccountsDto accountsDetails = customerDto.getAccountDetails();
        if(accountsDetails!=null){
            Accounts account = accountsRepository.findById(accountsDetails.getAccountNumber())
                    .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber",
                            accountsDetails.getAccountNumber().toString()));

            AccountsMapper.mapToAccounts(accountsDetails, account);
            accountsRepository.save(account);

            Long customerId = account.getCustomerId();
            Customer customer = customerRepository.findById(customerId)
                    .orElseThrow(() -> new ResourceNotFoundException("Customer", "customerId",
                            customerId.toString()));
            CustomerMapper.mapToCustomer(customerDto, customer);
            customerRepository.save(customer);
            isUpdated=true;
        }

        return isUpdated;
    }

    /**
     *
     * @param customer - {@link Customer object}
     * @return - newly created account details
     */
    private Accounts createNewAccount(Customer customer){
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        //new Random().nextInt(900000000) generates a random integer b/w 0 to 899999999
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setCreatedAt(LocalDateTime.now());
        newAccount.setCreatedBy("Dev");
        return newAccount;
    }

}
