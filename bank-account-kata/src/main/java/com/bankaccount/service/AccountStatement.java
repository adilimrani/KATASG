package main.java.com.bankaccount.service;

import main.java.com.bankaccount.domain.Account;
import main.java.com.bankaccount.domain.Transaction;
import main.java.com.bankaccount.utils.DateUtils;

import java.util.List;
import java.util.stream.Collectors;



public class AccountStatement implements DateUtils {

	private final Account account;


	public AccountStatement(Account account) {
		this.account = account;
	}

	public List<String> getStatement() {
		final List<Transaction> transactionList = account.getTransactionList();
		return transactionList.stream()
				.map(tx -> tx.getOperation().toString() + ", " + format(tx.getDate()) + ", " + tx.getAmount().toEngineeringString() + ", " + tx.getBalance())
				.collect(Collectors.toList());
	}

}
