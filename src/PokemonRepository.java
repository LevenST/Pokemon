import java.io.*;
import java.nio.file.*;
import java.util.*;

public class PokemonRepository {
    private static final Map<String, PokemonSpecies> POKEMON;

    static {
        POKEMON = Collections.unmodifiableMap(loadPokemonFromCSV("src/pokemonlist.csv"));
    }

    private static Map<String, PokemonSpecies> loadPokemonFromCSV(String filename) {
        Map<String, PokemonSpecies> pokemonMap = new HashMap<>();
        try (BufferedReader br = Files.newBufferedReader(Paths.get(filename))) {
            String line = br.readLine();
            if (line == null) return pokemonMap;

            boolean isHeader = false;
            String[] firstFields = line.split(",");

            try {
                // Try parsing dexNumber and idNumber (fields 4 and 5)
                Integer.parseInt(firstFields[4]);
                Integer.parseInt(firstFields[5]);
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                isHeader = true;
            }

            if (!isHeader) {
                processLine(firstFields, pokemonMap);
            }

            // Process the rest of the file
            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",");
                processLine(fields, pokemonMap);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to load pokemon", e);
        }
        return pokemonMap;
    }

    private static void processLine(String[] fields, Map<String, PokemonSpecies> pokemonMap) {
        String name = fields[0];
        String form = fields[1].isEmpty() ? null : fields[1];
        Types type1 = parseEnum(Types.class, fields[2]);
        Types type2 = fields[3].isEmpty() ? null : parseEnum(Types.class, fields[3]);
        int dexNumber = Integer.parseInt(fields[4]);
        int idNumber = Integer.parseInt(fields[5]);
        int hatchSteps = fields[6].isEmpty() ? 0 : Integer.parseInt(fields[6]);

        int hp = Integer.parseInt(fields[7]);
        int attack = Integer.parseInt(fields[8]);
        int defense = Integer.parseInt(fields[9]);
        int specialAttack = Integer.parseInt(fields[10]);
        int specialDefense = Integer.parseInt(fields[11]);
        int speed = Integer.parseInt(fields[12]);
        Stats baseStats = new Stats(hp, attack, defense, specialAttack, specialDefense, speed);

        Abilities ability1 = parseEnum(Abilities.class, fields[13]);
        Abilities ability2 = fields[14].isEmpty() ? null : parseEnum(Abilities.class, fields[14]);
        Abilities ability3 = fields[15].isEmpty() ? null : parseEnum(Abilities.class, fields[15]);

        int catchRate = fields[16].isEmpty() ? 0 : Integer.parseInt(fields[16]);
        int genderRate = fields[17].isEmpty() ? 0 : (int)Double.parseDouble(fields[17]);
        ExpCurve expCurve = parseEnum(ExpCurve.class, fields[18]);
        int baseHappiness = fields[19].isEmpty() ? 0 : Integer.parseInt(fields[19]);

        EggGroup eggGroup1 = parseEnum(EggGroup.class, fields[20]);
        EggGroup eggGroup2 = fields.length < 22 || fields[21].isEmpty() ? null : parseEnum(EggGroup.class, fields[21]);

        // Parse isLegendary (field 22)
        boolean isLegendary = fields.length > 22 && "TRUE".equalsIgnoreCase(fields[22].trim());

        // Parse learnset (field 23)
        LearnsetMove[] learnSet = parseLearnset(fields.length > 23 ? fields[23] : "");

        // Parse TM compatibility (field 24)
        String[] TM_compatibility = parseTMCompatibility(fields.length > 24 ? fields[24] : "");

        // Parse evolutions (field 25)
        Evolution[] evolutions = parseEvolutions(fields.length > 25 ? fields[25] : "");

        // Parse dex entry (field 26)
        String dexEntry = fields.length > 26 && !fields[26].isEmpty() ? fields[26] : "";

        // Parse generation (field 27)
        int generation = fields.length > 27 && !fields[27].isEmpty() ? Integer.parseInt(fields[27]) : 0;

        // Parse weight (field 28)
        int weight = fields.length > 28 && !fields[28].isEmpty() ? Integer.parseInt(fields[28]) : 0;

        // Parse generation (field 29)
        int height = fields.length > 29 && !fields[29].isEmpty() ? Integer.parseInt(fields[29]) : 0;


        PokemonSpecies pokemonSpecies = new PokemonSpecies(
                name, form, type1, type2, dexNumber, idNumber, hatchSteps,
                baseStats, catchRate, genderRate, expCurve,
                ability1, ability2, ability3, eggGroup1, eggGroup2, baseHappiness, isLegendary, learnSet, TM_compatibility,
                evolutions, dexEntry, generation, weight, height
        );

        String key = form == null || form.isEmpty() ? name : form.contains(name) ? form : name + form;
        pokemonMap.put(key.trim().toLowerCase(), pokemonSpecies);
    }

    private static LearnsetMove[] parseLearnset(String learnsetStr) {
        if (learnsetStr == null || learnsetStr.isEmpty()) {
            return new LearnsetMove[0];
        }

        String[] moveEntries = learnsetStr.split(";");
        List<LearnsetMove> learnsetMoves = new ArrayList<>();

        for (String entry : moveEntries) {
            entry = entry.trim();
            if (entry.isEmpty()) continue;

            String[] parts = entry.split(":");
            if (parts.length < 2) continue;

            String moveName = parts[0].trim();
            try {
                int level = Integer.parseInt(parts[1].trim());
                boolean evoMove = parts.length > 2 && "TRUE".equalsIgnoreCase(parts[2].trim());
                learnsetMoves.add(new LearnsetMove(moveName, level, evoMove));
            } catch (NumberFormatException e) {
                System.err.println("Warning: Invalid level format for move: " + entry);
            }
        }

        return learnsetMoves.toArray(new LearnsetMove[0]);
    }

    private static String[] parseTMCompatibility(String tmStr) {
        if (tmStr == null || tmStr.isEmpty()) {
            return new String[0];
        }

        String[] tms = tmStr.split(";");
        for (int i = 0; i < tms.length; i++) {
            tms[i] = tms[i].trim();
        }

        return tms;
    }

    private static Evolution[] parseEvolutions(String evolutionsStr) {
        if (evolutionsStr == null || evolutionsStr.isEmpty()) {
            return new Evolution[0];
        }

        String[] evolutionEntries = evolutionsStr.split("/");
        List<Evolution> evolutions = new ArrayList<>();

        for (String entry : evolutionEntries) {
            entry = entry.trim();
            if (entry.isEmpty()) continue;

            String[] conditionAndTarget = entry.split(":");
            if (conditionAndTarget.length < 2) continue;

            String targetPokemon = conditionAndTarget[conditionAndTarget.length - 1].trim();

            // Parse evolution methods and parameters
            String[] methodsAndParams = entry.substring(0, entry.lastIndexOf(":")).split("&");
            List<EvolutionMethod> methods = new ArrayList<>();
            List<Object> params = new ArrayList<>();

            for (String methodAndParam : methodsAndParams) {
                String[] parts = methodAndParam.split(":");
                if (parts.length < 2) continue;

                String methodStr = parts[0].trim();
                String paramStr = parts[1].trim();

                try {
                    EvolutionMethod method = parseEnum(EvolutionMethod.class, methodStr);
                    if (method == null) continue;

                    // Try to parse parameter as integer first
                    Object param;
                    try {
                        param = Integer.parseInt(paramStr);
                    } catch (NumberFormatException e) {
                        // If not an integer, use as string
                        param = paramStr;
                    }

                    methods.add(method);
                    params.add(param);
                } catch (Exception e) {
                    System.err.println("Warning: Invalid evolution method or parameter: " + methodAndParam);
                }
            }

            if (!methods.isEmpty() && methods.size() == params.size()) {
                EvolutionMethod[] methodsArray = methods.toArray(new EvolutionMethod[0]);
                ArrayList<Object> paramsList = new ArrayList<>(params);
                evolutions.add(new Evolution(methodsArray, paramsList, targetPokemon));
            }
        }

        return evolutions.toArray(new Evolution[0]);
    }

    private static <T extends Enum<T>> T parseEnum(Class<T> enumClass, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        // Convert spaces and hyphens to underscores and make uppercase
        String formattedValue = value.replace(' ', '_').replace('-', '_').toUpperCase();
        try {
            return Enum.valueOf(enumClass, formattedValue);
        } catch (IllegalArgumentException e) {
            System.err.println("Warning: Could not parse enum value: " + value + " for " + enumClass.getSimpleName());
            return null;
        }
    }

    public static PokemonSpecies getPokemon(String name) {
        return POKEMON.get(name.trim().toLowerCase());
    }

    public static Collection<PokemonSpecies> getAllPokemon() {
        return POKEMON.values();
    }
}