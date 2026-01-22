import java.util.ArrayList;
import java.util.List;

public class PokemonEgg extends PokemonSpecies {
    Gender gender;
    Abilities ability;
    Nature nature;
    boolean isShiny;
    Stats ivs;
    MovesetMove[] moves;
    String ball;

    Pokemon father;
    Pokemon mother;
    int currentCycles;
    String eggType;

    public PokemonEgg(PokemonSpecies species, Gender gender, Abilities ability, Nature nature, boolean isShiny,
                      Stats ivs, MovesetMove[] moves, String ball, Pokemon father, Pokemon mother,
                      int currentCycles, String eggType) {
        super(species);
        this.gender = gender;
        this.ability = ability;
        this.nature = nature;
        this.isShiny = isShiny;
        this.ivs = ivs;
        this.moves = moves;
        this.ball = ball;
        this.father = father;
        this.mother = mother;
        this.currentCycles = currentCycles;
        this.eggType = eggType;
    }

    public PokemonEgg(PokemonSpecies species, Pokemon mother, Pokemon father) {
        super(species);
        this.mother = mother;
        this.father = father;
        this.currentCycles = 0;
        this.eggType = "normal";
        if (mother != null) {
            this.ball = mother.ball;
        } else {
            this.ball = "Poke Ball";
        }
        init();
    }

    private void init() {
        this.gender = getGender(this.genderRate);
        this.ability = this.ability2 == null ? this.ability1 : getRandom(0, 1) == 0 ? this.ability1 : this.ability2;
        this.nature = Nature.values()[(getRandom(0, Nature.size))];
        this.isShiny = getRandom(0, 8191) == 0;
        generateIVs();
        initializeMoves();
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

    private void initializeMoves() {
        int level = 1;
        if (learnSet == null || learnSet.length == 0) {
            moves = new MovesetMove[0];
            return;
        }

        List<String> moveNames = new ArrayList<>();

        for (LearnsetMove move : learnSet) {
            if (move.getLevel() <= level || move.isEvoMove()) {
                moveNames.add(move.getMove());
            }
        }

        if (moveNames.size() > 4) {
            moveNames = moveNames.subList(moveNames.size() - 4, moveNames.size());
        }

        if (moveNames.isEmpty()) {
            moves = new MovesetMove[0];
            return;
        }

        List<MovesetMove> movesList = new ArrayList<>();

        for (int i = 0; i < moveNames.size(); i++) {
            Move moveData = MoveRepository.getMove(moveNames.get(i));
            if (moveData != null) {
                movesList.add(new MovesetMove(moveData, i));
            }
        }

        moves = movesList.toArray(new MovesetMove[0]);
    }

    public boolean shouldHatch() {
        return currentCycles >= eggCycles;
    }

    public String getHatchStatusText() {
        int remaining = eggCycles - currentCycles;
        if (remaining <= 5) {
            return "Sounds can be heard coming from inside! It will hatch soon!";
        } else if (remaining <= 10) {
            return "It appears to move occasionally. It may be close to hatching.";
        } else if (remaining <= 40) {
            return "What will hatch from this? It doesn't seem close to hatching.";
        } else {
            return "It looks like this Egg will take a long time to hatch.";
        }
    }
}
