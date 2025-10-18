package entities;

import java.util.*;

public class League {
    private final Map<String, Integer> points = new HashMap<>();
    private final Map<String, Integer> goalsFor = new HashMap<>();
    private final Map<String, Integer> goalsAgainst = new HashMap<>();

    public void registerTeam(Team t) {
        String name = t.getName();
        points.putIfAbsent(name, 0);
        goalsFor.putIfAbsent(name, 0);
        goalsAgainst.putIfAbsent(name, 0);
    }

    public void deregisterTeam(String teamName) {
        points.remove(teamName);
        goalsFor.remove(teamName);
        goalsAgainst.remove(teamName);
    }

    public void applyMatchResult(Match m) {
        String a = m.getTeamA();
        String b = m.getTeamB();
        int ga = m.getGoalsA();
        int gb = m.getGoalsB();

        points.putIfAbsent(a, 0);
        points.putIfAbsent(b, 0);
        goalsFor.putIfAbsent(a, 0);
        goalsFor.putIfAbsent(b, 0);
        goalsAgainst.putIfAbsent(a, 0);
        goalsAgainst.putIfAbsent(b, 0);

        goalsFor.put(a, goalsFor.get(a) + ga);
        goalsAgainst.put(a, goalsAgainst.get(a) + gb);
        goalsFor.put(b, goalsFor.get(b) + gb);
        goalsAgainst.put(b, goalsAgainst.get(b) + ga);

        if (ga > gb) {
            points.put(a, points.get(a) + 3);
        } else if (gb > ga) {
            points.put(b, points.get(b) + 3);
        } else {
            points.put(a, points.get(a) + 1);
            points.put(b, points.get(b) + 1);
        }
    }

    public List<String> standings() {
        List<String> teams = new ArrayList<>(points.keySet());
        teams.sort((x, y) -> {
            int pCmp = points.get(y).compareTo(points.get(x));
            if (pCmp != 0) return pCmp;
            int gdX = goalsFor.get(x) - goalsAgainst.get(x);
            int gdY = goalsFor.get(y) - goalsAgainst.get(y);
            int gdCmp = Integer.compare(gdY, gdX);
            if (gdCmp != 0) return gdCmp;
            int gfCmp = goalsFor.get(y).compareTo(goalsFor.get(x));
            return gfCmp;
        });

        List<String> out = new ArrayList<>();
        for (String t : teams) {
            int pts = points.get(t);
            int gf = goalsFor.get(t);
            int ga = goalsAgainst.get(t);
            int gd = gf - ga;
            out.add(String.format("%s - Pts: %d, GF: %d, GA: %d, GD: %d", t, pts, gf, ga, gd));
        }
        return out;
    }
}