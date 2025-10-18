package csv;

import entities.Team;
import exceptions.PersistenceException;

import java.util.List;

public interface Persistence {
    void saveTeams(List<Team> teams) throws PersistenceException;
    List<Team> loadTeams() throws PersistenceException;
}