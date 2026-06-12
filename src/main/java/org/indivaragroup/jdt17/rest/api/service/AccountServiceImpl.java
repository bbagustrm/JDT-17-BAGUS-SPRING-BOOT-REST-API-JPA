package org.indivaragroup.jdt17.rest.api.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.indivaragroup.jdt17.rest.api.dto.*;
import org.indivaragroup.jdt17.rest.api.entity.*;
import org.indivaragroup.jdt17.rest.api.repository.AccountRepository;
import org.indivaragroup.jdt17.rest.api.repository.CustomerRepository;
import org.indivaragroup.jdt17.rest.api.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    private static final BigDecimal TRANSFER_FEE = new BigDecimal("2500");

    private static final BigDecimal WITHDRAW_FEE = new BigDecimal("1000");

    @Override
    @Transactional
    public AccountResponse createAccount(AccountCreateRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        Account account = Account.builder()
                .accountNumber(generateAccountNumber())
                .balance(BigDecimal.ZERO)
                .customer(customer)
                .isActive(true)
                .build();

        Account savedAccount = accountRepository.save(account);

        return mapToAccountResponse(savedAccount);

    }

    @Override
    public BalanceResponse getBalance(UUID accountId) {

        Account account = findAccountById(accountId);

        return new BalanceResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance()
        );
    }

    @Override
    @Transactional
    public AccountResponse topUp(UUID accountId, AmountRequest request) {
        Account account = findAccountById(accountId);

        account.setBalance(
                account.getBalance()
                        .add(request.amount())
        );

        Transaction transaction = Transaction.builder()
                .type(TransactionType.TOP_UP)
                .amount(request.amount())
                .adminFee(BigDecimal.ZERO)
                .netAmount(request.amount())
                .transactionDate(LocalDateTime.now())
                .account(account)
                .referenceId(UUID.randomUUID().toString())
                .status(TransactionStatus.SUCCESS)
                .description("Top Up")
                .build();

        transactionRepository.save(transaction);

        return mapToAccountResponse(account);
    }

    @Override
    @Transactional
    public AccountResponse withdraw(UUID accountId, AmountRequest request) {

        Account account = findAccountById(accountId);

        BigDecimal totalDebit =
                request.amount().add(WITHDRAW_FEE);

        if (account.getBalance().compareTo(totalDebit) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(
                account.getBalance()
                        .subtract(totalDebit)
        );

        Transaction transaction = Transaction.builder()
                .type(TransactionType.WITHDRAW)
                .amount(request.amount())
                .adminFee(WITHDRAW_FEE)
                .netAmount(totalDebit)
                .transactionDate(LocalDateTime.now())
                .account(account)
                .sourceAccount(account)
                .referenceId(UUID.randomUUID().toString())
                .status(TransactionStatus.SUCCESS)
                .description("Withdraw")
                .build();

        transactionRepository.save(transaction);

        return mapToAccountResponse(account);
    }

    @Override
    @Transactional
    public TransferResponse transfer(
            UUID sourceAccountId,
            TransferRequest request
    ) {

        Account source =
                findAccountById(sourceAccountId);

        Account destination =
                findAccountById(
                        request.destinationAccountId()
                );

        if(source.getId().equals(destination.getId())) {
            throw new RuntimeException(
                    "Cannot transfer to same account"
            );
        }

        BigDecimal amount = request.amount();

        BigDecimal totalDebit =
                amount.add(TRANSFER_FEE);

        if(source.getBalance().compareTo(totalDebit) < 0) {
            throw new RuntimeException(
                    "Insufficient balance"
            );
        }

        source.setBalance(
                source.getBalance().subtract(totalDebit)
        );

        destination.setBalance(
                destination.getBalance().add(amount)
        );

        accountRepository.save(source);
        accountRepository.save(destination);

        String referenceId =
                UUID.randomUUID().toString();

        LocalDateTime transactionDate =
                LocalDateTime.now();

        Transaction transferOut =
                Transaction.builder()
                        .type(TransactionType.TRANSFER_OUT)
                        .amount(amount)
                        .adminFee(TRANSFER_FEE)
                        .netAmount(totalDebit)
                        .transactionDate(transactionDate)
                        .sourceAccount(source)
                        .destinationAccount(destination)
                        .account(source)
                        .referenceId(referenceId)
                        .status(TransactionStatus.SUCCESS)
                        .description("Transfer Out")
                        .build();

        Transaction transferIn =
                Transaction.builder()
                        .type(TransactionType.TRANSFER_IN)
                        .amount(amount)
                        .adminFee(BigDecimal.ZERO)
                        .netAmount(amount)
                        .transactionDate(transactionDate)
                        .sourceAccount(source)
                        .destinationAccount(destination)
                        .account(destination)
                        .referenceId(referenceId + "-IN")
                        .status(TransactionStatus.SUCCESS)
                        .description("Transfer In")
                        .build();

        transactionRepository.save(transferOut);
        transactionRepository.save(transferIn);

        return new TransferResponse(
                referenceId,
                source.getId(),
                destination.getId(),
                amount,
                TRANSFER_FEE,
                totalDebit,
                transactionDate
        );
    }

    // helper
    private Account findAccountById(UUID id) {
        return accountRepository.findById(id).orElseThrow(() -> new RuntimeException("account not found"));
    }

    private String generateAccountNumber() {
        return "ACC" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12);
    }

    private AccountResponse mapToAccountResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getBalance(),
                account.getCustomer().getId(),
                account.isActive(),
                account.getUpdatedAt(),
                account.getCreatedAt()
        );
    }
}
