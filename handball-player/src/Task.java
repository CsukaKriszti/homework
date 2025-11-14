import java.util.List;

public class Task {
    int getTotalGoalsByPlaymakers(List<Player> players) {
        int counter = 0;
        for (Player player : players) {
            if (player.getPosition().equalsIgnoreCase("irányító")) {
                counter += player.getGoals();
            }
        }
        return counter;
    }

    int countHealthyGoalkeepers(List<Player> players) {
        int counter = 0;
        for (Player player : players) {
            if (player.getPosition().equalsIgnoreCase("kapus") && !player.isInjured()) {
                counter++;
            }
        }
        return counter;
    }
    void getTopScorer(List<Player> players){
        int max = 0;
        for (Player player : players){
            if (player.getGoals() > max) {
                max = player.getGoals();
            }
        }
        for (Player player : players){
            if (max == player.getGoals()){
                System.out.println(player.getId()+ " " + player.getName()+ " " + player.getPosition() + " " + player.getGoals());
            }
        }
    }
    // jobb megolodás
    void getTopScorer2(List<Player> players){
        Player topPlayer = players.get(0);
        for (Player player : players){
            if (player.getGoals() > topPlayer.getGoals()){
                topPlayer = player;
            }
        }
        System.out.println(topPlayer.getId()+ " " + topPlayer.getName()+ " " + topPlayer.getPosition() + " " + topPlayer.getGoals());
    }
    int countPlayersWithAtLeast13Matches(List<Player> players){
        int count = 0;
        for (Player player : players){
            if (player.getMatches() >= 13){
                count++;
            }
        }
        return count;
    }

}
