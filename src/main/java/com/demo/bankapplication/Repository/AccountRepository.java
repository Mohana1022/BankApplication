package com.demo.bankapplication.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.bankapplication.Entity.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {

	boolean existsByAccountNumber(String accountNumber);

	Optional<Account> findById(int accountId);

}
