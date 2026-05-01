package MapItems;

public class Map {
    public static final int WALL = -2;
    public static final int EMPTY = -1;
    public static final int UNIT = -3;
    public static final int ITEM = -4;
    int[][] field = new int[][] {
            {-1,-1,-1,-1,-1,-2,-1,-1,-1,-1},
            {-1,-1,-2,-1,-1,-1,-2,-1,-1,-1},
            {-1,-1,-2,-1,-1,-1,-1,-1,-1,-1},
            {-1,-1,-2,-1,-1,-1,-1,-1,-1,-1},
            {-1,-1,-2,-2,-1,-1,-1,-1,-1,-1},
            {-1,-1,-1,-1,-1,-1,-2,-1,-1,-1},
            {-1,-1,-1,-1,-1,-1,-1,-2,-1,-1},
            {-1,-1,-1,-1,-1,-1,-1,-1,-2,-1}
    };
    // int[][] field = new int[][] {
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1},
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1},
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1},
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1},
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1},
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1},
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1},
    //     {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1}
    // };
    public int[][] getField() {
        int[][] copy = new int[field.length][];
        for (int i = 0; i < field.length; i++) {
            int[] row = new int[field[i].length];
            for (int j = 0; j < field[i].length; j++) {
                row[j] = field[i][j];
            }
            copy[i] = row;
        }
        return copy;
    }

    public int getCol() {
        return  field[0].length;
    }
    public int getRow() {

        return field.length;
    }


//    public int getValue(int x, int y) {
//        return field[y][x];
//    }

    public boolean isWall(int x, int y) {
        if (x >= 0 && y >= 0 && y < field.length && x < field[0].length) {
            return field[y][x] == WALL;
        }
        else
        {
            return false;
        }

    }

    public void putUnit(int x, int y) {
        if (field[y][x] == EMPTY) {
            field[y][x] = UNIT;
        }
    }

    public boolean isEmpty(int x,int y)
    {
        return field[y][x] == EMPTY;
    }

    public void remove(int x, int y) {
        field[y][x] = EMPTY;
    }

    public void wallManipulation(int x, int y)
    {
        if (x >= 0 && y >= 0 && y < field.length && x < field[0].length) {
            if (field[y][x] == EMPTY) {
                field[y][x] = WALL;
            }
            else if (field[y][x] == WALL) {
                field[y][x] = EMPTY;
            }
        }
    }

    public boolean inMap(int x, int y) {
        if (x >= 0 && y >= 0 && y < field.length && x < field[0].length) {
            return true;
        }
        else return false;
    }

    public boolean canDrop(int x, int y) {
        if (x >= 0 && y >= 0 && y < field.length && x < field[0].length) {
            if (field[y][x] != Map.WALL && field[y][x] != Map.ITEM)
            {
                return true;
            }
            else
            {
                return false;
            }
        }
        else return false;
    }
}
