package com.bharatbank.accounts.service;

import com.bharatbank.accounts.dto.CustomerDto;
import com.bharatbank.accounts.exceptions.CustomerAlreadyExistsException;

public interface AccountsService {

    /**
     *
     * @param customerDto - CustomerDto object
     * @throws CustomerAlreadyExistsException if a customer with this mobile number already exists
     */
    void createAccount(CustomerDto customerDto);

    /**
     *
     * @param customerDto
     * @return - Whether customer/account details were updated successfully or not
     */
    boolean updateAccount(CustomerDto customerDto);

    //shortcut to generate the above Java doc - type /** directly above the method and press enter
}
