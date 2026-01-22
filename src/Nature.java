public enum Nature {
    HARDY  (1.0, 1.0, 1.0, 1.0, 1.0),
    LONELY (1.1, 0.9, 1.0, 1.0, 1.0),
    BRAVE  (1.1, 1.0, 1.0, 1.0, 0.9),
    ADAMANT(1.1, 1.0, 0.9, 1.0, 1.0),
    NAUGHTY(1.1, 1.0, 1.0, 0.9, 1.0),
    BOLD   (0.9, 1.1, 1.0, 1.0, 1.0),
    DOCILE (1.0, 1.0, 1.0, 1.0, 1.0),
    RELAXED(1.0, 1.1, 1.0, 1.0, 0.9),
    IMPISH (1.0, 1.1, 0.9, 1.0, 1.0),
    LAX    (1.0, 1.1, 1.0, 0.9, 1.0),
    TIMID  (0.9, 1.0, 1.0, 1.0, 1.1),
    HASTY  (1.0, 0.9, 1.0, 1.0, 1.1),
    SERIOUS(1.0, 1.0, 1.0, 1.0, 1.0),
    JOLLY  (1.0, 1.0, 0.9, 1.0, 1.1),
    NAIVE  (1.0, 1.0, 1.0, 0.9, 1.1),
    MODEST (0.9, 1.0, 1.1, 1.0, 1.0),
    MILD   (1.0, 0.9, 1.1, 1.0, 1.0),
    QUIET  (1.0, 1.0, 1.1, 1.0, 0.9),
    BASHFUL(1.0, 1.0, 1.0, 1.0, 1.0),
    RASH   (1.0, 1.0, 1.1, 0.9, 1.0),
    CALM   (0.9, 1.0, 1.0, 1.1, 1.0),
    GENTLE (1.0, 0.9, 1.0, 1.1, 1.0),
    SASSY  (1.0, 1.0, 1.0, 1.1, 0.9),
    CAREFUL(1.0, 1.0, 0.9, 1.1, 1.0),
    QUIRKY (1.0, 1.0, 1.0, 1.0, 1.0);

    private final double attackMod;
    private final double defenseMod;
    private final double specialAttackMod;
    private final double specialDefenseMod;
    private final double speedMod;

    public static final int size;
    static {
        size = values().length;
    }

    Nature(double attackMod, double defenseMod, double specialAttackMod, double specialDefenseMod, double speedMod) {
        this.attackMod = attackMod;
        this.defenseMod = defenseMod;
        this.specialAttackMod = specialAttackMod;
        this.specialDefenseMod = specialDefenseMod;
        this.speedMod = speedMod;
    }

    public double getAttackMod() {
        return attackMod;
    }

    public double getDefenseMod() {
        return defenseMod;
    }

    public double getSpecialAttackMod() {
        return specialAttackMod;
    }

    public double getSpecialDefenseMod() {
        return specialDefenseMod;
    }

    public double getSpeedMod() {
        return speedMod;
    }
}