public class PokemonEgg extends PokemonSpecies {
    // Fields from Pokemon
    Gender gender;
    Abilities ability;
    Nature nature;
    boolean isShiny;
    Stats ivs;
    MovesetMove[] moves;
    String ball;

    // PokemonEgg specific fields
    Pokemon father;
    Pokemon mother;
    int currentCycles;
    String eggType;

    /**
     * Constructor that takes in a PokemonSpecies and all remaining fields
     */
    public PokemonEgg(PokemonSpecies species, Gender gender, Abilities ability, Nature nature,
                      boolean isShiny, Stats ivs, MovesetMove[] moves, String ball,
                      Pokemon mother, Pokemon father, int currentCycles, String eggType) {
        super(species);
        this.gender = gender;
        this.ability = ability;
        this.nature = nature;
        this.isShiny = isShiny;
        this.ivs = ivs;
        this.moves = moves;
        this.ball = ball;
        this.mother = mother;
        this.father = father;
        this.currentCycles = currentCycles;
        this.eggType = eggType;
    }

    /**
     * Constructor that takes in a PokemonSpecies, mother, and father,
     * and initializes other fields similar to Pokemon.init()
     */
    public PokemonEgg(PokemonSpecies species, Pokemon mother, Pokemon father) {
        super(species);
        this.mother = mother;
        this.father = father;
        this.currentCycles = 0;
        this.eggType = "normal";
        
        // Initialize fields similar to Pokemon.init()
        this.gender = getGender(genderRate);
        this.ability = ability2 == null ? ability1 : getRandom(0, 1) == 0 ? ability1 : ability2;
        this.nature = Nature.values()[getRandom(0, Nature.size)];
        this.isShiny = getRandom(0, 8191) == 0;
        generateIVs();
        this.ball = "Poke Ball";
        this.moves = new MovesetMove[0]; // Eggs don't have moves yet
    }

    /**
     * Generates random IVs for the egg (similar to Pokemon.generateIVs())
     */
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

    /**
     * Returns a random number between min (inclusive) and max (exclusive)
     */
    private int getRandom(int min, int max) {
        return (int) (Math.random() * (max - min) + min);
    }

    /**
     * Determines gender based on gender rate (similar to Pokemon.getGender())
     */
    private Gender getGender(int gRate) {
        if (gRate == -1) return Gender.UNKNOWN;
        if (gRate == 0) return Gender.MALE;
        if (gRate == 1) return Gender.FEMALE;
        return getRandom(0, gRate - 1) == 0 ? Gender.FEMALE : Gender.MALE;
    }

    /**
     * Returns whether the egg should hatch
     * @return true if currentCycles >= eggCycles (hatchCycles)
     */
    public boolean shouldHatch() {
        return currentCycles >= eggCycles;
    }

    /**
     * Returns the status text for the egg hatching based on remaining cycles
     * @return status text describing how close the egg is to hatching
     */
    public String getHatchStatusText() {
        int remainingCycles = eggCycles - currentCycles;
        
        if (remainingCycles <= 0) {
            return "The egg is ready to hatch!";
        } else if (remainingCycles <= 5) {
            return "Sounds can be heard coming from inside! It will hatch soon!";
        } else if (remainingCycles <= 10) {
            return "It appears to move occasionally. It may be close to hatching.";
        } else if (remainingCycles <= 40) {
            return "What will hatch from this? It doesn't seem close to hatching.";
        } else {
            return "It looks like this Egg will take a long time to hatch.";
        }
    }

    @Override
    public String toString() {
        return String.format(
                "===== POKEMON EGG =====\n" +
                "Species: %s\n" +
                "Egg Type: %s\n" +
                "Current Cycles: %d / %d\n" +
                "Gender: %s\n" +
                "Ability: %s\n" +
                "Nature: %s\n" +
                "Shiny: %b\n" +
                "IVs: %s\n" +
                "Ball: %s\n" +
                "Mother: %s\n" +
                "Father: %s",
                name, eggType, currentCycles, eggCycles,
                gender, ability, nature, isShiny, ivs, ball,
                mother != null ? mother.name : "Unknown",
                father != null ? father.name : "Unknown"
        );
    }
}
