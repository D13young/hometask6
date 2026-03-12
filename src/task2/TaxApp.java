package task2;

import java.util.Scanner;

public class TaxApp {
    private static TaxDatabase db = new TaxDatabase();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initDatabase();
        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            handleChoice(choice);
        }
    }

    private static void initDatabase() {
        db.addPerson("12345", "Иванов Иван", "Москва, ул. Ленина 1");
        db.addPerson("67890", "Петров Петр", "СПб, Невский 2");
        db.addPerson("11111", "Сидоров Сидор", "Москва, Тверская 3");
        
        db.addFine("12345", "Скорость", "Москва", 5000.0, "2025-01-15");
        db.addFine("12345", "Парковка", "Москва", 2000.0, "2026-02-10");
        db.addFine("67890", "Скорость", "СПб", 7000.0, "2026-01-20");
        db.addFine("67890", "Алкоголь", "СПб", 30000.0, "2025-03-05");
        db.addFine("11111", "Парковка", "Москва", 1500.0, "2024-02-28");
    }

    private static void showMenu() {
        System.out.println("\n=== БАЗА ШТРАФОВ НАЛОГОВОЙ ===");
        System.out.println("1. Полная распечатка");
        System.out.println("2. По PIN");
        System.out.println("3. По типу штрафа");
        System.out.println("4. По городу");
        System.out.println("5. Добавить человека");
        System.out.println("6. Добавить штраф");
        System.out.println("7. Удалить штраф");
        System.out.println("8. Заменить данные человека");
        System.out.println("9. Удалить человека");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                db.printAll();
                break;
            case 2:
                System.out.print("PIN: ");
                db.printByPin(scanner.nextLine());
                break;
            case 3:
                System.out.print("Тип штрафа: ");
                db.printByType(scanner.nextLine());
                break;
            case 4:
                System.out.print("Город: ");
                db.printByCity(scanner.nextLine());
                break;
            case 5:
                System.out.print("PIN: ");
                String pin = scanner.nextLine();
                System.out.print("Имя: ");
                String name = scanner.nextLine();
                System.out.print("Адрес: ");
                db.addPerson(pin, name, scanner.nextLine());
                break;
            case 6:
                System.out.print("PIN: ");
                pin = scanner.nextLine();
                System.out.print("Тип: ");
                String type = scanner.nextLine();
                System.out.print("Город: ");
                String city = scanner.nextLine();
                System.out.print("Сумма: ");
                double amount = scanner.nextDouble();
                scanner.nextLine();
                System.out.print("Дата: ");
                db.addFine(pin, type, city, amount, scanner.nextLine());
                break;
            case 7:
                System.out.print("PIN: ");
                pin = scanner.nextLine();
                System.out.println("Удаление всех штрафов для PIN (y/n): ");
                if (scanner.nextLine().equalsIgnoreCase("y")) {
                    db.removePerson(pin);
                }
                break;
            case 8:
                System.out.print("PIN: ");
                pin = scanner.nextLine();
                System.out.print("Новое имя: ");
                name = scanner.nextLine();
                System.out.print("Новый адрес: ");
                db.updatePerson(pin, name, scanner.nextLine());
                break;
            case 9:
                System.out.print("PIN для удаления: ");
                db.removePerson(scanner.nextLine());
                break;
            case 0:
                System.exit(0);
                break;
            default:
                System.out.println("Неверный выбор");
        }
    }
}

