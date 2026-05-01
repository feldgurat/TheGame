package Algorithms;

import java.util.ArrayList;
import java.util.Collections;
import MapItems.*;

public class WaveAlg {
    // public static void main(String[] args) {
    //     MapItems.Map map = new MapItems.Map();
    //     int[][] field = map.getField();
    //     int[] dx = new int[]{0, 0, -1, 1};
    //     int[] dy = new int[]{-1, 1, -0, 0};
    //     ArrayList<MapItems.Point> path = new Algorithms.WaveAlg().findPath(field,0,0,4,4,dx,dy);
    //     printArr(field);
    // }

    // private static void printArr(int[][] field) {
    //     for (int i = 0; i < field.length; i++) {
    //         for (int j = 0; j < field[i].length; j++) {
    //             System.out.print(field[i][j]+"\t");
    //         }
    //         System.out.println();
    //     }
    // }

    public ArrayList<Point> findQueenPath(int[][] field, int x, int y, int tx, int ty) {
        int[] dx = new int[]{0, 0, -1, 1, 1, 1, -1, -1};
        int[] dy = new int[]{-1, 1, -0, 0, -1, 1, 1, -1};
        return findPath(field, x, y, tx, ty, dx, dy);
    }

    public ArrayList<Point> findRookPath(int[][] field, int x, int y, int tx, int ty) {
        int[] dx = new int[]{0, 0, -1, 1};
        int[] dy = new int[]{-1, 1, 0, 0};
        return findPath(field, x, y, tx, ty, dx, dy);
    }
    public ArrayList<Point> findHorsePath(int[][] field, int x, int y, int tx, int ty) {
        int[] dx = new int[]{1, 1, -2, 2, -1, -1, -2, 2};
        int[] dy = new int[]{-2, 2, 1, 1, 2, -2, -1, 1};
        return findPath(field, x, y, tx, ty, dx, dy);
    }
    public ArrayList<Point> findBishopPath(int[][] field, int x, int y, int tx, int ty) {
        int[] dx = new int[]{1, 1, -1, -1};
        int[] dy = new int[]{-1, 1, 1, -1};
        return findPath(field, x, y, tx, ty, dx, dy);
    }

    private ArrayList<Point> findPath(int[][] field, int x, int y, int tx, int ty, int[] dx, int[] dy) {

        if (field[ty][tx] != Map.EMPTY || field[y][x] == Map.WALL) {
            System.out.println("otpravleno na stenku" + tx + ", " + ty  + ", " + x + ", " + y);
            return new ArrayList<Point>();
        }

        ArrayList<Point> oldWave = new ArrayList<>();
        ArrayList<Point> wave = new ArrayList<>();
        oldWave.add(new Point(x,y));
        int count = 0;
        field[y][x] = count;
        boolean isExist = false;
        out:
        while(!oldWave.isEmpty()){
            count++;
            for(Point p: oldWave){

                for (int i = 0; i < dx.length; i++) {
                    int cx = p.x() + dx[i];
                    int cy = p.y() + dy[i];
                    if (cx >= 0 && cy >= 0 && cy < field.length && cx < field[i].length) {
                        if (field[cy][cx] == -1) {
                            field[cy][cx] = count;

                            if(cx == tx && cy == ty)
                            {
                                isExist = true;
                                break out;
                            }
                            wave.add(new Point(cx, cy));
                        }
                    }
                }
            }
            oldWave = new ArrayList<>(wave);
            wave.clear();
        }


        System.out.println("Начало восстановления пути");



        wave.clear();
        if (isExist) {
            wave.add(new Point(tx,ty));
            restore:
            while(field[ty][tx] != 0) {
                for (int i = 0; i < dx.length; i++) {
                    int cx = tx + dx[i];
                    int cy = ty + dy[i];
                    if (cx >= 0 && cy >= 0 && cy < field.length && cx < field[i].length) {
                        if (field[cy][cx] == field[ty][tx] - 1) {
                            tx = cx;
                            ty = cy;
                            if (tx == x && ty == y) {
                                break restore;
                            }
                            wave.add(new Point(tx, ty));
                            break;
                        }
                    }
                }
            }
        }
        System.out.println("Конец восстановления пути");

        Collections.reverse(wave);

        for (Point p: wave){
            System.out.println(p.x()+" "+p.y());
            //field[p.y()][p.x()] = 0;
        }
        return wave;
    }
}