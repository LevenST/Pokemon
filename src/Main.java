import java.util.Arrays;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        // Demonstrate MoveRepository
        System.out.println("===== MOVES =====");
        Collection<Move> moves = MoveRepository.getAllMoves();
        for (Move move : moves) {
            System.out.println(move);
        }
        System.out.println("\nSpecific Move: " + MoveRepository.getMove("Pound"));

        // Demonstrate PokemonRepository
        System.out.println("\n===== POKEMON =====");
        Collection<PokemonSpecies> pokemonSpecies = PokemonRepository.getAllPokemon();
        System.out.println("Total Pokemon loaded: " + pokemonSpecies.size());

        // Print a few Pokemon examples
        System.out.println("\nSome Pokemon examples:");
        int count = 0;
        for (PokemonSpecies poke : pokemonSpecies) {
            System.out.println(poke);
            System.out.println("------------------------");
            count++;
            if (count >= 3) break; // Just show 3 for brevity
        }

        // Get a specific Pokemon
        System.out.println("\nSpecific Pokemon: ");
        System.out.println("------------------------");
        System.out.println(PokemonRepository.getPokemon("Bulbasaur"));
        System.out.println("------------------------");
        System.out.println(PokemonRepository.getPokemon("Pikachu"));
        System.out.println("------------------------");
        System.out.println(PokemonRepository.getPokemon("Alolan Raichu"));
        System.out.println("------------------------");
        System.out.println(PokemonRepository.getPokemon("Mega Charizard X"));
        System.out.println("------------------------");

        Pokemon bulbasaur = new Pokemon(PokemonRepository.getPokemon("Bulbasaur"));
        Pokemon alolanRaichu = new Pokemon(PokemonRepository.getPokemon("Alolan Raichu"));

        System.out.println("Moveset test: Bulbasaur:");
        System.out.println("Moves at level 1:");
        System.out.println(Arrays.toString(bulbasaur.getMovesForCurrentLevel()));
        bulbasaur.level = 31;
        System.out.println("Moves at level 31:");
        System.out.println(Arrays.toString(bulbasaur.getMovesForCurrentLevel()));

        System.out.println("Moveset test: Alolan Raichu:");
        System.out.println("Moves at level 1:");
        System.out.println(Arrays.toString(alolanRaichu.getMovesForCurrentLevel()));
        bulbasaur.level = 31;
        System.out.println("Moves at level 31:");
        System.out.println(Arrays.toString(alolanRaichu.getMovesForCurrentLevel()));

        // Test Pokemon moveset functionality
        System.out.println("\n===== POKEMON MOVESET TEST =====");

        System.out.println("Bulbasaur Level 1 Moves:");
        if (bulbasaur.getMoves().length == 0) {
            System.out.println("No moves available");
        } else {
            for (MovesetMove move : bulbasaur.getMoves()) {
                System.out.println(" - " + move);
            }
        }

        // Test with a higher level
        Pokemon charizard = new Pokemon(PokemonRepository.getPokemon("Charizard"), 50);
        System.out.println("\nCharizard Level 50 Moves:");
        if (charizard.getMoves().length == 0) {
            System.out.println("No moves available");
        } else {
            for (MovesetMove move : charizard.getMoves()) {
                System.out.println(" - " + move);
            }
        }

        // Test level up scenario
        System.out.println("\nBulbasaur leveling up from 1 to 15:");
        bulbasaur.level = 15;
        bulbasaur.updateMovesForNewLevel();
        System.out.println("Bulbasaur Level 15 Moves:");
        if (bulbasaur.getMoves().length == 0) {
            System.out.println("No moves available");
        } else {
            for (MovesetMove move : bulbasaur.getMoves()) {
                System.out.println(" - " + move);
            }
        }

        // Test with a Pokemon that might not have moves in the repository
        Pokemon missingno = new Pokemon(new PokemonSpecies());
        System.out.println("\nMissingno Moves:");
        if (missingno.getMoves().length == 0) {
            System.out.println("No moves available");
        } else {
            for (MovesetMove move : missingno.getMoves()) {
                System.out.println(" - " + move);
            }
        }

        // New section: Test Experience Curve Calculations
        System.out.println("\n===== EXPERIENCE CURVE TESTS =====");

        // Test with Bulbasaur (assumes MEDIUM_SLOW from repository data)
        Pokemon bulbasaur2 = new Pokemon(PokemonRepository.getPokemon("Bulbasaur"));
        System.out.println("Bulbasaur (Curve: " + bulbasaur2.expCurve + "):");
        System.out.println("  Exp at level 1: " + bulbasaur2.getExpForLevel(1));  // Expected: 0 or small value
        System.out.println("  Exp at level 2: " + bulbasaur2.getExpForLevel(2));
        System.out.println("  Exp at level 3: " + bulbasaur2.getExpForLevel(3));
        System.out.println("  Exp at level 50: " + bulbasaur2.getExpForLevel(50));
        System.out.println("  Exp at level 100: " + bulbasaur2.getExpForLevel(100));
        System.out.println("  Level for 0 exp: " + bulbasaur2.getLevelForExp(0));  // Expected: 1
        System.out.println("  Level for 1,000,000 exp: " + bulbasaur2.getLevelForExp(1000000));

        // Test with a Pokemon set to different curves
        PokemonSpecies fastSpecies = PokemonRepository.getPokemon("Pikachu");  // Base for testing
        fastSpecies.expCurve = ExpCurve.FAST;  // Override for test
        Pokemon fastPokemon = new Pokemon(fastSpecies);
        System.out.println("\nTest Pokemon (Curve: FAST):");
        System.out.println("  Exp at level 1: " + fastPokemon.getExpForLevel(1));
        System.out.println("  Exp at level 50: " + fastPokemon.getExpForLevel(50));
        System.out.println("  Exp at level 100: " + fastPokemon.getExpForLevel(100));  // Expected: 800,000
        System.out.println("  Level for 800,000 exp: " + fastPokemon.getLevelForExp(800000));

        PokemonSpecies erraticSpecies = new PokemonSpecies(fastSpecies);
        erraticSpecies.expCurve = ExpCurve.ERRATIC;
        Pokemon erraticPokemon = new Pokemon(erraticSpecies);
        System.out.println("\nTest Pokemon (Curve: ERRATIC):");
        System.out.println("  Exp at level 1: " + erraticPokemon.getExpForLevel(1));
        System.out.println("  Exp at level 50: " + erraticPokemon.getExpForLevel(50));
        System.out.println("  Exp at level 68: " + erraticPokemon.getExpForLevel(68));
        System.out.println("  Exp at level 98: " + erraticPokemon.getExpForLevel(98));
        System.out.println("  Level for 600,000 exp: " + erraticPokemon.getLevelForExp(600000));

        PokemonSpecies fluctuatingSpecies = new PokemonSpecies(fastSpecies);
        fluctuatingSpecies.expCurve = ExpCurve.FLUCTUATING;
        Pokemon fluctuatingPokemon = new Pokemon(fluctuatingSpecies);
        System.out.println("\nTest Pokemon (Curve: FLUCTUATING):");
        System.out.println("  Exp at level 1: " + fluctuatingPokemon.getExpForLevel(1));
        System.out.println("  Exp at level 15: " + fluctuatingPokemon.getExpForLevel(15));
        System.out.println("  Exp at level 36: " + fluctuatingPokemon.getExpForLevel(36));
        System.out.println("  Exp at level 100: " + fluctuatingPokemon.getExpForLevel(100));
        System.out.println("  Level for 1,640,000 exp: " + fluctuatingPokemon.getLevelForExp(1640000));

        Pokemon butterfree = new Pokemon(PokemonRepository.getPokemon("Butterfree"));
        System.out.println("\nTest Pokemon (Curve: MEDIUM_FAST):");
        System.out.println("  Exp at level 1: " + butterfree.getExpForLevel(1));
        System.out.println("  Exp at level 50: " + butterfree.getExpForLevel(50));
        System.out.println("  Exp at level 100: " + butterfree.getExpForLevel(100));  // Expected: 1,000,000
        System.out.println("  Level for 1,000,000 exp: " + butterfree.getLevelForExp(1000000));

        PokemonSpecies slowSpecies = new PokemonSpecies(fastSpecies);
        slowSpecies.expCurve = ExpCurve.SLOW;
        Pokemon slowPokemon = new Pokemon(slowSpecies);
        System.out.println("\nTest Pokemon (Curve: SLOW):");
        System.out.println("  Exp at level 1: " + slowPokemon.getExpForLevel(1));
        System.out.println("  Exp at level 50: " + slowPokemon.getExpForLevel(50));
        System.out.println("  Exp at level 100: " + slowPokemon.getExpForLevel(100));  // Expected: 1,250,000
        System.out.println("  Level for 1,250,000 exp: " + slowPokemon.getLevelForExp(1250000));

        // Edge cases
        System.out.println("\nEdge Cases (using Bulbasaur):");
        System.out.println("  Exp at invalid level 0: " + bulbasaur2.getExpForLevel(0));  // Expected: 0
        System.out.println("  Exp at level 101 (clamped): " + bulbasaur2.getExpForLevel(101));  // Expected: same as 100
        System.out.println("  Level for very high exp (2,000,000): " + bulbasaur2.getLevelForExp(2000000));  // Expected: 100
        System.out.println("  Level for invalid exp (-1): " + bulbasaur2.getLevelForExp(-1));  // Expected: 1
        System.out.println("  No expCurve (Missingno): " + missingno.getLevelForExp(444444)); // Expected: 1


        // Test gaining experience
        System.out.println("\nGaining Experience Test:");
        System.out.println("Bulbasaur before: Level " + bulbasaur2.level + ", Exp: " + bulbasaur2.experience);
        System.out.println("Stats: " + bulbasaur2.currentStats);
        boolean leveledUp = bulbasaur2.gainExperience(10000);
        System.out.println("Bulbasaur gained 10,000 exp");
        System.out.println("Bulbasaur after: Level " + bulbasaur2.level + ", Exp: " + bulbasaur2.experience);
        System.out.println("Stats: " + bulbasaur2.currentStats);
        System.out.println("Leveled up: " + leveledUp);

        // Test level up with move updates
        Pokemon pikachu = new Pokemon(PokemonRepository.getPokemon("Pikachu"), 1);
        System.out.println("\nLevel Up with Move Updates Test:");
        System.out.println("Pikachu before: Level " + pikachu.level + ", Exp: " + pikachu.experience);
        System.out.println("Moves before:");
        for (MovesetMove move : pikachu.getMoves()) {
            System.out.println(" - " + move);
        }

        // Give enough exp to level up significantly
        leveledUp = pikachu.gainExperience(50000);
        System.out.println("\nPikachu gained 50,000 exp");
        System.out.println("Pikachu after: Level " + pikachu.level + ", Exp: " + pikachu.experience);
        System.out.println("Leveled up: " + leveledUp);
        System.out.println("Moves after:");
        for (MovesetMove move : pikachu.getMoves()) {
            System.out.println(" - " + move);
        }

        // Add this at the end of the main method
        System.out.println("\n===== NATURE STAT CALCULATION TESTS =====");

        // Create a Pokemon with neutral nature (HARDY)
        Pokemon neutralPokemon = new Pokemon(PokemonRepository.getPokemon("Charizard"), 50);
        neutralPokemon.nature = Nature.HARDY;
        neutralPokemon.ivs = new Stats(31, 31, 31, 31, 31, 31); // Max IVs
        neutralPokemon.evs = new Stats(0, 0, 0, 0, 0, 0);       // No EVs
        neutralPokemon.calculateStats();

        System.out.println("Charizard Level 50 with HARDY nature (neutral):");
        System.out.println("Base Stats: " + neutralPokemon.baseStats);
        System.out.println("Calculated Stats: " + neutralPokemon.currentStats);

        // Create a Pokemon with ADAMANT nature (+Atk, -SpA)
        Pokemon adamantPokemon = new Pokemon(PokemonRepository.getPokemon("Charizard"), 50);
        adamantPokemon.nature = Nature.ADAMANT;
        adamantPokemon.ivs = new Stats(31, 31, 31, 31, 31, 31); // Max IVs
        adamantPokemon.evs = new Stats(0, 0, 0, 0, 0, 0);       // No EVs
        adamantPokemon.calculateStats();

        System.out.println("\nCharizard Level 50 with ADAMANT nature (+Atk, -SpA):");
        System.out.println("Base Stats: " + adamantPokemon.baseStats);
        System.out.println("Calculated Stats: " + adamantPokemon.currentStats);
        System.out.println("Attack comparison: Neutral=" + neutralPokemon.currentStats.attack +
                ", Adamant=" + adamantPokemon.currentStats.attack);
        System.out.println("Special Attack comparison: Neutral=" + neutralPokemon.currentStats.specialAttack +
                ", Adamant=" + adamantPokemon.currentStats.specialAttack);

        // Create a Pokemon with MODEST nature (+SpA, -Atk)
        Pokemon modestPokemon = new Pokemon(PokemonRepository.getPokemon("Charizard"), 50);
        modestPokemon.nature = Nature.MODEST;
        modestPokemon.ivs = new Stats(31, 31, 31, 31, 31, 31); // Max IVs
        modestPokemon.evs = new Stats(0, 0, 0, 0, 0, 0);       // No EVs
        modestPokemon.calculateStats();

        System.out.println("\nCharizard Level 50 with MODEST nature (+SpA, -Atk):");
        System.out.println("Base Stats: " + modestPokemon.baseStats);
        System.out.println("Calculated Stats: " + modestPokemon.currentStats);
        System.out.println("Attack comparison: Neutral=" + neutralPokemon.currentStats.attack +
                ", Modest=" + modestPokemon.currentStats.attack);
        System.out.println("Special Attack comparison: Neutral=" + neutralPokemon.currentStats.specialAttack +
                ", Modest=" + modestPokemon.currentStats.specialAttack);

        // Test with EVs
        Pokemon evPokemon = new Pokemon(PokemonRepository.getPokemon("Charizard"), 50);
        evPokemon.nature = Nature.JOLLY;
        evPokemon.ivs = new Stats(31, 31, 31, 31, 31, 31);       // Max IVs
        evPokemon.evs = new Stats(0, 252, 0, 0, 4, 252);         // Competitive EVs
        evPokemon.calculateStats();

        System.out.println("\nCharizard Level 50 with JOLLY nature (+Spd, -SpA) and EVs (252 Atk, 4 SpD, 252 Spd):");
        System.out.println("Base Stats: " + evPokemon.baseStats);
        System.out.println("Calculated Stats: " + evPokemon.currentStats);
        System.out.println("Speed comparison: Neutral=" + neutralPokemon.currentStats.speed +
                ", Jolly with EVs=" + evPokemon.currentStats.speed);

        // Test with IVs
        Pokemon ivPokemon = new Pokemon(PokemonRepository.getPokemon("Charizard"), 50);
        ivPokemon.nature = Nature.QUIRKY;
        ivPokemon.ivs = new Stats(0, 31, 13, 4, 19, 27);
        ivPokemon.calculateStats();

        System.out.println("\nCharizard Level 50 with QUIRKY nature (neutral) and IVs (0 HP, 31 Atk, 13 Def, 4 SpA, 19 SpD, 27 Spd):");
        System.out.println("Base Stats: " + ivPokemon.baseStats);
        System.out.println("Calculated Stats: " + ivPokemon.currentStats);

        //Shedinja with Any Nature, Level 1, Default IVs/EVs
        // Expected: HP=1 (always, unaffected by nature), other stats calculated normally
        PokemonSpecies SHEDINJA = new PokemonSpecies("Shedinja", null, Types.BUG, Types.GHOST, 292, 292, 15,
                new Stats(1, 90, 45, 30, 30, 40), 45,
                -1, ExpCurve.ERRATIC, Abilities.WONDER_GUARD, null, null, EggGroup.MINERAL, null, 70, false, new LearnsetMove[0],
                new String[0], new Evolution[0], "", 3, 1200, 80);
        Pokemon shedinja = new Pokemon(SHEDINJA, 1);
        shedinja.nature = Nature.JOLLY;
        shedinja.calculateStats();
        System.out.println("\nShedinja (Level 1, Jolly Nature):");
        System.out.println("Base Stats: " + shedinja.baseStats);
        System.out.println("Calculated Stats: " + shedinja.currentStats);

        // ===== POKEMON EGG TEST / DEMO =====
        System.out.println("\n===== POKEMON EGG DEMO =====");
        
        // Test 1: Create egg using constructor with mother and father
        System.out.println("\n----- Test 1: Constructor with mother and father -----");
        Pokemon mother = new Pokemon(PokemonRepository.getPokemon("Bulbasaur"));
        Pokemon father = new Pokemon(PokemonRepository.getPokemon("Bulbasaur"));
        
        System.out.println("Mother: " + mother.name + " (Gender: " + mother.gender + ", Ability: " + mother.ability + ")");
        System.out.println("Father: " + father.name + " (Gender: " + father.gender + ", Ability: " + father.ability + ")");

        // Use a copy of a real species, but override eggCycles so we can demonstrate all message ranges
        PokemonSpecies eggSpecies = new PokemonSpecies(PokemonRepository.getPokemon("Bulbasaur"));
        eggSpecies.eggCycles = 100;

        PokemonEgg egg = new PokemonEgg(eggSpecies, mother, father);
        System.out.println("\nNew egg created:");
        System.out.println(egg);

        // Test 2: Test hatch status messages at different cycle counts
        System.out.println("\n----- Test 2: Hatch status messages -----");
        
        egg.currentCycles = 0;   // remaining 100 (41+)
        System.out.println("\nCurrent cycles: " + egg.currentCycles + " / " + egg.eggCycles);
        System.out.println("Remaining cycles: " + (egg.eggCycles - egg.currentCycles));
        System.out.println("Status: " + egg.getHatchStatusText());
        System.out.println("Should hatch? " + egg.shouldHatch());

        egg.currentCycles = 60;  // remaining 40 (11-40)
        System.out.println("\nCurrent cycles: " + egg.currentCycles + " / " + egg.eggCycles);
        System.out.println("Remaining cycles: " + (egg.eggCycles - egg.currentCycles));
        System.out.println("Status: " + egg.getHatchStatusText());
        System.out.println("Should hatch? " + egg.shouldHatch());

        egg.currentCycles = 90;  // remaining 10 (6-10)
        System.out.println("\nCurrent cycles: " + egg.currentCycles + " / " + egg.eggCycles);
        System.out.println("Remaining cycles: " + (egg.eggCycles - egg.currentCycles));
        System.out.println("Status: " + egg.getHatchStatusText());
        System.out.println("Should hatch? " + egg.shouldHatch());

        egg.currentCycles = 95;  // remaining 5 (<=5)
        System.out.println("\nCurrent cycles: " + egg.currentCycles + " / " + egg.eggCycles);
        System.out.println("Remaining cycles: " + (egg.eggCycles - egg.currentCycles));
        System.out.println("Status: " + egg.getHatchStatusText());
        System.out.println("Should hatch? " + egg.shouldHatch());

        egg.currentCycles = 100; // should hatch
        System.out.println("\nCurrent cycles: " + egg.currentCycles + " / " + egg.eggCycles);
        System.out.println("Remaining cycles: " + (egg.eggCycles - egg.currentCycles));
        System.out.println("Status: " + egg.getHatchStatusText());
        System.out.println("Should hatch? " + egg.shouldHatch());

        // Test 3: Create egg using full constructor
        System.out.println("\n----- Test 3: Constructor with all parameters -----");
        PokemonSpecies pikachuSpecies = PokemonRepository.getPokemon("Pikachu");
        Stats customIVs = new Stats(31, 31, 31, 31, 31, 31); // Perfect IVs
        PokemonEgg customEgg = new PokemonEgg(
            pikachuSpecies,
            Gender.FEMALE,
            Abilities.STATIC,
            Nature.JOLLY,
            true, // shiny
            customIVs,
            new MovesetMove[0],
            "Master Ball",
            mother,
            father,
            5, // currentCycles
            "normal"
        );
        
        System.out.println("\nCustom egg created with specific parameters:");
        System.out.println(customEgg);
        System.out.println("\nStatus: " + customEgg.getHatchStatusText());
        System.out.println("Should hatch? " + customEgg.shouldHatch());

        // Test 4: Simulate egg hatching progression
        System.out.println("\n----- Test 4: Egg hatching progression -----");
        PokemonSpecies charmanderSpecies = PokemonRepository.getPokemon("Charmander");
        Pokemon charMother = new Pokemon(charmanderSpecies);
        Pokemon charFather = new Pokemon(charmanderSpecies);
        PokemonEgg progressEgg = new PokemonEgg(charmanderSpecies, charMother, charFather);
        
        System.out.println("New Charmander egg created!");
        System.out.println("Egg cycles needed: " + progressEgg.eggCycles);
        
        // Simulate walking with the egg
        int[] checkpoints = {0, (int)(progressEgg.eggCycles * 0.25), (int)(progressEgg.eggCycles * 0.5), 
                            (int)(progressEgg.eggCycles * 0.75), progressEgg.eggCycles - 3, progressEgg.eggCycles};
        
        for (int checkpoint : checkpoints) {
            progressEgg.currentCycles = checkpoint;
            System.out.println("\nAfter " + checkpoint + " cycles:");
            System.out.println("  " + progressEgg.getHatchStatusText());
            if (progressEgg.shouldHatch()) {
                System.out.println("  *** The egg hatches into " + progressEgg.name + "! ***");
                System.out.println("  Gender: " + progressEgg.gender);
                System.out.println("  Nature: " + progressEgg.nature);
                System.out.println("  Ability: " + progressEgg.ability);
                System.out.println("  Shiny: " + progressEgg.isShiny);
            }
        }

    }
}