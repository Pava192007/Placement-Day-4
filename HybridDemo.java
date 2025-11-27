interface TournamentRules {
    void groundRule();
}

class Team {
    String teamName;

    Team(String name) {
        this.teamName = name;
    }

    void showTeam() {
        System.out.println("Team Name: " + teamName);
    }
}

class CricketTeam extends Team implements TournamentRules {
    int players;

    CricketTeam(String name, int players) {
        super(name);
        this.players = players;
    }

    public void groundRule() {
        System.out.println("Cricket Rule: 11 players, 50 overs.");
    }

    void showCricket() {
        showTeam();
        System.out.println("Players: " + players);
        groundRule();
    }
}

class FootballTeam extends Team implements TournamentRules {
    int players;

    FootballTeam(String name, int players) {
        super(name);
        this.players = players;
    }

    public void groundRule() {
        System.out.println("Football Rule: 11 players, 90 minutes match.");
    }

    void showFootball() {
        showTeam();
        System.out.println("Players: " + players);
        groundRule();
    }
}

public class HybridDemo {
    public static void main(String[] args) {
        CricketTeam c = new CricketTeam("India", 11);
        c.showCricket();

        System.out.println();

        FootballTeam f = new FootballTeam("FC Barcelona", 11);
        f.showFootball();
    }
}
