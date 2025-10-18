package entities;

public class Player {
    private final String name;
    private final String position;
    private final int jerseyNumber;
    private final int age;

    public Player(String name, String position, int jerseyNumber, int age) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Invalid name");
        this.name = name;
        this.position = position == null ? "" : position;
        this.jerseyNumber = jerseyNumber;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public int getAge() {
        return age;
    }

    public void displayInfo() {
        System.out.println(" - " + name + " | Position: " + position + " | Jersey: " + jerseyNumber + " | Age: " + age);
    }
}