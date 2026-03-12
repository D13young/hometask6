package task2;

public class Fine {
    private String type;
    private String city;
    private double amount;
    private String date;

    public Fine(String type, String city, double amount, String date) {
        this.type = type;
        this.city = city;
        this.amount = amount;
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public String getCity() {
        return city;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    @Override
    public String toString() {
        return String.format("Штраф: тип=%s, город=%s, сумма=%.2f, дата=%s", type, city, amount, date);
    }
}

