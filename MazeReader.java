package ademHocaProject;
import java.io.*;
import java.util.*;

public class MazeReader {

    public static int[][] readMaze(String filePath) {
        List<int[]> mazeList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                int[] row;
                if (line.contains(" ")) {
                    String[] parts = line.split("\\s+");
                    row = new int[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        row[i] = Integer.parseInt(parts[i]);
                    }
                } else {
                    row = new int[line.length()];
                    for (int i = 0; i < line.length(); i++) {
                        row[i] = Character.getNumericValue(line.charAt(i));
                    }
                }
                mazeList.add(row);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new int[0][0];
        }

        int[][] maze = new int[mazeList.size()][];
        for (int i = 0; i < mazeList.size(); i++) {
            maze[i] = mazeList.get(i);
        }
        return maze;
    }
}
