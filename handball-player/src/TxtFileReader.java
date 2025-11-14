import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TxtFileReader {
    public List<Player> readTxt(String filePath) {
        List<Player> players = new ArrayList<>();
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            for (int i = 1; i < lines.size(); i++) {
                String line = lines.get(i);
                String[] splitLine = line.split("\t");
                if (splitLine.length != 6) {
                    System.err.println("Invalid input" + Arrays.toString(splitLine));
                } else {
                    players.add(new Player(
                            Integer.parseInt(splitLine[0]),
                            splitLine[1],
                            splitLine[2],
                            Integer.parseInt(splitLine[3]),
                            splitLine[4].equals("1"),
                            Integer.parseInt(splitLine[5])
                    ));
                }
            }
        } catch (IOException e) {
            System.err.println("File not found");
            throw new RuntimeException(e);
        }
        return players;
    }
}
