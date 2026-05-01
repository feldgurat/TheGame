package UnitTypes;


import Algorithms.WaveAlg;

public class Bishop extends Unit {

    public Bishop(int x, int y) {
        super(x, y);
    }

    @Override
    public void setTarget(int cx, int cy)
    {
        this.setPath(new WaveAlg().findBishopPath(this.getMap().getField(), this.getX(), this.getY(), cx, cy));
    }
}
