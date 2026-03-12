package task2;

import java.util.*;

public class TaxDatabase {
    private Map<String, Person> people;

    public TaxDatabase() {
        people = new HashMap<>();
    }

    public void addPerson(String pin, String name, String address) {
        if (!people.containsKey(pin)) {
            people.put(pin, new Person(pin, name, address));
        }
    }

    public void addFine(String pin, String type, String city, double amount, String date) {
        Person person = people.get(pin);
        if (person != null) {
            person.addFine(new Fine(type, city, amount, date));
        }
    }

    public boolean removeFine(String pin, Fine fine) {
        Person person = people.get(pin);
        return person != null && person.removeFine(fine);
    }

    public void updatePerson(String pin, String newName, String newAddress) {
        Person person = people.get(pin);
        if (person != null) {
            person.setName(newName);
            person.setAddress(newAddress);
        }
    }

    public void removePerson(String pin) {
        people.remove(pin);
    }

    public void printAll() {
        if (people.isEmpty()) {
            System.out.println("База пуста");
            return;
        }
        people.values().forEach(System.out::println);
    }

    public void printByPin(String pin) {
        Person person = people.get(pin);
        if (person != null) {
            System.out.println(person);
        } else {
            System.out.println("Человек не найден: " + pin);
        }
    }

    public void printByType(String type) {
        boolean found = false;
        for (Person person : people.values()) {
            for (Fine fine : person.getFines()) {
                if (fine.getType().equalsIgnoreCase(type)) {
                    System.out.println(person);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Штрафы типа '" + type + "' не найдены");
        }
    }

    public void printByCity(String city) {
        boolean found = false;
        for (Person person : people.values()) {
            for (Fine fine : person.getFines()) {
                if (fine.getCity().equalsIgnoreCase(city)) {
                    System.out.println(person);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("Штрафы из города '" + city + "' не найдены");
        }
    }
}

