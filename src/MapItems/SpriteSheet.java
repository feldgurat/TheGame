package MapItems;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

public class SpriteSheet {
    BufferedImage source = null;

    public void setSource(BufferedImage source) {
        this.source = source;
    }


    public BufferedImage grabSprite(int route)
    {
        if(route > 4)
        {
            BufferedImage mirror = new BufferedImage(90, 90, BufferedImage.TYPE_INT_ARGB);
            Graphics g = mirror.getGraphics();
            g.drawImage(source.getSubimage((8-route) * 90, 0, 90, 90), 0, 0, 90,90,90,0,0,90,null);
            return mirror;
        }

        return source.getSubimage(route*90, 0, 50, 50);
    }
}
