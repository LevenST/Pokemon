public class LearnsetMove {
    private String move;
    private int level;
    private boolean evoMove;

    public LearnsetMove(String move, int level, boolean evoMove) {
        this.move = move;
        this.level = level;
        this.evoMove = evoMove;
    }

    public LearnsetMove(String move, int level) {
        this.move = move;
        this.level = level;
        evoMove = false;
    }

    public String getMove() {
        return move;
    }

    public int getLevel() {
        return level;
    }

    public boolean isEvoMove() {
        return evoMove;
    }

    @Override
    public String toString() {
        return move + " lv." + level;
    }
}
