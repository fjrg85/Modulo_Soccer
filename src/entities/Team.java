package entities;

import exceptions.DuplicateJerseyException;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private final String name;
    private final String coach;
    private final List<Player> players = new ArrayList<>();

    public Team(String name, String coach) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Invalid team name");
        this.name = name;
        this.coach = coach == null ? "" : coach;
    }

    public String getName() {
        return name;
    }

    public String getCoach() {
        return coach;
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public void addPlayer(Player p) {
        for (Player existing : players) {
            if (existing.getJerseyNumber() == p.getJerseyNumber()) {
                throw new DuplicateJerseyException("Jersey " + p.getJerseyNumber() + " already exists in team " + name);
            }
        }
        players.add(p);
    }

    public boolean removePlayerByJersey(int jersey) {
        return players.removeIf(p -> p.getJerseyNumber() == jersey);
    }

    public void listPlayers() {
        System.out.println("\nPlayers of team " + name + " (Coach: " + coach + "):");
        if (players.isEmpty()) {
            System.out.println("[no players]");
            return;
        }
        for (Player p : players) p.displayInfo();
    }

    public List<String> getPlayerNames() {
        List<String> out = new ArrayList<>();
        for (Player p : players) out.add(p.getName());
        return out;
    }
}