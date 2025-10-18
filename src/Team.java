import java.util.ArrayList;

public class Team {
    private String name;
    private String coach;
    private ArrayList<Player> players;

    public Team(String name, String coach) {
        this.name = name;
        this.coach = coach;
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void displayTeamInfo() {
        System.out.println("Team: " + name + " | DT: " + coach);
        System.out.println("Players:");
        for (Player p : players) {
            p.displayInfo();
        }
    }

    public String getName() {
        return name;
    }

    public String getCoach() {
        return coach;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCoach(String coach) {
        this.coach = coach;
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    public boolean removePlayerByJersey(int jersey) {
        return players.removeIf(p -> p.getJerseyNumber() == jersey);
    }

    public void listPlayers() {
        System.out.println(name + "'s Team players:");
        for (Player p : players) {
            p.displayInfo();
        }
    }

    public ArrayList<String> getPlayerNames() {
        ArrayList<String> names = new ArrayList<>();
        for (Player p : players) {
            names.add(p.getName());
        }
        return names;
    }

}