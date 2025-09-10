package cardPack;

public enum Pattern {
    SPACE(0), DIAMOND(1), HEART(2), CLOB(3);

    private final int value;

    Pattern(int value){
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
