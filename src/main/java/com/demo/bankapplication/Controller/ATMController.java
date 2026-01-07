package com.demo.bankapplication.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.bankapplication.ATMService.ATMService;
import com.demo.bankapplication.ATMService.AuthService;
import com.demo.bankapplication.Entity.Account;

@RestController
@RequestMapping("/atm")
public class ATMController {

    private final AuthService authService;
    private final ATMService atmService;

    public ATMController(AuthService authService, ATMService atmService) {
        this.authService = authService;
        this.atmService = atmService;
    }

    @PostMapping("/login")
    public String login(@RequestParam Long cardNumber,
                        @RequestParam int pin) {
        Account account = authService.authenticate(cardNumber, pin);
        return "Login successful with Account ID: " + account.getAccountId();
    }

    @GetMapping("/balance/{accountId}")
    public double balance(@PathVariable int accountId) {
        return atmService.checkBalance(accountId);
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam int accountId,
                           @RequestParam double amount) {
        atmService.withdraw(accountId, amount);
        if (amount <= 0) {
            return "Withdrawal amount must be greater than 0";
        }

        boolean success = atmService.withdraw(accountId, amount);
        if (success) {
            return "Withdrawal successful";
        } else {
            return "Insufficient balance";
        }
    }

    @PostMapping("/deposit")
    public String deposit(@RequestParam int accountId,
                          @RequestParam double amount) {
        atmService.deposit(accountId, amount);
        return "Deposit successful";
    }
    
    @PostMapping("/cardlessDeposit")
    public String cardlessDeposit(@RequestParam int accountId,
                                  @RequestParam double amount) {
        atmService.cardlessDeposit(accountId, amount);
        return "Cardless deposit successful";
    }

    @PostMapping("/greenCard/{accountId}")
    public String issueGreenCard(@PathVariable int accountId) {
        return atmService.issueGreenCard(accountId);
    }
    
    @PostMapping("/greenCard/ecoReward")
    public String greenCardEcoReward(@RequestParam int accountId,
                                     @RequestParam double purchaseAmount) {
        return atmService.useGreenCardForEcoReward(accountId, purchaseAmount);
    }


    @PostMapping("/addNominee")
    public String addNominee(@RequestParam int accountId,
                             @RequestParam String nomineeName,
                             @RequestParam String relation) {
        return atmService.addNominee(accountId, nomineeName, relation);
    }
}
