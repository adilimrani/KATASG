package main.java.com.bankaccount.service;

import main.java.com.bankaccount.domain.Account;
import main.java.com.bankaccount.domain.Operation;
import main.java.com.bankaccount.domain.Transaction;
import main.java.com.bankaccount.exception.UnsuffcientBalanceException;

import java.math.BigDecimal;
import java.util.Date;



public class BankAccountService {

	private final Account bankAccount;

	public BankAccountService(Account bankAccount) {
		this.bankAccount = bankAccount;
	}

	public void withdraw(BigDecimal withdrawalAmount) {
		final BigDecimal actualBalanceValue = bankAccount.getBalance();
		if (actualBalanceValue.compareTo(withdrawalAmount) > 0) {
			bankAccount.setBalance(actualBalanceValue.subtract(withdrawalAmount));
			Transaction withdrawalTransaction = new Transaction(new Date(), withdrawalAmount, Operation.WITHDRAWAL, bankAccount.getBalance());
			bankAccount.getTransactionList().add(withdrawalTransaction);
		}
		else {
			throw new UnsuffcientBalanceException("Your balance is not sufficient");
		}
	}


	public void deposit(BigDecimal depositAmount) {
		bankAccount.setBalance(bankAccount.getBalance().add(depositAmount));
		Transaction depositTransaction = new Transaction(new Date(), depositAmount, Operation.DEPOSIT, bankAccount.getBalance());
		bankAccount.getTransactionList().add(depositTransaction);
	}

}
