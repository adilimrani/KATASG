package test.java.com.bankaccount.service;

import static org.hamcrest.MatcherAssert.assertThat;
//import static org.hamcrest.Matchers.containsInAnyOrder;
//import static org.hamcrest.Matchers.hasSize;


import java.math.BigDecimal;
import java.util.Date;
import java.util.List;



import main.java.com.bankaccount.domain.Account;
import main.java.com.bankaccount.service.AccountStatement
import main.java.com.bankaccount.service.BankAccountService;
import main.java.com.bankaccount.utils.DateUtils;
import org.junit.Test;

public class TestAccountStatement implements DateUtils {


	@Test
	public void shouldPrintStatement() {
		final BigDecimal balance = BigDecimal.valueOf(100);
		Account account = new Account("ACCOUNT1", "CUSTOMER1", balance);
		final BankAccountService bankAccountService = new BankAccountService(account);
		final BigDecimal withdrawalAmount = BigDecimal.valueOf(60);
		final BigDecimal depositAmount = BigDecimal.valueOf(35);


		bankAccountService.withdraw(withdrawalAmount);
		bankAccountService.deposit(depositAmount);
		AccountStatement accountStatement = new AccountStatement(account);

		final List<String> statement = accountStatement.getStatement();
		assertThat(statement, hasSize(2));
		final String withdrawalOp = String.format("WITHDRAWAL, %s, %s, 40", format(new Date()), withdrawalAmount.toPlainString());
		final String depositOp = String.format("DEPOSIT, %s, %s, 75", format(new Date()), depositAmount.toPlainString());
		assertThat(statement, containsInAnyOrder(withdrawalOp, depositOp));
	}

}
