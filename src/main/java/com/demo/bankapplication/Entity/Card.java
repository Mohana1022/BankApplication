package com.demo.bankapplication.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
public class Card {
	
	@Id
    @NotNull(message = "Card number cannot be null")
	@Digits(integer = 16, fraction = 0, message = "Card number must be 16 digits")
	private Long cardNumber;

	@NotNull(message = "PIN cannot be null")
	@Min(value = 1000, message = "PIN must be a 4-digit number")
	@Max(value = 9999, message = "PIN must be a 4-digit number")
	private int pin;
	
    private int pinAttempts;

    @OneToOne
    @JoinColumn(name = "accountId", nullable = false)
    private Account account;

    // constructors
    public Card() {}

    public Card(Long cardNumber, int pin, int pinAttempts, Account account) {
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.pinAttempts = pinAttempts;
        this.account = account;
    }

	public Long getCardNumber() {
		return cardNumber;
	}

	public void setCardNumber(Long cardNumber) {
		this.cardNumber = cardNumber;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public int getPinAttempts() {
		return pinAttempts;
	}

	public void setPinAttempts(int pinAttempts) {
		this.pinAttempts = pinAttempts;
	}

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}
    
    
}
