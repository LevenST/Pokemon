public class PokemonEgg extends PokemonSpecies {
    // Fields mirrored from Pokemon
    Gender gender;
    Abilities ability;
    Nature nature;
    boolean isShiny;
    Stats ivs;
    MovesetMove[] moves;
    String ball;

    // Egg-specific fields
    Pokemon father;
    Pokemon mother;
    int currentCycles;
    String eggType;

    /**
     * Alias for hatch cycles (maps to species eggCycles).
     * Kept explicitly because the spec references hatchCycles by name.
     */
    int hatchCycles;

    /**
     * Constructor that takes a species and all remaining fields.
     * Note: eggType is forced to "normal" for now per spec.
     */
    public PokemonEgg(
            PokemonSpecies species,
            Gender gender,
            Abilities ability,
            Nature nature,
            boolean isShiny,
            Stats ivs,
            MovesetMove[] moves,
            String ball,
            Pokemon mother,
            Pokemon father,
            int currentCycles,
            String eggType
    ) {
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
        this.hatchCycles = this.eggCycles;
        this.eggType = "normal";
    }

    /**
     * Alternate "all fields" constructor with parents up front (often easier to call).
     * Note: eggType is forced to "normal" for now per spec.
     */
    public PokemonEgg(
            PokemonSpecies species,
            Pokemon mother,
            Pokemon father,
            int currentCycles,
            Gender gender,
            Abilities ability,
            Nature nature,
            boolean isShiny,
            Stats ivs,
            MovesetMove[] moves,
            String ball,
            String eggType
    ) {
        this(species, gender, ability, nature, isShiny, ivs, moves, ball, mother, father, currentCycles, eggType);
    }

    /**
     * Constructor that takes species, mother, and father, and initializes the other
     * fields corresponding to how Pokemon.init() initializes them.
     * For now eggType is always "normal".
     */
    public PokemonEgg(PokemonSpecies species, Pokemon mother, Pokemon father) {
        super(species);
        this.mother = mother;
        this.father = father;
        this.currentCycles = 0;
        this.hatchCycles = this.eggCycles;
        this.eggType = "normal";
        initLikePokemon();
    }

    private void initLikePokemon() {
        gender = getGender(genderRate);
        ability = ability2 == null ? ability1 : getRandom(0, 1) == 0 ? ability1 : ability2;
        nature = Nature.values()[getRandom(0, Nature.size)];
        isShiny = getRandom(0, 8191) == 0;
        generateIVs();

        // Eggs don't have a battle moveset/level in this codebase, so default to empty.
        moves = new MovesetMove[0];

        // Pokemon.init() doesn't set ball; for eggs we choose a safe default.
        // If a mother exists and has a ball set, prefer that.
        if (mother != null && mother.ball != null) {
            ball = mother.ball;
        } else {
            ball = "Poke Ball";
        }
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
     * Whether the egg should hatch (currentCycles >= hatchCycles).
     */
    public boolean shouldHatch() {
        return currentCycles >= hatchCycles;
    }

    /**
     * Returns the egg hatch status text based on remaining cycles.
     *
     * 5 or fewer: Sounds can be heard coming from inside! It will hatch soon!
     * 6-10: It appears to move occasionally. It may be close to hatching.
     * 11-40: What will hatch from this? It doesn't seem close to hatching.
     * 41 or more: It looks like this Egg will take a long time to hatch.
     */
    public String getHatchStatusText() {
        int remaining = hatchCycles - currentCycles;
        if (remaining < 0) remaining = 0;

        if (remaining <= 5) {
            return "Sounds can be heard coming from inside! It will hatch soon!";
        }
        if (remaining <= 10) {
            return "It appears to move occasionally. It may be close to hatching.";
        }
        if (remaining <= 40) {
            return "What will hatch from this? It doesn't seem close to hatching.";
        }
        return "It looks like this Egg will take a long time to hatch.";
    }

    @Override
    public String toString() {
        return String.format(
                "Egg Species: %s\nEgg Type: %s\nCurrent Cycles: %d\nHatch Cycles: %d\n" +
                        "Gender: %s\nAbility: %s\nNature: %s\nShiny: %b\nIVs: %s\nBall: %s\n" +
                        "Hatch Status: %s",
                name, eggType, currentCycles, hatchCycles,
                gender, ability, nature, isShiny, ivs, ball,
                getHatchStatusText()
        );
    }
}
