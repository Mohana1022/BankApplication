package com.demo.bankapplication.ATMService;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.bankapplication.Entity.Account;
import com.demo.bankapplication.Entity.Transaction;
import com.demo.bankapplication.Repository.AccountRepository;
import com.demo.bankapplication.Repository.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ATMService {
	 @Autowired
	    private AccountRepository accountRepository;

	    @Autowired
	    private TransactionRepository transactionRepository;

	 // Check balance
	    public double checkBalance(int accountId) {
	        Account acc = accountRepository.findById(accountId)
	                .orElseThrow(() -> new RuntimeException("Account not found"));
	        return acc.getBalance();
	    }

	    // Withdraw amount
	    public boolean withdraw(int accountId, double amount) {
	        if (amount <= 0) {
	            throw new RuntimeException("Withdrawal amount must be greater than 0");
	        }

	        Account acc = accountRepository.findById(accountId)
	                .orElseThrow(() -> new RuntimeException("Account not found"));

	        if (acc.getBalance() < amount) {
	            return false; // Not enough balance
	        }

	        acc.setBalance(acc.getBalance() - amount);
	        accountRepository.save(acc);

	        saveTransaction(acc, "WITHDRAW", amount);
	        return true; // Withdrawal successful
	    }

	    // Deposit amount
	    public void deposit(int accountId, double amount) {
	        if (amount <= 0) {
	            throw new RuntimeException("Deposit amount must be greater than 0");
	        }

	        Account acc = accountRepository.findById(accountId)
	                .orElseThrow(() -> new RuntimeException("Account not found"));

	        acc.setBalance(acc.getBalance() + amount);
	        accountRepository.save(acc);

	        saveTransaction(acc, "DEPOSIT", amount);
	    }

	    // Save transaction history
	    private void saveTransaction(Account acc, String type, double amount) {
	        Transaction txn = new Transaction();
	        txn.setAccount(acc);
	        txn.setType(type);
	        txn.setAmount(amount);
	        txn.setTimestamp(LocalDateTime.now());
	        transactionRepository.save(txn);
	    }

	    public void cardlessDeposit(int accountId, double amount) {
	        if (amount <= 0) throw new RuntimeException("Deposit amount must be greater than 0");

	        Account acc = accountRepository.findById(accountId)
	                .orElseThrow(() -> new RuntimeException("Account not found"));

	        acc.setBalance(acc.getBalance() + amount);
	        accountRepository.save(acc);

	        saveTransaction(acc, "CARDLESS_DEPOSIT", amount);
	    }
	    
	    public String issueGreenCard(int accountId) {
	        Account acc = accountRepository.findById(accountId)
	                .orElseThrow(() -> new RuntimeException("Account not found"));

	        if (acc.isGreenCardIssued()) {
	            return "Green card already issued for this account";
	        }

	        acc.setGreenCardIssued(true);
	        accountRepository.save(acc);

	        return "Green card issued successfully";
	    }
	    
	    public String useGreenCardForEcoReward(int accountId, double purchaseAmount) {
	        Account acc = accountRepository.findById(accountId)
	                .orElseThrow(() -> new RuntimeException("Account not found"));

	        if (!acc.isGreenCardIssued()) {
	            return "No Green Card issued for this account";
	        }

	        // Simulate eco cashback: 1% of purchase is added to account
	        double cashback = purchaseAmount * 0.01;
	        acc.setBalance(acc.getBalance() + cashback);
	        accountRepository.save(acc);

	        saveTransaction(acc, "GREEN_CARD_CASHBACK", cashback);

	        return "Eco cashback of " + cashback + " ₹ credited to your account";
	    }


	 // Add nominee
	    public String addNominee(int accountId, String nomineeName, String relation) {
	        Account acc = accountRepository.findById(accountId)
	                .orElseThrow(() -> new RuntimeException("Account not found"));

	        acc.setNomineeName(nomineeName);
	        acc.setNomineeRelation(relation);
	        accountRepository.save(acc);

	        return "Nominee added successfully";
	    }

}
