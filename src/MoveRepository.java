import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

public class MoveRepository {
    private static final Map<String, Move> MOVES;

    static {
        MOVES = Collections.unmodifiableMap(loadMovesFromCSV("src/moves.csv"));
    }

    private static Map<String, Move> loadMovesFromCSV(String filename) {
        Map<String, Move> moves = new HashMap<>();
        try (BufferedReader br = Files.newBufferedReader(Paths.get(filename))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                String name = fields[0];
                Types type = Types.valueOf(fields[1].toUpperCase());
                int baseDamage = fields[2].isEmpty() ? 0 : Integer.parseInt(fields[2]);
                int accuracy = fields[3].isEmpty() ? 0 : Integer.parseInt(fields[3]);
                int baseMaxPP = fields[4].isEmpty() ? 1: Integer.parseInt(fields[4]);
                MoveCategory category = MoveCategory.valueOf(fields[5].toUpperCase());
                String[] effects = fields[6].split("; ");
                MoveEffect[] moveEffects;
                if (effects.length > 0 && !Objects.equals(effects[0], "")) {
                    moveEffects = new MoveEffect[effects.length];
                    for (int i = 0; i < effects.length; i++) {
                        String[] effect = effects[i].split(": ");
                        moveEffects[i] = new MoveEffect(Integer.parseInt(effect[1]), MoveEffectList.valueOf(effect[0].toUpperCase()));
                    }
                } else {
                    moveEffects = new MoveEffect[0];
                }
                String description = fields[7];
                int gen = fields[8].isEmpty() ? 1 : Integer.parseInt(fields[8]);
                moves.put(name.trim().toLowerCase(), new Move(name, type, baseDamage, accuracy, baseMaxPP, moveEffects, category, description, gen));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to load moves", e);
        }
        return moves;
    }

    public static Move getMove(String name) {
        return MOVES.get(name.trim().toLowerCase());
    }

    public static Collection<Move> getAllMoves() {
        return MOVES.values();
    }
}
