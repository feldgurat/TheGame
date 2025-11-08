package MapItems;

public class Instrument {
    private int x;
    private int y;



    private int instrumentType;

    public static final int SHOVEL = 1;
    public static final int SWORD = 2;


    public Instrument(int x, int y, int instrumentType)
    {
        this.x = x;
        this.y = y;
        this.instrumentType = instrumentType;

    }
    public int getInstrumentType() {
        return instrumentType;
    }
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
}
