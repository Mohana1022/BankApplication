package com.demo.bankapplication.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Entity
public class Account {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int accountId;
	
	@Column(unique = true, nullable = false, length = 16)
    @NotNull(message = "Account number cannot be null")
    @Pattern(regexp = "^[0-9]{12,16}$",message = "Account number must be 12 to 16 digits only (no spaces or symbols)")
	private String accountNumber;
	
	@NotBlank(message = "Holder name cannot be empty")
	@Size(min = 3, message = "Holder name must have at least 3 characters")
	@Pattern(
	    regexp = "^[A-Za-z]+(\\s[A-Za-z]+)*$",
	    message = "Holder name must contain only letters and spaces"
	)
    private String holderName;
	
	@Positive(message = "Balance must be greater than 0")
    private double balance;
	
    private boolean blocked;
    private boolean greenCardIssued = false;
    
    private String nomineeName;
    private String nomineeRelation;
    
	public int getAccountId() {
		return accountId;
	}
	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public boolean isBlocked() {
		return blocked;
	}
	public void setBlocked(boolean blocked) {
		this.blocked = blocked;
	}
	
	public boolean isGreenCardIssued() {
		return greenCardIssued;
	}
	public void setGreenCardIssued(boolean greenCardIssued) {
		this.greenCardIssued = greenCardIssued;
	}
	
	public String getNomineeName() {
		return nomineeName;
	}
	public void setNomineeName(String nomineeName) {
		this.nomineeName = nomineeName;
	}
	public String getNomineeRelation() {
		return nomineeRelation;
	}
	public void setNomineeRelation(String nomineeRelation) {
		this.nomineeRelation = nomineeRelation;
	}
	public Account() {
		super();
		this.holderName = holderName;
		this.balance = balance;
		this.blocked = blocked;
		this.greenCardIssued = greenCardIssued;
		this.nomineeName = nomineeName;
		this.nomineeRelation = nomineeRelation;
	}
	@Override
	public String toString() {
		return "Account [accountId=" + accountId + ", accountNumber=" + accountNumber + ", holderName=" + holderName
				+ ", balance=" + balance + ", blocked=" + blocked + ", greenCardIssued=" + greenCardIssued
				+ ", nomineeName=" + nomineeName + ", nomineeRelation=" + nomineeRelation + "]";
	}
	
    
    

}
