package MapItems;

public class FireBall {
    int x;
    int y;
    int route;
    public int getRoute() {
        return route;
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
    public FireBall(int x, int y, int route)
    {
        this.x = x;
        this.y = y;
        this.route = route;
    }
}
