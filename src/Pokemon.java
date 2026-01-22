import java.util.ArrayList;
import java.util.List;

public class Pokemon extends PokemonSpecies {
    int level;
    long experience;
    int hp;
    Stats currentStats;
    Gender gender;
    Status status;
    Items heldItem;
    Abilities ability;
    Nature nature;
    boolean isShiny;
    Stats ivs;
    Stats evs;
    boolean hasPokerus;
    boolean hadPokerus;
    int happiness;
    MovesetMove[] moves;
    String ball;
    String nickname;

    public Pokemon(String name, String form, Types type1, Types type2, int dexNumber, int idNumber, int hatchSteps,
                   Stats baseStats, int catchRate, int genderRate, ExpCurve expCurve,
                   Abilities ability1, Abilities ability2, Abilities ability3, EggGroup eggGroup1, EggGroup eggGroup2, int baseHappiness,
                   boolean isLegendary, LearnsetMove[] learnSet, String[] TM_compatibility, Evolution[] evolutions, String dexEntry,
                   int generation, int weight, int height) {
        super(name, form, type1, type2, dexNumber, idNumber, hatchSteps, baseStats, catchRate, genderRate, expCurve,
                ability1, ability2, ability3, eggGroup1, eggGroup2, baseHappiness, isLegendary, learnSet,
                TM_compatibility, evolutions, dexEntry, generation, weight, height);
        init();
    }

    public Pokemon(String name, String form, Types type1, Types type2, int dexNumber, int idNumber, int hatchSteps,
                   Stats baseStats, int catchRate, int genderRate, ExpCurve expCurve,
                   Abilities ability1, Abilities ability2, Abilities ability3, EggGroup eggGroup1, EggGroup eggGroup2,
                   int baseHappiness, boolean isLegendary, LearnsetMove[] learnSet, String[] TM_compatibility, Evolution[] evolutions,
                   String dexEntry, int generation, int weight, int height,
                   int level, int experience, Stats currentStats, Gender gender, Status status, Items heldItem, Abilities ability, Nature nature,
                   boolean isShiny, Stats ivs, Stats evs, boolean hasPokerus, boolean hadPokerus, int happiness, MovesetMove[] moves,
                   String ball, String nickname) {
        super(name, form, type1, type2, dexNumber, idNumber, hatchSteps, baseStats, catchRate, genderRate, expCurve,
                ability1, ability2, ability3, eggGroup1, eggGroup2, baseHappiness, isLegendary, learnSet,
                TM_compatibility, evolutions, dexEntry, generation, weight, height);
        this.level = level;
        this.experience = experience;
        this.currentStats = currentStats;
        this.gender = gender;
        this.status = status;
        this.heldItem = heldItem;
        this.ability = ability;
        this.nature = nature;
        this.isShiny = isShiny;
        this.ivs = ivs;
        this.evs = evs;
        this.hasPokerus = hasPokerus;
        this.hadPokerus = hadPokerus;
        this.happiness = happiness;
        this.moves = moves;
        this.ball = ball;
        this.nickname = nickname;
    }

    public Pokemon(PokemonSpecies species, int level, int experience, Stats currentStats, Gender gender, Status status, Items heldItem, Abilities ability, Nature nature,
                   boolean isShiny, Stats ivs, Stats evs, boolean hasPokerus, boolean hadPokerus, int happiness, MovesetMove[] moves,
                   String ball, String nickname) {
        super(species);
        this.level = level;
        this.experience = experience;
        this.currentStats = currentStats;
        this.gender = gender;
        this.status = status;
        this.heldItem = heldItem;
        this.ability = ability;
        this.nature = nature;
        this.isShiny = isShiny;
        this.ivs = ivs;
        this.evs = evs;
        this.hasPokerus = hasPokerus;
        this.hadPokerus = hadPokerus;
        this.happiness = happiness;
        this.moves = moves;
        this.ball = ball;
        this.nickname = nickname;
    }

    public Pokemon(PokemonSpecies species) {
        super(species);
        init();
    }

    public Pokemon(PokemonSpecies species, int level) {
        super(species);
        this.level = level;
        init();
    }

    private void init() {
        if (level == 0) level = 1;
        experience = getExpForLevel(level);
        gender = getGender(genderRate);
        ability = ability2 == null ? ability1 : getRandom(0, 1) == 0 ? ability1 : ability2;
        nature = Nature.values()[(getRandom(0, Nature.size))];
        isShiny = getRandom(0, 8191) == 0;
        generateIVs();
        evs = new Stats();
        hasPokerus = getRandom(0, 65535) < 3;
        hadPokerus = false;
        calculateStats();
        if (hp == 0) hp = currentStats.hp;
        initializeMoves();
    }

    private void generateIVs() {
        ivs = new Stats(
                getRandom(0, 31),
                getRandom(0, 31),
                getRandom(0, 31),
                getRandom(0, 31),
                getRandom(0, 31),
                getRandom(0, 31)
        );
    }

    private int getRandom(int min, int max) {
        return (int) (Math.random() * (max - min) + min);
    }

    private Gender getGender(int gRate) {
        if (gRate == -1) return Gender.UNKNOWN;
        if (gRate == 0) return Gender.MALE;
        if (gRate == 1) return Gender.FEMALE;
        return getRandom(0, gRate - 1) == 0 ? Gender.FEMALE : Gender.MALE;
    }

    /**
     * Returns the names of moves this Pokemon should have at its current level
     * based on its learnset.
     * @return Array of move names
     */
    public String[] getMovesForCurrentLevel() {
        if (learnSet == null || learnSet.length == 0) {
            return new String[0];
        }

        List<String> moveNames = new ArrayList<>();

        for (LearnsetMove move : learnSet) {
            // Include moves that are learned at or below the current level
            // or are evolution moves
            if (move.getLevel() <= level || move.isEvoMove()) {
                moveNames.add(move.getMove());
            }
        }

        // Return only the last 4 moves as Pokemon can only learn 4 at once
        if (moveNames.size() > 4) {
            moveNames = moveNames.subList(moveNames.size() - 4, moveNames.size());
        }

        return moveNames.toArray(new String[0]);
    }

    public String toString() {
        return String.format(
                        "Name: %s\nLevel: %d\nExperience: %d\nCurrent Stats: %s\nGender: %s\nStatus: %s\nHeld Item: %s\n" +
                        "Ability: %s\nNature: %s\nShiny: %b\nIVs: %s\nEVs: %s\n" +
                        "Pokerus: %b (Had: %b)\nHappiness: %d\nBall: %s\nNickname: %s",
                name, level, experience, currentStats, gender, status, heldItem,
                ability, nature, isShiny, ivs, evs,
                hasPokerus, hadPokerus, happiness, ball, nickname
        );
    }

    /**
     * Initializes the Pokemon's moveset based on its current level
     * by retrieving move data from MoveRepository.
     */
    private void initializeMoves() {
        String[] moveNames = getMovesForCurrentLevel();
        if (moveNames.length == 0) {
            // No moves available for this Pokemon
            moves = new MovesetMove[0];
            return;
        }

        List<MovesetMove> movesList = new ArrayList<>();

        for (int i = 0; i < moveNames.length; i++) {
            Move moveData = MoveRepository.getMove(moveNames[i]);
            if (moveData != null) {
                movesList.add(new MovesetMove(moveData, i));
            }
        }

        moves = movesList.toArray(new MovesetMove[0]);
    }

    /**
     * Calculate total exp required for a given level using the Pokemon's expCurve
     * @param level The Pokemon's level
     * @return the exp required for the level
     */
    public long getExpForLevel(int level) {
        if (expCurve == null) return ExpCurve.MEDIUM_FAST.calculateExp(level);  // Fallback to most common curve if no curve
        return expCurve.calculateExp(level);
    }

    /**
     * Calculates the level for a given total exp using the Pokemon's expCurve
     * @param exp The Pokemon's exp
     * @return The level that the pokemon should be at
     */
    public int getLevelForExp(long exp) {
        if (expCurve == null) return ExpCurve.MEDIUM_FAST.calculateLevel(exp);  // Fallback to most common curve if no curve
        return expCurve.calculateLevel(exp);
    }

    /**
     * Updates the Pokemon's moveset when its level changes.
     * Should be called whenever the Pokemon levels up.
     */
    public void updateMovesForNewLevel() {
        initializeMoves();
    }

    /**
     * Gets the current moveset of the Pokemon.
     * @return Array of MovesetMove objects representing the Pokemon's current moves
     */
    public MovesetMove[] getMoves() {
        return moves;
    }

    /**
     * Updates the Pokemon's level based on its current experience.
     * Returns true if the Pokemon leveled up.
     *
     * @return true if the Pokemon leveled up, false otherwise
     */
    public boolean updateLevelFromExperience() {
        int newLevel = getLevelForExp(experience);
        boolean leveledUp = newLevel > level;

        if (leveledUp) {
            level = newLevel;
            calculateStats();
            updateMovesForNewLevel();
        }

        return leveledUp;
    }

    /**
     * Adds experience to the Pokemon and updates its level if necessary.
     * Returns true if the Pokemon leveled up.
     *
     * @param expGained The amount of experience to add
     * @return true if the Pokemon leveled up, false otherwise
     */
    public boolean gainExperience(int expGained) {
        experience += expGained;

        // Cap experience at level 100
        long maxExp = getExpForLevel(100);
        if (experience > maxExp) {
            experience = maxExp;
        }

        return updateLevelFromExperience();
    }

    /**
     * Calculates the values of each stat for the Pokemon at its current level
     */
    public void calculateStats() {
        // Initialize currentStats if it's null
        if (currentStats == null) {
            currentStats = new Stats();
        }

        // Calculate HP (not affected by nature)
        if (name.equalsIgnoreCase("shedinja")) {
            currentStats.hp = 1;
        } else {
            currentStats.hp = (int) Math.floor((2 * baseStats.hp + ivs.hp + Math.floor(evs.hp / 4.0)) * level / 100.0) + level + 10;
        }

        // Calculate Attack with nature modifier
        currentStats.attack = (int) Math.floor(
                (Math.floor((2 * baseStats.attack + ivs.attack + Math.floor(evs.attack / 4.0)) * level / 100.0) + 5)
                        * nature.getAttackMod()
        );

        // Calculate Defense with nature modifier
        currentStats.defense = (int) Math.floor(
                (Math.floor((2 * baseStats.defense + ivs.defense + Math.floor(evs.defense / 4.0)) * level / 100.0) + 5)
                        * nature.getDefenseMod()
        );

        // Calculate Special Attack with nature modifier
        currentStats.specialAttack = (int) Math.floor(
                (Math.floor((2 * baseStats.specialAttack + ivs.specialAttack + Math.floor(evs.specialAttack / 4.0)) * level / 100.0) + 5)
                        * nature.getSpecialAttackMod()
        );

        // Calculate Special Defense with nature modifier
        currentStats.specialDefense = (int) Math.floor(
                (Math.floor((2 * baseStats.specialDefense + ivs.specialDefense + Math.floor(evs.specialDefense / 4.0)) * level / 100.0) + 5)
                        * nature.getSpecialDefenseMod()
        );

        // Calculate Speed with nature modifier
        currentStats.speed = (int) Math.floor(
                (Math.floor((2 * baseStats.speed + ivs.speed + Math.floor(evs.speed / 4.0)) * level / 100.0) + 5)
                        * nature.getSpeedMod()
        );
    }

}
