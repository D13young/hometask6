package task2;

import java.util.ArrayList;
import java.util.List;

public class Person {
    private String pin;
    private String name;
    private String address;
    private List<Fine> fines;

    public Person(String pin, String name, String address) {
        this.pin = pin;
        this.name = name;
        this.address = address;
        this.fines = new ArrayList<>();
    }

    public String getPin() {
        return pin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Fine> getFines() {
        return new ArrayList<>(fines);
    }

    public void addFine(Fine fine) {
        fines.add(fine);
    }

    public boolean removeFine(Fine fine) {
        return fines.remove(fine);
    }

    public void clearFines() {
        fines.clear();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Человек: PIN=%s, Имя=%s, Адрес=%s\n", pin, name, address));
        if (fines.isEmpty()) {
            sb.append("  Штрафов нет\n");
        } else {
            sb.append("  Штрафы:\n");
            for (int i = 0; i < fines.size(); i++) {
                sb.append(String.format("    %d. %s\n", i+1, fines.get(i)));
            }
        }
        return sb.toString();
    }
}

