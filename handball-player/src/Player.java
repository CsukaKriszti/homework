public class Player {
    private int id;
    private String name;
    private String position;
    private int goals;
    private boolean injured;
    private int matches;

    public Player(int id, String name, String position, int goals, boolean injured, int matches) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.goals = goals;
        this.injured = injured;
        this.matches = matches;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public int getGoals() {
        return goals;
    }

    public boolean isInjured() {
        return injured;
    }

    public int getMatches() {
        return matches;
    }

    @Override
    public String toString() {
        return String.format(
                "Player: id='%d', name='%s', position='%s', goals='%d', injured='%b', matches='%d'",
                id, name, position, goals, injured, matches
        );
    }
}
