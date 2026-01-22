public class MovesetMove extends Move {
    int position;
    int maxPP;
    int currentPP;
    int ppUps;

    public MovesetMove(String name, Types type, int baseDamage, int accuracy, int baseMaxPP, MoveEffect[] moveEffects,
                       MoveCategory moveCategory, String description, int generation, int position, int maxPP, int currentPP, int ppUps) {
        super(name, type, baseDamage, accuracy, baseMaxPP, moveEffects, moveCategory, description, generation);
        this.position = position;
        this.maxPP = maxPP;
        this.currentPP = currentPP;
        this.ppUps = ppUps;
    }

    public MovesetMove(String name, Types type, int baseDamage, int accuracy, int baseMaxPP, MoveEffect[] moveEffects,
                       MoveCategory moveCategory, String description, int generation, int position) {
        super(name, type, baseDamage, accuracy, baseMaxPP, moveEffects, moveCategory, description, generation);
        this.position = position;
        maxPP = baseMaxPP;
        currentPP = maxPP;
        ppUps = 0;
    }

    public MovesetMove(Move move, int position){
        super(move);
        this.position = position;
        maxPP = baseMaxPP;
        currentPP = maxPP;
        ppUps = 0;
    }

    public MovesetMove(Move move, int position, int maxPP, int currentPP, int ppUps){
        super(move);
        this.position = position;
        this.maxPP = maxPP;
        this.currentPP = currentPP;
        this.ppUps = ppUps;
    }

    public boolean usePPUp() {
        if (maxPP >= 5 && ppUps < 3) {
            int ppStep = baseMaxPP / 5;
            maxPP += ppStep;
            currentPP += ppStep;
            ppUps++;
            return true;
        }
        return false;
    }

    public boolean usePPMax() {
        if (maxPP >= 5 && ppUps < 3) {
            boolean increasing = true;
            while (increasing) {
                increasing = usePPUp();
            }
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + " p" + position + " " + currentPP + "/" + maxPP + "pp ";
    }
}
