/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasSQA;

/**
 *
 * @author faza
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    private BankAccount akun;

    @BeforeEach
    void setUp() {
        akun = new BankAccount(100000);
        System.out.println(">> Akun dibuat dengan saldo awal: 100000");
    }

    @Test
    void testDepositBerhasil() {
        akun.deposit(50000);
        assertEquals(150000, akun.getSaldo());
        System.out.println("testDepositBerhasil PASSED: saldo = " + akun.getSaldo());
    }

    @Test
    void testWithdrawBerhasil() {
        akun.withdraw(30000);
        assertEquals(70000, akun.getSaldo());
        System.out.println("testWithdrawBerhasil PASSED: saldo = " + akun.getSaldo());
    }

    @Test
    void testWithdrawGagal() {
        assertThrows(IllegalArgumentException.class, () -> {
            akun.withdraw(200000);
        });
        System.out.println("testWithdrawGagal PASSED: Exception saldo tidak cukup tertangkap");
    }
}
