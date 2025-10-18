public class Player {
    private String name;
    private String position;
    private int jerseyNumber;
    private int age;

    public Player(String name, String position, int jerseyNumber, int age) {
        this.name = name;
        this.position = position;
        this.jerseyNumber = jerseyNumber;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Player: " + name + " | Position: " + position +
                " | Number: " + jerseyNumber + " | Age: " + age);
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    public int getJerseyNumber() {
        return jerseyNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setJerseyNumber(int jerseyNumber) {
        this.jerseyNumber = jerseyNumber;
    }

    public void setAge(int age) {
        this.age = age;
    }
}