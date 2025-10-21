package entities;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int numb = sc.nextInt();
        System.out.print("Enter Account Holder: ");
        sc.nextLine();
        String holder = sc.nextLine();
        System.out.print("Do you want make a deposity? (Y/N) -> ");
        String respD = sc.nextLine();
        Bank bank = new Bank(numb, holder); // chamando o contrutor da classe

        //para testar caso a resposta for sim ao deposito
        if (respD.equalsIgnoreCase("y")) {
            System.out.print("Enter deposit value -> ");
            double value = sc.nextDouble();
            double result = bank.deposit(value);
        }

        System.out.print("Do you want make a withdraw? (Y/N) -> ");
        sc.nextLine();
        String respW = sc.nextLine();

        if (respW.equalsIgnoreCase("y")) {
            System.out.print("Enter withdraw value -> ");
            double value = sc.nextDouble();
            double result = bank.withdraw(value);

            System.out.println("Account Data: ");
            System.out.println("-------------------------------");
            System.out.println("Account Data -> " + numb + "\nHolder -> " + bank.getHolder() + "\nBalance -> $" + bank.getBalance());
            System.out.println(" ");
            sc.close();
        }
    }
}