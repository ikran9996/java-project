import java.util.Scanner;
public class EVC{
  static Scanner input = new Scanner(System.in);
  static int pin = 5102;
  static double balance = 300.0;
  static double bankBalance = 100.0;
  static String userName = "ikram Mohamud warsame";
  static String id = "c1240265";

  public static void main(String[] args) {
    String code = "*770#";
    String codentered = input.nextLine();

    if (codentered.equalsIgnoreCase("*770#")){
      if (!loginSystem()) return;
      int option;
      do {
        showMenu();
        option = input.nextInt();
        handleOption(option);
      } while (option != 10);

      System.out.println("Mahadsanid isticmaalka EVC Plus, " + userName + ". Nabadgelyo ");
    }
  }

  //  Method muhiim ah Login system ka oo xaqiijiya PIN
  public static boolean loginSystem() {
    int attempts = 3;
    while (attempts > 0) {
      System.out.print("Fadlan geli PIN-kaaga: ");
      int enteredPin = input.nextInt();

      if (enteredPin == pin) {
        System.out.println("\nKusoo dhawoow EVC Plus, " + userName + "!\n");
        return true;
      } else {
        attempts--;
        if (attempts > 0) {
          System.out.println("PIN waa khalad. Waxaa kuu haray " + attempts + " isku day.");
        } else {
          System.out.println("Akoonka waa la xiray.");
        }
      }
    }
    return false;
  }

  //  Method muhiim u ah Menuga doorashooyinka
  public static void showMenu() {
    System.out.println("\n========== EVC PLUS ==========");
    System.out.println("1. Itus Haraaga");
    System.out.println("2. Kaarka Hadalka");
    System.out.println("3. Bixi Bill");
    System.out.println("4. U Wareeji EVC Plus");
    System.out.println("5. Last Action");
    System.out.println("6. Salaam Bank");
    System.out.println("7. Maareynta (PIN Change)");
    System.out.println("8. Taaj");
    System.out.println("9. Bill Payment");
    System.out.println("10. Exit");
    System.out.print("Dooro: ");
  }

  //  Method muhiim u ah Wax ka qabashada doorashooyinka user ka
  public static void handleOption(int option) {
    switch (option) {
      case 1 -> showBalance(balance);
      case 2 -> airtimeRecharge(balance);
      case 3 -> billPayment(balance);
      case 4 -> transferEvc(balance);
      case 5 -> lastAction();
      case 6 -> salaamBank(bankBalance);
      case 7 -> changePin(pin);
      case 8 -> taajTransfer(balance);
      case 9 -> billPay(balance);
      case 10 -> {}
      default -> System.out.println("Doorasho khaldan.");
    }
  }

  //  Method muhiim u ah Tusi haraaga user ka
  public static void showBalance(double balance) {
    System.out.println("Haraagaagu waa $" + balance);
  }

  public static void airtimeRecharge(double bal) {
    System.out.print("Geli lacagta kaarka hadalka: ");
    double amount = input.nextDouble();
    if (amount <= bal) {
      System.out.println("Waxaad ku shubtay $" + amount + " kaarka hadalka.");
    } else {
      System.out.println("Haraagaaga kuma filna.");
    }
  }

  public static void billPayment(double bal) {
    System.out.print("Geli Bill Number: ");
    String billNumber = input.next();
    System.out.print("Geli lacagta: ");
    double amount = input.nextDouble();
    if (amount <= bal) {
      System.out.println("Bill-ka " + billNumber + " si guul leh ayaa loo bixiyay.");
    } else {
      System.out.println("Haraagaaga kuguma filna.");
    }
  }

  // Method muhiim u ah  uwareejinta lacag EVC Plus
  public static void transferEvc(double bal) {
    System.out.print(" fadlan Geli numberka aad lacag u dirayso: ");
    String mobileNumber = input.next();
    System.out.print("Geli lacagta: ");
    double amount = input.nextDouble();
    if (amount <= bal) {
      System.out.println("Waxaad u dirtay $" + amount + " numberka " + mobileNumber);
    } else {
      System.out.println("Haraagaaga kuguma filna.");
    }
  }

  public static void lastAction() {
    System.out.println("Last Action: Wax hawl ah lama qaban.");
  }

  public static void salaamBank(double bankBal) {
    System.out.println("Salaam Bank");
    System.out.println("1. Deposit\n2. Withdraw\n3. Check Balance");
    int bankOption = input.nextInt();

    if (bankOption == 1) {
      System.out.print("Geli lacagta aad dhigeyso: ");
      double deposit = input.nextDouble();
      System.out.println("Waxaad dhigatay $" + deposit);
    } else if (bankOption == 2) {
      System.out.print("Geli lacagta aad kala baxayso: ");
      double withdraw = input.nextDouble();
      System.out.println("Waxaad kala baxday $" + withdraw);
    } else if (bankOption == 3) {
      System.out.println("Haraagaaga Salaam Bank waa $" + bankBal);
    } else {
      System.out.println("Doorasho khaldan.");
    }
  }

  public static void changePin(int badel) {
    System.out.print("Geli PIN cusub: ");
    int newPin = input.nextInt();
    pin = newPin;
    System.out.println("PIN-kaaga cusub waa la beddelay.");
  }

  public static void taajTransfer(double bal) {
    System.out.print("Geli numberka Taaj: ");
    String taajNumber = input.next();
    System.out.print("Geli lacagta: ");
    double amount = input.nextDouble();
    if (amount <= bal) {
      System.out.println("Waxaad u dirtay $" + amount + " (Taaj) numberka " + taajNumber);
    } else {
      System.out.println("Haraagaaga kuma filna.");
    }
  }

  public static void billPay(double bal) {
    System.out.print("Geli Bill Payment number: ");
    String payBill = input.next();
    System.out.print("Geli lacagta: ");
    double amount = input.nextDouble();
    if (amount <= bal) {
      System.out.println("Bill Payment " + payBill + " si guul leh ayaa loo bixiyay.");
    } else {
      System.out.println("Haraagaaga kuma filna.");
    }
  }
}