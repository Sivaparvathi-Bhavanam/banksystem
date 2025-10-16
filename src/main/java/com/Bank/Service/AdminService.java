package com.Bank.Service;

import com.Bank.model.BankUserDetails;

public interface AdminService {
    void adminLogin();
    void acceptAllAccountRequestDetails();
    void acceptUserRequest(BankUserDetails bankUserDetails);
    void rejectUserRequest();
}
