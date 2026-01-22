public enum EggGroup {
    MINERAL,
    AMORPHOUS,
    GRASS,
    WATER_3,
    WATER_2,
    WATER_1,
    BUG,
    DRAGON,
    FLYING,
    FIELD,
    HUMAN_LIKE,
    FAIRY,
    MONSTER,
    DITTO,
    NO_EGGS;

    public static final int size;
    static {
        size = values().length;
    }
}
