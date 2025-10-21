package test.entities;

import entities.Bank;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    @Test
    public void testDepositIncreasesBalance() {
        Bank bank = new Bank();
        bank.deposit(100.0);


        assertEquals(100.0, bank.getBalance(), 0.0001);
    }

    @Test
    public void testWithdrawDecreasesBalance() {
        Bank bank = new Bank();
        bank.deposit(200.0);
        bank.withdraw(50.0); // Tenta sacar 50.0


        assertEquals(145.0, bank.getBalance(), 0.0001);
    }

    @Test
    public void testWithdrawMoreThanBalanceDoesNotChangeBalance() {
        Bank bank = new Bank();
        bank.deposit(50.0);

        // Tenta sacar 100. O saque (100 + 5 de taxa) é 105.
        // O saldo (50) é insuficiente. O saldo não deve mudar.
        bank.withdraw(100.0);

        assertEquals(50.0, bank.getBalance(), 0.0001);
    }
}