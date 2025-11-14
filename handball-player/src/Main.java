import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TxtFileReader reader = new TxtFileReader();
        Task task = new Task();
        List<Player> players = reader.readTxt("C:\\A&K\\kezisek.txt");
        //a
        for (Player player : players) {
            System.out.println(player);
        }
        //b
        System.out.println();
        System.out.println(task.getTotalGoalsByPlaymakers(players));
        //c
        System.out.println();
        System.out.println(task.countHealthyGoalkeepers(players));
        //d
        System.out.println();
        task.getTopScorer(players);
        System.out.println();
        task.getTopScorer2(players);
        //e
        System.out.println();
        System.out.println(task.countPlayersWithAtLeast13Matches(players));
    }
}