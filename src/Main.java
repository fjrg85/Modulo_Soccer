import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicInteger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    final static ArrayList<Team> teams = new ArrayList<>();
    final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option;
        do {
            System.out.println("\n--- Soccer Menu ---");
            System.out.println("1. Create Team");
            System.out.println("2. Add Team player");
            System.out.println("3. Show Team");
            System.out.println("4. Delete Team");
            System.out.println("5. Delete Team player");
            System.out.println("6. Show Teams");
            System.out.println("7. Match simulation");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> createTeam();
                case 2 -> addPlayerToTeam();
                case 3 -> showTeam();
                case 4 -> deleteTeam();
                case 5 -> delPlayerToTeam();
                case 6 -> showSummary();
                case 7 -> simulateMatch();
                case 0 -> System.out.println("¡Bye!");
                default -> System.out.println("Invalid option!!!");
            }
        } while (option != 0);
        scanner.close();
    }

    private static void createTeam() {
        System.out.print("Team name: ");
        String name = scanner.nextLine();
        System.out.print("Coach name: ");
        String coach = scanner.nextLine();

        Team team = new Team(name, coach);
        teams.add(team);
        System.out.println("Team created");
    }

    private static void deleteTeam() {
        System.out.print("Team name to be eliminated: ");
        String name = scanner.nextLine();
        Team team = findTeamByName(name);

        if (team != null) {
            teams.remove(team);
            System.out.println("Team deleted");
        } else {
            System.out.println("Team not found");
        }
    }

    private static void addPlayerToTeam() {
        System.out.print("Team name: ");
        String teamName = scanner.nextLine();
        Team team = findTeamByName(teamName);

        if (team != null) {
            System.out.print("Player name: ");
            String playerName = scanner.nextLine();
            System.out.print("Position: ");
            String position = scanner.nextLine();
            System.out.print("Number: ");
            int jerseyNumber = scanner.nextInt();
            System.out.print("Age: ");
            int age = scanner.nextInt();
            scanner.nextLine();

            Player player = new Player(playerName, position, jerseyNumber, age);
            team.addPlayer(player);
            System.out.println("Player add to team");
        } else {
            System.out.println("Team not found");
        }
    }

    private static void delPlayerToTeam() {
        System.out.print("Team name: ");
        String teamName = scanner.nextLine();
        Team team = findTeamByName(teamName);

        if (team != null) {
            System.out.print("Number of the player to be eliminated: ");
            int jersey = scanner.nextInt();
            scanner.nextLine();

            boolean removed = team.removePlayerByJersey(jersey);
            if (removed) {
                System.out.println("Player deleted");
            } else {
                System.out.println("Player not found");
            }
        } else {
            System.out.println("Team not found");
        }
    }

    private static void showTeam() {
        ListTeamsNum();
        if(!teams.isEmpty()){
            System.out.println("Id Number");
            int pos = Integer.parseInt(scanner.nextLine());
            SearchTeamNum(pos);
        }
        else{
            System.out.println("Team is empty");
        }
    }

    private static void showSummary() {
        System.out.println("\n--- Summary ---");
        for (Team team : teams) {
            System.out.print(team.getName() + ": ");
            ArrayList<String> names = team.getPlayerNames();
            System.out.println(String.join(", ", names));
        }
    }

    private static void simulateMatch() {
        System.out.print("Team 1: ");
        String team1Name = scanner.nextLine();
        System.out.print("Team 2: ");
        String team2Name = scanner.nextLine();

        Team team1 = findTeamByName(team1Name);
        Team team2 = findTeamByName(team2Name);

        if (team1 != null && team2 != null) {
            int goals1 = (int)(Math.random() * 5);
            int goals2 = (int)(Math.random() * 5);
            System.out.println("Result: " + team1.getName() + " " + goals1 + " - " + goals2 + " " + team2.getName());
        } else {
            System.out.println("One or both teams don't exist");
        }
    }

    private static Team findTeamByName(String name) {
        for (Team t : teams) {
            if (t.getName().equalsIgnoreCase(name)) {
                return t;
            }
        }
        return null;
    }

    private static void ListTeamsNum(){
        AtomicInteger counter = new AtomicInteger(1);
        teams.forEach((team) -> {
            System.out.println(counter + "-" + team.getName());
            counter.incrementAndGet();
        });
    }

    private static void SearchTeamNum(int pos) {
        if(pos> 0 && pos <= teams.size()) {
            teams.get(pos-1).displayTeamInfo();
        }
        else {
            System.out.println("Team not found");
        }
    }
}