package UnitTypes;

import Algorithms.WaveAlg;

public class Rook extends Unit {

    public Rook(int x, int y) {
        super(x, y);
    }
    @Override
    public void setTarget(int cx, int cy)
    {
        this.setPath(new WaveAlg().findRookPath(this.getMap().getField(), this.getX(), this.getY(), cx, cy));
    }
}
