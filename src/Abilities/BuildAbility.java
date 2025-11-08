package Abilities;

import MapItems.Map;

import java.awt.event.KeyEvent;

public class BuildAbility extends EmptyAbility {
    public void use(Map map, int x, int y, int typedKey)
    {
        switch (typedKey)
        {
            case KeyEvent.VK_UP:
            {
                System.out.println("Я строю одну стенку сверху");
                map.wallManipulation(x, y-1);
                break;
            }
            case KeyEvent.VK_LEFT:
            {
                System.out.println("Я строю одну стенку слева");
                map.wallManipulation(x-1, y);
                break;
            }
            case KeyEvent.VK_RIGHT:
            {
                System.out.println("Я строю одну стенку справа");
                map.wallManipulation(x+1, y);
                break;
            }
            case KeyEvent.VK_DOWN:
            {
                System.out.println("Я строю одну стенку снизу");
                map.wallManipulation(x, y+1);
                break;
            }
        }
    }
}
