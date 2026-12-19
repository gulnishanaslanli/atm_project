package Atm_project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        NewAccount newAccount = new NewAccount();
        while(true) {
            System.out.println("***Bankomat programina xosh gelmisiz***");
            System.out.println("Zehmet olmasa sechim edin (1,2,3,4,5,6):" +
                    "\n 1.Qeydiyyat" +
                    "\n 2.Deposit" +
                    "\n 3.Withdraw" +
                    "\n 4.Balans gosder"+
                    "\n 5.Pin deyish"+
                    "\n 6.Hesabi sil");
            int secim = 0;
            Scanner scanner = new Scanner(System.in);
            secim = scanner.nextInt();
            if (secim == -100){
                System.out.println("Program dayanir...");
                break;
            }

            switch (secim) {
                case 1: {
                    newAccount.register();
                    break;
                }
                case 2: {
                    newAccount.deposit();
                    break;
                }
                case 3: {
                    newAccount.withdraw();
                    break;
                }
                case 4: {
                    newAccount.viewAccountBalance();
                    break;
                }
                case 5: {
                    newAccount.changePin();
                    break;
                }
                case 6:{
                    newAccount.deleteAccount();
                    break;
                }
                default: {
                    System.out.println("Yanlis sorgu, Zehmet olmasa (1,2,3,4) girin");
                }

            }


        }

    }

}
