package com.demo.bankapplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.bankapplication.Entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

}
