package task1;

import java.util.List;
import java.util.Scanner;

public class DictionaryApp {
    private static Dictionary dictionary = new Dictionary();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initDictionary();
        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            handleChoice(choice);
        }
    }

    private static void initDictionary() {
        dictionary.addWord("hello", "привет", "здравствуй");
        dictionary.addWord("world", "мир", "свет");
        dictionary.addWord("program", "программа", "программирование");
        dictionary.addWord("computer", "компьютер", "вычислитель");
        dictionary.addWord("book", "книга", "учебник");
        dictionary.addWord("cat", "кот", "кошка");
        dictionary.addWord("dog", "собака");
        dictionary.addWord("house", "дом", "жилище");
        dictionary.addWord("car", "машина", "автомобиль");
        dictionary.addWord("apple", "яблоко");
    }

    private static void showMenu() {
        System.out.println("\n=== АНГЛО-РУССКИЙ СЛОВАРЬ ===");
        System.out.println("1. Показать слово");
        System.out.println("2. Добавить перевод");
        System.out.println("3. Заменить перевод");
        System.out.println("4. Удалить перевод");
        System.out.println("5. Добавить слово");
        System.out.println("6. Заменить слово");
        System.out.println("7. Удалить слово");
        System.out.println("8. Показать все");
        System.out.println("9. Топ-10 популярных");
        System.out.println("10. Топ-10 непопулярных");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                System.out.print("Слово: ");
                dictionary.showWord(scanner.nextLine());
                break;
            case 2:
                System.out.print("Слово: ");
                String word = scanner.nextLine();
                System.out.print("Перевод: ");
                dictionary.addTranslation(word, scanner.nextLine());
                break;
            case 3:
                System.out.print("Слово: ");
                word = scanner.nextLine();
                System.out.print("Старый перевод: ");
                String oldT = scanner.nextLine();
                System.out.print("Новый перевод: ");
                dictionary.replaceTranslation(word, oldT, scanner.nextLine());
                break;
            case 4:
                System.out.print("Слово: ");
                word = scanner.nextLine();
                System.out.print("Перевод для удаления: ");
                dictionary.removeTranslation(word, scanner.nextLine());
                break;
            case 5:
                System.out.print("Новое слово: ");
                String newWord = scanner.nextLine();
                System.out.print("Перевод: ");
                dictionary.addWord(newWord, scanner.nextLine());
                break;
            case 6:
                System.out.print("Старое слово: ");
                String oldWord = scanner.nextLine();
                System.out.print("Новое слово: ");
                String newW = scanner.nextLine();
                dictionary.replaceWord(oldWord, newW);
                break;
            case 7:
                System.out.print("Слово для удаления: ");
                dictionary.removeWord(scanner.nextLine());
                break;
            case 8:
                dictionary.showAll();
                break;
            case 9:
                System.out.println("=== ТОП-10 ПОПУЛЯРНЫХ ===");
                List<Word> popular = dictionary.topPopular(10);
                popular.forEach(System.out::println);
                break;
            case 10:
                System.out.println("=== ТОП-10 НЕПОПУЛЯРНЫХ ===");
                List<Word> unpopular = dictionary.topUnpopular(10);
                unpopular.forEach(System.out::println);
                if (unpopular.isEmpty()) {
                    System.out.println("Нет слов с обращениями");
                }
                break;
            case 0:
                System.exit(0);
                break;
            default:
                System.out.println("Неверный выбор");
        }
    }
}
