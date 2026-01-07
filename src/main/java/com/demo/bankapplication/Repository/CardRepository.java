package com.demo.bankapplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.bankapplication.Entity.Account;
import com.demo.bankapplication.Entity.Card;

public interface CardRepository  extends JpaRepository<Card, Long>{

	boolean existsByAccount(Account account);


}
