package test.java.com.bankaccount.service;

import static org.hamcrest.core.Is.is;
import static org.junit.Assert.assertThat;

import java.math.BigDecimal;
import java.util.Date;


import main.java.com.bankaccount.domain.Account;
import main.java.com.bankaccount.domain.Operation;
import main.java.com.bankaccount.domain.Transaction;
import main.java.com.bankaccount.exception.UnsuffcientBalanceException;
import main.java.com.bankaccount.service.BankAccountService;
import main.java.com.bankaccount.utils.DateUtils;
import org.hamcrest.Matcher;
import org.junit.Test;

public class TestBankAccountService implements DateUtils {


	@Test
	public void testWithdrawalNormalScenario() {
		final BigDecimal balance = BigDecimal.valueOf(100);
		Account account = new Account("ACCOUNT1", "CUSTOMER1", balance);

		final BankAccountService bankAccountService = new BankAccountService(account);
		final BigDecimal withdrawalAmount = BigDecimal.valueOf(60);
		bankAccountService.withdraw(withdrawalAmount);

		final Matcher<BigDecimal> expextedBalance = is(BigDecimal.valueOf(40));
		assertThat(account.getBalance(), expextedBalance);
		assertThat(account.getTransactionList().size(), is(1));
		final Transaction transaction = account.getTransactionList().get(0);
		assertThat(transaction.getAmount(), is(withdrawalAmount));
		assertThat(transaction.getOperation(), is(Operation.WITHDRAWAL));
		assertThat(format(transaction.getDate()), is(format(new Date())));
		assertThat(transaction.getBalance(), expextedBalance);
	}

	@Test(expected = UnsuffcientBalanceException.class)
	public void testWithdrawalUnsufficientBalance() {
		Account account = new Account("ACCOUNT1", "CUSTOMER1", BigDecimal.valueOf(100));

		final BankAccountService bankAccountService = new BankAccountService(account);
		bankAccountService.withdraw(BigDecimal.valueOf(1000));
	}

	@Test
	public void testDeposit() {
		final BigDecimal balance = BigDecimal.valueOf(100);
		Account account = new Account("ACCOUNT1", "CUSTOMER1", balance);


		final BankAccountService bankAccountService = new BankAccountService(account);
		final BigDecimal depositAmount = BigDecimal.valueOf(200);
		bankAccountService.deposit(depositAmount);

		final BigDecimal expectedBalance = BigDecimal.valueOf(300);

		assertThat(account.getBalance(), is(expectedBalance));
		assertThat(account.getTransactionList().size(), is(1));
		final Transaction transaction = account.getTransactionList().get(0);
		assertThat(transaction.getAmount(), is(depositAmount));
		assertThat(transaction.getOperation(), is(Operation.DEPOSIT));
		assertThat(format(transaction.getDate()), is(format(new Date())));
		assertThat(transaction.getBalance(), is(expectedBalance));
	}
}
