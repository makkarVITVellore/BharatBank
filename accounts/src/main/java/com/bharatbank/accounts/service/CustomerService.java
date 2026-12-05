package com.bharatbank.accounts.service;

import com.bharatbank.accounts.dto.CustomerDto;
import com.bharatbank.accounts.exceptions.ResourceNotFoundException;

public interface CustomerService {

    /**
     *
     * @param mobileNumber - mobileNumber of the customer
     * @return {@link CustomerDto}
     * @throws ResourceNotFoundException if the customer or account is not found
     *  Note: This method assumes that each customer has only one account.
     */
    CustomerDto fetchCustomerDetails(String mobileNumber);

    /**
     *
     * @param mobileNumber
     * @return - Whether customer & its account is deleted successfully or not
     */
    boolean deleteCustomerDetails(String mobileNumber);
}
