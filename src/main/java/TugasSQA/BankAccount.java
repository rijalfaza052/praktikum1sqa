/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasSQA;

/**
 *
 * @author faza
 */
public class BankAccount {
    private double saldo;

    public BankAccount(double saldoAwal) {
        this.saldo = saldoAwal;
    }

    public double getSaldo() {
        return saldo;
    }

    public void deposit(double jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah deposit harus lebih dari 0");
        }
        saldo += jumlah;
    }

    public void withdraw(double jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah withdraw harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new IllegalArgumentException("Saldo tidak cukup");
        }
        saldo -= jumlah;
    }
}

