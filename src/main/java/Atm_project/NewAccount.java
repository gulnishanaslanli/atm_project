package Atm_project;
import java.util.Scanner;
public class NewAccount {
    private String ad;
    private String soyad;
    private int pin;
    private ValyutaType valyuta;
    private double balance;
    public void waitResponse(){
        try {
            Thread.sleep(2000);
        }catch (InterruptedException e){
            throw  new RuntimeException(e);
        }
    }

    public void deleteAccount() {
        if (ad == null) {
            System.out.println("Sisdemde  isdifadeci yoxddur");
            waitResponse();
            return;
        }
        Scanner scanner  =  new Scanner(System.in);
        System.out.println("Hesabi silmek ucun PIN yazin");
        while(true) {
            if (scanner.hasNextInt()){

                int pin = scanner.nextInt();
              if (this.pin==pin){
                    System.out.println(ad + " " + soyad + " adli hesab ugurla silindi");
                    ad = "";
                    soyad = "";
                    pin = 0;
                    valyuta = null;
                    balance = 0.0;
                    break;
                }else {
                    System.out.println("Girdiyiniz PIN yanlishdir");
                }
            }
            else{
                System.out.println("Zehmet olmasa yalniz reqe daxil edn");
                scanner.next();
            }
        }
        withdraw();

    }



    public void changePin(){
        if (ad == null) {
            System.out.println("Sisdemde  isdifadeci yoxddur");
            waitResponse();
            return;
        }
        System.out.println("PIN kodu deyishmek ucun Ad soyadinizi yazin: Numune (Eli Eliyev)");
        Scanner scanner = new Scanner(System.in);

        while(true){
            String adSoyad = scanner.nextLine();
            System.out.println("Pin yazin");
            if (adSoyad.equals(ad + " "+soyad)){
                System.out.println("ad soyad duzgundur, Yeni pin kodu yazin");
                while (true){
                    if (scanner.hasNextInt()){
                        int yeniPin = scanner.nextInt();
                        if (yeniPin ==pin){
                            System.out.println("Yeni PIN kohne PIN ile eyni ola bilmez ");
                        }
                        else if (yeniPin >= 1000 && yeniPin<=9999){
                            pin = yeniPin;
                            System.out.println("PIN ugurla deyishdi");
                            break;
                        }else {
                            System.out.println("PIN 4 reqemli olmalidir.Zehmet olmasa duzgun pin yazin");
                            scanner.next();
                        }
                    }else {
                        System.out.println("PIN yalniz reqemlerden ibaret olmalidir");
                    }
                }
                break;
            }else{
                System.out.println("Girdiyiniz ad soyad yanlisdir");
            }
        }
        withdraw();

    }

    public String viewAccountBalance(){
        if (ad == null) {
            System.out.println("Sisdemde  isdifadeci yoxddur");
            waitResponse();
            return "";
        }
String balanceInfo ="Cari balans: "+balance +" "+ valyuta.getValyutaAd();
        System.out.println(balanceInfo);
        waitResponse();
        return balanceInfo;
    }

    public void withdraw() {
        if (ad == null) {
            System.out.println("Sisdemde  isdifadeci yoxddur");
            waitResponse();
            return;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Zehmet olmasa cixaris ucun mebleg yazin");
        while (true) {
            double money = 0;
            if (scanner.hasNextDouble()) {
                money = scanner.nextDouble();
                if (money <= 0) {
                    System.out.println("Zehmet olmasa duzgun mebleg daxil edin");

                    } else {
                    balance -= money;
                        System.out.println(money + " " + valyuta.getValyutaAd() + " ugurla cixarildi "+ viewAccountBalance());
                        break;
                    }
            } else {
                System.out.println("Zehmet olmasa yalniz reqem daxil edin");
                scanner.next();
            }
        }
        withdraw();
    }


    public void deposit() {
        if (ad == null) {
            System.out.println("Sisdemde  isdifadeci yoxddur");
            waitResponse();
            return;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Depozit ucun mebleq yazin");
        // 1 ci sert inputun doule oldugunu yoxla
        // 2 ci sert yalniz musbet edede icaze versin
        while (true) {
            double money = 0;
            if (scanner.hasNextDouble()) {
                money = scanner.nextDouble();
                if (money <= 0) {
                    System.out.println("Zehmet olmasa duzgun mebleg daxil edin");

                } else {
                    balance += money;
                    System.out.println(money + " " + valyuta.getValyutaAd() + " ugurla elave edildi."+viewAccountBalance());
                    break;
                }
            } else {
                System.out.println("Zehmet olmasa yalniz reqem daxil edin");
                scanner.next();
            }
        }
        waitResponse();
    }


    public void register() {
        if (ad != null) {
            System.out.println("Sisdemde artq isdifadeci movcuddur.Isdifadec ad" + ad);
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Zehmet olmasa adinizi yazin: ");
        String ad = scanner.nextLine();
        this.ad = ad;

        System.out.println("Zehmet olmasa soyadinizi yazin: ");
        String soyad = scanner.nextLine();
        this.soyad = soyad;

        while (true) {
            System.out.println("Zehmet olmasa pin yazin: ");
            int pin = scanner.nextInt();
            if (pin < 1000 || pin > 9999) System.out.println("Girdiyiniz kod 4 reqemlidir");
            else {
                this.pin = pin;
                break;
            }
        }
        scanner.nextLine();
        while (true) {
            System.out.println("Zehmet olmasa valyuta secin: ");
            String valyuta = scanner.nextLine();
            try {
                this.valyuta = ValyutaType.valueOf(valyuta.toUpperCase());
                break;
            } catch (IllegalArgumentException error) {
                System.out.println("DUzgun valyuta secin: AZN,USD, EUr ");
            }
        }
        System.out.println(ad + " adli hesab ugurla yaradildi,cari balans 0.0" + valyuta.getValyutaAd());
          waitResponse();
    }


}



