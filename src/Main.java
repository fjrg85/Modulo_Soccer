import csv.CsvPersistence;
import csv.Persistence;
import entities.League;
import entities.Match;
import entities.Player;
import entities.Team;
import exceptions.DuplicateJerseyException;
import exceptions.PersistenceException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.nio.file.Paths;

public class Main {
    private static List<Team> teams = new ArrayList<>();
    private static List<Match> matches = new ArrayList<>();
    private static final String TEAMS_PATH = Paths.get("src", "data", "teams.csv").toString();
    private static final String PLAYERS_PATH = Paths.get("src", "data", "players.csv").toString();
    private static Persistence persistence = new CsvPersistence(TEAMS_PATH, PLAYERS_PATH);

    private static League league = new League();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();
        int option;
        do {
            printMenu();
            option = readInt();
            switch (option) {
                case 1 -> createTeam();
                case 2 -> deleteTeam();
                case 3 -> addPlayerToTeam();
                case 4 -> deletePlayerFromTeam();
                case 5 -> listPlayersOfTeam();
                case 6 -> showSummary();
                case 7 -> simulateMatch();
                case 8 -> showLeague();
                case 9 -> saveData();
                case 0 -> {
                    saveData();
                    System.out.println("Exiting. Data saved.");
                }
                default -> System.out.println("Invalid option.");
            }
        } while (option != 0);
    }

    private static void printMenu() {
        System.out.println("\n--- Soccer Menu ---");
        System.out.println("1. Create team");
        System.out.println("2. Delete team");
        System.out.println("3. Add player to team");
        System.out.println("4. Remove player from a team (by jersey)");
        System.out.println("5. List players of a team");
        System.out.println("6. General summary (matrix of names per team)");
        System.out.println("7. Simulate match between two teams");
        System.out.println("8. Show standings (league)");
        System.out.println("9. Save data now");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void loadData() {
        try {
            teams = persistence.loadTeams();
            teams.forEach(league::registerTeam);
            System.out.println("Teams loaded: " + teams.size());
        } catch (PersistenceException e) {
            System.out.println("Could not load data: " + e.getMessage());
            teams = new ArrayList<>();
        }
    }

    private static void saveData() {
        try {
            persistence.saveTeams(teams);
            System.out.println("Data saved successfully.");
        } catch (PersistenceException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private static void createTeam() {
        System.out.print("entities.Team name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        if (findTeamByName(name) != null) {
            System.out.println("A team with that name already exists.");
            return;
        }
        System.out.print("Coach name: ");
        String coach = scanner.nextLine().trim();
        Team t = new Team(name, coach);
        teams.add(t);
        league.registerTeam(t);
        System.out.println("entities.Team created successfully.");
    }

    private static void deleteTeam() {
        System.out.print("entities.Team name to delete: ");
        String name = scanner.nextLine().trim();
        Team t = findTeamByName(name);
        if (t == null) {
            System.out.println("entities.Team not found.");
            return;
        }
        teams.remove(t);
        league.deregisterTeam(t.getName());
        System.out.println("entities.Team deleted.");
    }

    private static void addPlayerToTeam() {
        System.out.print("entities.Team name: ");
        String teamName = scanner.nextLine().trim();
        Team team = findTeamByName(teamName);
        if (team == null) {
            System.out.println("entities.Team not found.");
            return;
        }
        System.out.print("entities.Player name: ");
        String playerName = scanner.nextLine().trim();
        System.out.print("Position: ");
        String position = scanner.nextLine().trim();
        System.out.print("Jersey number (integer): ");
        int jersey = readInt();
        System.out.print("Age: ");
        int age = readInt();

        try {
            team.addPlayer(new Player(playerName, position, jersey, age));
            System.out.println("entities.Player added to team.");
        } catch (DuplicateJerseyException e) {
            System.out.println("Cannot add player: " + e.getMessage());
        }
    }

    private static void deletePlayerFromTeam() {
        System.out.print("entities.Team name: ");
        String teamName = scanner.nextLine().trim();
        Team team = findTeamByName(teamName);
        if (team == null) {
            System.out.println("entities.Team not found.");
            return;
        }
        System.out.print("Jersey of the player to remove: ");
        int jersey = readInt();
        boolean removed = team.removePlayerByJersey(jersey);
        if (removed) System.out.println("entities.Player removed.");
        else System.out.println("entities.Player not found in the team.");
    }

    private static void listPlayersOfTeam() {
        System.out.print("entities.Team name: ");
        String teamName = scanner.nextLine().trim();
        Team team = findTeamByName(teamName);
        if (team == null) {
            System.out.println("entities.Team not found.");
            return;
        }
        team.listPlayers();
    }

    private static void showSummary() {
        System.out.println("\n--- General summary (matrix of names per team) ---");
        for (Team t : teams) {
            System.out.print(t.getName() + ": ");
            List<String> names = t.getPlayerNames();
            if (names.isEmpty()) System.out.println("[no players]");
            else System.out.println(String.join(", ", names));
        }
    }

    private static void simulateMatch() {
        System.out.print("entities.Team 1: ");
        String name1 = scanner.nextLine().trim();
        System.out.print("entities.Team 2: ");
        String name2 = scanner.nextLine().trim();
        if (name1.equalsIgnoreCase(name2)) {
            System.out.println("Cannot simulate a match between the same team.");
            return;
        }
        Team t1 = findTeamByName(name1);
        Team t2 = findTeamByName(name2);
        if (t1 == null || t2 == null) {
            System.out.println("One or both teams do not exist.");
            return;
        }
        int goals1 = (int) (Math.random() * 6); // 0-5
        int goals2 = (int) (Math.random() * 6);
        System.out.println("Result: " + t1.getName() + " " + goals1 + " - " + goals2 + " " + t2.getName());
        Match m = new Match(t1.getName(), t2.getName(), goals1, goals2);
        matches.add(m);
        league.applyMatchResult(m);
    }

    private static void showLeague() {
        System.out.println("\n--- Standings ---");
        List<String> standings = league.standings();
        if (standings.isEmpty()) System.out.println("[no matches played]");
        else standings.forEach(System.out::println);
    }

    private static Team findTeamByName(String name) {
        for (Team t : teams) {
            if (t.getName().equalsIgnoreCase(name)) return t;
        }
        return null;
    }

    private static int readInt() {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Try again: ");
            }
        }
    }
}