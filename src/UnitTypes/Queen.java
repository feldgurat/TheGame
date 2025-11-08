package UnitTypes;

import Algorithms.WaveAlg;

public class Queen extends Unit {

    public Queen(int x, int y) {
        super(x, y);
    }

    @Override
    public void setTarget(int cx, int cy)
    {
        this.setPath(new WaveAlg().findQueenPath(this.getMap().getField(), this.getX(), this.getY(), cx, cy));
    }

}
