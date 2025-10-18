package csv;

import entities.Player;
import entities.Team;
import exceptions.DuplicateJerseyException;
import exceptions.PersistenceException;

import java.io.*;
import java.util.*;

public class CsvPersistence implements Persistence {
    private final String teamsFile;
    private final String playersFile;

    public CsvPersistence(String teamsFile, String playersFile) {
        this.teamsFile = teamsFile;
        this.playersFile = playersFile;
    }

    @Override
    public void saveTeams(List<Team> teams) throws PersistenceException {
        try (BufferedWriter bwTeams = new BufferedWriter(new FileWriter(teamsFile));
             BufferedWriter bwPlayers = new BufferedWriter(new FileWriter(playersFile))) {

            // teams.csv: teamName;coach
            for (Team t : teams) {
                bwTeams.write(escape(t.getName()) + ";" + escape(t.getCoach()));
                bwTeams.newLine();
                // players.csv: teamName;playerName;position;jersey;age
                for (Player p : t.getPlayers()) {
                    bwPlayers.write(escape(t.getName()) + ";" +
                            escape(p.getName()) + ";" +
                            escape(p.getPosition()) + ";" +
                            p.getJerseyNumber() + ";" +
                            p.getAge());
                    bwPlayers.newLine();
                }
            }
        } catch (IOException e) {
            throw new PersistenceException("Error saving CSV", e);
        }
    }

    @Override
    public List<Team> loadTeams() throws PersistenceException {
        Map<String, Team> map = new LinkedHashMap<>();
        // load teams first
        try (BufferedReader brTeams = new BufferedReader(new FileReader(teamsFile))) {
            String line;
            while ((line = brTeams.readLine()) != null) {
                String[] parts = splitCsvLine(line);
                if (parts.length >= 2) {
                    String name = unescape(parts[0]);
                    String coach = unescape(parts[1]);
                    Team t = new Team(name, coach);
                    map.put(name.toLowerCase(), t);
                }
            }
        } catch (FileNotFoundException e) {
            // no teams file yet -> empty
        } catch (IOException e) {
            throw new PersistenceException("Error reading teams file", e);
        }

        // load players and attach to teams
        try (BufferedReader brPlayers = new BufferedReader(new FileReader(playersFile))) {
            String line;
            while ((line = brPlayers.readLine()) != null) {
                String[] parts = splitCsvLine(line);
                if (parts.length >= 5) {
                    String teamName = unescape(parts[0]);
                    String playerName = unescape(parts[1]);
                    String position = unescape(parts[2]);
                    int jersey = Integer.parseInt(parts[3]);
                    int age = Integer.parseInt(parts[4]);
                    Team t = map.get(teamName.toLowerCase());
                    if (t != null) {
                        try {
                            t.addPlayer(new Player(playerName, position, jersey, age));
                        } catch (DuplicateJerseyException ignored) {
                            // skip duplicate jersey when loading
                        }
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // no players file yet -> fine
        } catch (IOException e) {
            throw new PersistenceException("Error reading players file", e);
        }

        return new ArrayList<>(map.values());
    }

    private String escape(String s) {
        return s.replace("\\", "\\\\").replace(";", "\\;");
    }

    private String unescape(String s) {
        return s.replace("\\;", ";").replace("\\\\", "\\");
    }

    private String[] splitCsvLine(String line) {
        // simple split that respects escaped semicolons
        List<String> parts = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        boolean escape = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (escape) {
                sb.append(c);
                escape = false;
            } else {
                if (c == '\\') {
                    escape = true;
                } else if (c == ';') {
                    parts.add(sb.toString());
                    sb.setLength(0);
                } else {
                    sb.append(c);
                }
            }
        }
        parts.add(sb.toString());
        return parts.toArray(new String[0]);
    }
}