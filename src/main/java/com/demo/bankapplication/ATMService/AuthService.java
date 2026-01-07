package com.demo.bankapplication.ATMService;

import org.springframework.stereotype.Service;

import com.demo.bankapplication.Entity.Account;
import com.demo.bankapplication.Entity.Card;
import com.demo.bankapplication.Repository.CardRepository;

import jakarta.transaction.Transactional;

@Transactional
@Service
public class AuthService {
	private final CardRepository cardRepository;

    public AuthService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Account authenticate(Long cardNumber, int pin) {

        Card card = cardRepository.findById(cardNumber)
                .orElseThrow(() -> new RuntimeException("Invalid card number"));

        Account account = card.getAccount();

        if (account.isBlocked()) {
            throw new RuntimeException("Account is blocked");
        }

        if (card.getPin() != pin) {
            card.setPinAttempts(card.getPinAttempts() + 1);

            if (card.getPinAttempts() >= 3) {
                account.setBlocked(true);
            }

            cardRepository.save(card);
            throw new RuntimeException("Invalid PIN");
        }

        card.setPinAttempts(0);
        cardRepository.save(card);

        return account;
    }

}
