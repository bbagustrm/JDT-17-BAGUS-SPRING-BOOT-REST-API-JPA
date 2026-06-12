package org.indivaragroup.jdt17.rest.api.service;

import org.indivaragroup.jdt17.rest.api.dto.*;

import java.util.UUID;

public interface AccountService {

    AccountResponse createAccount(AccountCreateRequest request);

    BalanceResponse getBalance(UUID accountId);

    AccountResponse topUp(UUID accountId, AmountRequest request);

    AccountResponse withdraw(UUID accountId, AmountRequest request);

    TransferResponse transfer(UUID sourceAccountId, TransferRequest request);
}
