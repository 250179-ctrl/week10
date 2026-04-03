package problem_2;

import java.util.Scanner;

public class BankApp {
    static void main() {
        BankAccount bankAccount=new BankAccount(500);
        System.out.printf("Balance: $%.2f\n",bankAccount.getBalance());
        double[]withdrawals={200,400,100};
        for (double amount : withdrawals) {
                try {
                    bankAccount.withdraw(amount);
                    System.out.printf("Withdrew $%.2f. Remaining balance: $%.2f\n",amount,bankAccount.getBalance());
                } catch (InsufficientFundsException e) {
                    System.out.println(e.getMessage());
                }
        }
    }


}
