package com.demo.bankapplication.Controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.bankapplication.AccountNumberGenerator;
import com.demo.bankapplication.CardGenerator;
import com.demo.bankapplication.ResponseStructure;
import com.demo.bankapplication.Entity.Account;
import com.demo.bankapplication.Entity.Card;
import com.demo.bankapplication.Repository.AccountRepository;
import com.demo.bankapplication.Repository.CardRepository;
import com.demo.bankapplication.exception.CardAlreadyIssuedException;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

@RestController
@RequestMapping("/admin")
@Validated
public class AdminController {

    private final AccountRepository accountRepository;
    private final CardRepository cardRepository;

    public AdminController(AccountRepository accountRepository,
                           CardRepository cardRepository) {
        this.accountRepository = accountRepository;
        this.cardRepository = cardRepository;
    }


    @PostMapping("/create-account")
    public ResponseStructure<Account> createAccount(

            @RequestParam
            @NotBlank(message = "Holder name cannot be empty")
            @Pattern(
                regexp = "^[A-Za-z]+(\\s[A-Za-z]+)*$",
                message = "Holder name must contain only letters and spaces"
            )
            String holderName,

            @RequestParam
            @Positive(message = "Balance must be greater than 0")
            double balance) {

        String accountNumber;
        do {
            accountNumber = AccountNumberGenerator.generateAccountNumber();
        } while (accountRepository.existsByAccountNumber(accountNumber));

        Account account = new Account();
        account.setHolderName(holderName);
        account.setBalance(balance);
        account.setBlocked(false);
        account.setAccountNumber(accountNumber);

        Account savedAccount = accountRepository.save(account);

        ResponseStructure<Account> response = new ResponseStructure<>();
        response.setStatuscode(201);
        response.setMessage("Account created successfully");
        response.setData(savedAccount);

        return response;
    }

    
    @PostMapping("/issue-card")
    public ResponseStructure<Card> issueCard(
            @RequestParam
            @Positive(message = "Account ID must be positive")
            int accountId) {

        Account account = accountRepository.findById(accountId).orElseThrow(() ->new IllegalArgumentException("Account not found with ID: " + accountId));

        if (cardRepository.existsByAccount(account)) {
            throw new CardAlreadyIssuedException(
                "Card has already been issued for this account"
            );
        }
        
        Card card = new Card();
        card.setCardNumber(CardGenerator.generateCardNumber());
        card.setPin(CardGenerator.generatePin());
        card.setPinAttempts(0);
        card.setAccount(account);

        Card savedCard = cardRepository.save(card);

        ResponseStructure<Card> response = new ResponseStructure<>();
        response.setStatuscode(201);
        response.setMessage("Card issued successfully");
        response.setData(savedCard);

        return response;
    }
}

