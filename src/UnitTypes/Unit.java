package UnitTypes;


import java.util.ArrayList;
import java.util.HashMap;
import MapItems.*;
import Abilities.*;


public abstract class Unit {
    private int x;
    private int y = 0;

    private int route = 0; // 0->7
    private HashMap<Integer, Integer> routeMap = new HashMap<>();


    private int life;

    public void damage()
    {
        life -= 10;
        lifeCheck();

    }

    private ArrayList<Point> path = new ArrayList<>();

    private Map map = null;

    private final int maxLife = 100;

    private boolean is_alife = true;


    private int coalition = 0;


    public int getRoute() {
        return route;
    }
    public int getCoalition() {
        return coalition;
    }
    public void setCoalition(int coalition) {
        this.coalition = coalition;
    }

    private Abilities ability = new EmptyAbility();
    public Abilities getAbility() {
        return ability;
    }





    public Unit(int x, int y) {
        this.life = this.maxLife;
        this.x = x;
        this.y = y;
        this.ability = new EmptyAbility();
        routeMap.put(-10, 0);
        routeMap.put(-9, 1);
        routeMap.put(1, 2);
        routeMap.put(11, 3);
        routeMap.put(10, 4);
        routeMap.put(9, 5);
        routeMap.put(-1, 6);
        routeMap.put(-11, 7);
    }





    public void setPath(ArrayList<Point> path) {
        this.path = path;
    }

    public Map getMap() {
        return map;
    }

    public void setMap(Map map) {
        this.map = map;
        this.map.putUnit(x,y);
    }

    public int getMaxLife() {
        return maxLife;
    }

    public boolean isAlive() {return is_alife;}

    public void lifeCheck() {
        if (life <= 0)
        {
            is_alife = false;
            map.remove(x,y);
        }
        else is_alife = true;
    }
    public void tick() {
        if (!path.isEmpty()) {
            Point p = path.get(0);

            if(map.isEmpty(p.x(),p.y()))
            {
                //if ((x != tx || y != ty) && isAlife){
                //    damage();
                //}
                map.remove(x,y);

                route = routeMap.get(p.x() - x+10*(p.y()-y));



                x = p.x();
                y = p.y();
                map.putUnit(x,y);
                path.remove(0);
            }
        }

        lifeCheck();
    }

    public abstract void setTarget(int cx, int cy);

    public int getLife() {
        return life;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }


    public void setAbility(Abilities ability)
    {
        this.ability = ability;
    }

    public FireBall shoot()
    {
        return new FireBall(x*50+100, y*50+100, route);
    }

}
