public enum Effectiveness {
    NORMAL,
    NOT_VERY_EFFECTIVE,
    SUPER_EFFECTIVE,
    NO_EFFECT;

    public static final int size;
    static {
        size = values().length;
    }
}
