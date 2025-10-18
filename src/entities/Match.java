package entities;

public class Match {
    private final String teamA;
    private final String teamB;
    private final int goalsA;
    private final int goalsB;

    public Match(String teamA, String teamB, int goalsA, int goalsB) {
        this.teamA = teamA;
        this.teamB = teamB;
        this.goalsA = goalsA;
        this.goalsB = goalsB;
    }

    public String getTeamA() { return teamA; }
    public String getTeamB() { return teamB; }
    public int getGoalsA() { return goalsA; }
    public int getGoalsB() { return goalsB; }
}