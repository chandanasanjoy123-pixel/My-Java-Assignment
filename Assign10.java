import java.util.Scanner;

// ---------------- MAIN MENU CLASS ----------------
class MainMenu {
    Scanner sc = new Scanner(System.in);

    public void showMenu() {
        int choice;

        do {
            System.out.println("\n... Main Menu ...");
            System.out.println("1. Convert Currency");
            System.out.println("2. Convert Temperature");
            System.out.println("3. Convert Distance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    new CurrencyMenu().showMenu();
                    break;
                case 2:
                    new TemperatureMenu().showMenu();
                    break;
                case 3:
                    new DistanceMenu().showMenu();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);
    }
}

// ---------------- CURRENCY MENU ----------------
class CurrencyMenu {
    Scanner sc = new Scanner(System.in);
    CurrencyConversion cc = new CurrencyConversion();

    public void showMenu() {
        int choice;

        do {
            System.out.println("\nCurrency Submenu..");
            System.out.println("1. Convert Rs to Dollar");
            System.out.println("2. Convert Rs to Pound");
            System.out.println("3. Convert Rs to Euro");
            System.out.println("4. Convert Rs to Dirham");
            System.out.println("5. Convert Rs to Mark");
            System.out.println("6. Convert Rs to Yen");
            System.out.println("7. Exit to Main Menu");

            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input!");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            if (choice >= 1 && choice <= 6) {
                System.out.print("Enter amount in Rs: ");
                double rs = sc.nextDouble();

                switch (choice) {
                    case 1: System.out.println("Dollar: " + cc.rsToDollar(rs)); break;
                    case 2: System.out.println("Pound: " + cc.rsToPound(rs)); break;
                    case 3: System.out.println("Euro: " + cc.rsToEuro(rs)); break;
                    case 4: System.out.println("Dirham: " + cc.rsToDirham(rs)); break;
                    case 5: System.out.println("Mark: " + cc.rsToMark(rs)); break;
                    case 6: System.out.println("Yen: " + cc.rsToYen(rs)); break;
                }
            } else if (choice != 7) {
                System.out.println("Invalid choice!");
            }

        } while (choice != 7);
    }
}

// ---------------- TEMPERATURE MENU ----------------
class TemperatureMenu {
    Scanner sc = new Scanner(System.in);
    TempConversion tc = new TempConversion();

    public void showMenu() {
        int choice;

        do {
            System.out.println("\nTemperature Submenu..");
            System.out.println("1. Convert Centigrade to Fahrenheit");
            System.out.println("2. Convert Fahrenheit to Centigrade");
            System.out.println("3. Exit to Main Menu");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input!");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Centigrade: ");
                    double c = sc.nextDouble();
                    System.out.println("Fahrenheit: " + tc.cToF(c));
                    break;
                case 2:
                    System.out.print("Enter Fahrenheit: ");
                    double f = sc.nextDouble();
                    System.out.println("Centigrade: " + tc.fToC(f));
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }
}

// ---------------- DISTANCE MENU ----------------
class DistanceMenu {
    Scanner sc = new Scanner(System.in);
    DistanceConversion dc = new DistanceConversion();

    public void showMenu() {
        int choice;

        do {
            System.out.println("\nDistance Submenu..");
            System.out.println("1. Convert Yards to Feet");
            System.out.println("2. Convert Miles to Km");
            System.out.println("3. Convert Km to Meter");
            System.out.println("4. Convert Meter to Centimetre");
            System.out.println("5. Exit to Main Menu");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input!");
                sc.next();
                continue;
            }

            choice = sc.nextInt();

            if (choice >= 1 && choice <= 4) {
                System.out.print("Enter value: ");
                double val = sc.nextDouble();

                switch (choice) {
                    case 1: System.out.println("Feet: " + dc.yardsToFeet(val)); break;
                    case 2: System.out.println("Km: " + dc.milesToKm(val)); break;
                    case 3: System.out.println("Meters: " + dc.kmToMeter(val)); break;
                    case 4: System.out.println("Centimetres: " + dc.meterToCm(val)); break;
                }
            } else if (choice != 5) {
                System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}

// ---------------- CONVERSION CLASSES ----------------
class CurrencyConversion {
    public double rsToDollar(double rs) { return rs / 83.0; }
    public double rsToPound(double rs) { return rs / 105.0; }
    public double rsToEuro(double rs) { return rs / 90.0; }
    public double rsToDirham(double rs) { return rs / 22.5; }
    public double rsToMark(double rs) { return rs / 45.0; }
    public double rsToYen(double rs) { return rs / 0.55; }
}

class TempConversion {
    public double cToF(double c) { return (c * 9/5) + 32; }
    public double fToC(double f) { return (f - 32) * 5/9; }
}

class DistanceConversion {
    public double yardsToFeet(double y) { return y * 3; }
    public double milesToKm(double m) { return m * 1.609; }
    public double kmToMeter(double km) { return km * 1000; }
    public double meterToCm(double m) { return m * 100; }
}

// ---------------- MAIN DRIVER CLASS ----------------
public class Assign10 {
    public static void main(String[] args) {
        new MainMenu().showMenu();
    }
