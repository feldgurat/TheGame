
import Abilities.*;
import DAOfiles.InstrumentsDAO;
import DAOfiles.UnitDAO;
import MapItems.FireBall;
import MapItems.Map;
import MapItems.Instrument;
import MapItems.SpriteSheet;
import UnitTypes.Unit;

import javax.imageio.ImageIO;
import javax.swing.*;



import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;


public class Game extends JFrame implements Runnable{
    public static void main(String[] args) {
        Game frame = new Game();
        frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        frame.setBounds(10,100,1200,800);
        frame.setVisible(true);
        new Thread(frame).start();

    }
    int sizeX = 50;
    int sizeY = 50;
    int left = 100;
    int top = 100;
    //int selected = -1;
    HashSet<Unit> selectedUnits = new HashSet<>();

    boolean isWork = true;
    ArrayList <Unit> units = new ArrayList<>();
    Map map = new Map();
    //BufferedImage sprite;
    //BufferedImage wall = null;
    //BufferedImage shovel = null;
    HashMap<String, BufferedImage> images = new HashMap<>();


    int col = map.getCol();
    ArrayList<Instrument> instruments = new ArrayList<>();
    SpriteSheet spriteSheet = new SpriteSheet();

    ArrayList<FireBall> fireBalls = new ArrayList<>();





    int row = map.getRow();

    public Game() throws HeadlessException {



        Runnable timer = new Runnable() {
            @Override
            public void run()
            {
                while (isWork) {
                    for (FireBall b : fireBalls) {
                        switch (b.getRoute()) {
                            case 0:
                                b.setY(b.getY() - 1);
                                break;
                            case 1:
                                b.setX(b.getX() + 1);
                                b.setY(b.getY() - 1);
                                break;
                            case 2:
                                b.setX(b.getX() + 1);
                                break;
                            case 3:
                                b.setX(b.getX() + 1);
                                b.setY(b.getY() + 1);
                                break;
                            case 4:
                                b.setY(b.getY() + 1);
                                break;
                            case 5:
                                b.setX(b.getX() - 1);
                                b.setY(b.getY() + 1);
                                break;
                            case 6:
                                b.setX(b.getX() - 1);
                                break;
                            case 7:
                                b.setX(b.getX() - 1);
                                b.setY(b.getY() - 1);
                                break;

                            default:
                                break;
                        }
                    }
                    repaint();

                    ArrayList<FireBall> td = new ArrayList<>();
                    ArrayList<Unit> dead = new ArrayList<>();
                    for (FireBall b : fireBalls) {
                        for (Unit unit : units) {
                            if ((b.getX() == unit.getX() * sizeX + left) && (b.getY() == unit.getY() * sizeY + top)) {
                                td.add(b);
                                unit.damage();
                                if (!unit.isAlive())
                                {
                                    dead.add(unit);
                                }
                            } else if (map.isWall((b.getX() - left) / sizeX, (b.getY() - top) / sizeY)) {
                                td.add(b);
                                map.wallManipulation((b.getX() - left) / sizeX, (b.getY() - top) / sizeY);
                            } else if (!map.inMap((b.getX() - left) / sizeX, (b.getY() - top) / sizeY)) {
                                td.add(b);
                            }
                        }
                    }
                    for (Unit u : dead)
                    {
                        units.remove(u);
                    }
                    for (FireBall fireBall : td) {
                        fireBalls.remove(fireBall);
                    }

                    try {
                        Thread.sleep(3);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        };

        new Thread(timer).start();


        images.put("sprite", null);
        images.put("wall", null);
        images.put("shovel", null);
        images.put("sword", null);
        images.put("error", null);
        try {
            //sprite = ImageIO.read(new File("resources/Dragon.png"));
            images.replace("sprite", ImageIO.read(new File("resources/Dragon.png")));
            spriteSheet.setSource(images.get("sprite"));
            //wall = ImageIO.read(new File("resources/stena.jpg"));
            images.replace("wall", ImageIO.read(new File("resources/stena.jpg")));
            //shovel = ImageIO.read(new File("resources/shovel.png"));
            images.replace("shovel", ImageIO.read(new File("resources/shovel.png")));
            images.replace("sword", ImageIO.read(new File("resources/sword.png")));
            images.replace("error", ImageIO.read(new File("resources/error.png")));


        } catch (IOException e) {
            //System.out.println("very cringe");
            //sprite = new BufferedImage(sizeX, sizeY, BufferedImage.TYPE_INT_RGB);
            images.replace("sprite", new BufferedImage(sizeX, sizeY, BufferedImage.TYPE_INT_RGB));
            Graphics g2 = images.get("sprite").getGraphics();
            g2.setColor(new Color(160,60,60));
            g2.fillRect(0, 0, sizeX , sizeY);

            Graphics g = images.get("sprite").getGraphics();
            g.setColor(Color.YELLOW);
            g.fillOval(0, 0, sizeX , sizeY);


        }


        units = UnitDAO.getUnits();
        for (int i = 0; i < units.size(); i++) {
            Unit u = units.get(i);
            u.setMap(map);
            u.setCoalition(i % 2);
        }

        instruments = InstrumentsDAO.getInstruments();


        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent mouseEvent) {
                int cx = (mouseEvent.getX() - left)/ sizeX;
                int cy = (mouseEvent.getY() - top)/ sizeY;
                if ((mouseEvent.getX() - left) < 0 || (mouseEvent.getY() - top) < 0 || cx >= map.getCol() || cy >= map.getRow()) {
                    System.out.println("incorrect mouse input");
                    return;
                }
                if(mouseEvent.getButton()==MouseEvent.BUTTON1) {
                    for (Unit u : units) {
                        if (u.getX() == cx && u.getY() == cy) {
                            if (!selectedUnits.contains(u)) {
                                selectedUnits.add(u);
                            } else {
                                selectedUnits.remove(u);
                            }
                        }
                    }
                }else if(mouseEvent.getButton()==MouseEvent.BUTTON3){
                    for (Unit su : selectedUnits) {
                        su.setTarget(cx, cy);
                    }
                    //Unit u = units.get(selected);

                }
                repaint();
            }
        });

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent windowEvent) {
                isWork = false;
            }
        });

        this.addKeyListener(new KeyListener() {

            @Override
            public void keyTyped(KeyEvent keyEvent) {


                ArrayList<Unit> toDel = new ArrayList<>();
                ArrayList<Unit> toDelSel = new ArrayList<>();

                for (Unit selected : selectedUnits)
                {
                    if (keyEvent.getKeyChar() == 'F' || keyEvent.getKeyChar() == 'f') {
                        fireBalls.add(selected.shoot());
                    }
                    if (!selected.getAbility().getClass().getSimpleName().equals("EmptyAbility") && (keyEvent.getKeyChar() == 'D' || keyEvent.getKeyChar() == 'd')) {

                        int x = selected.getX();
                        int y = selected.getY();
                        switch (selected.getRoute()) {
                            case 0:
                                if (map.canDrop(x, y - 1)) {
                                    y--;
                                }
                                break;
                            case 1:
                                if (map.canDrop(x + 1, y - 1)) {
                                    x++;
                                    y--;
                                }
                                break;
                            case 2:
                                if (map.canDrop(x + 1, y)) {
                                    x++;
                                }
                                break;
                            case 3:
                                if (map.canDrop(x + 1, y + 1)) {
                                    x++;
                                    y++;
                                }
                                break;
                            case 4:
                                if (map.canDrop(x, y + 1)) {
                                    y++;
                                }
                                break;
                            case 5:
                                if (map.canDrop(x - 1, y + 1)) {
                                    x--;
                                    y++;
                                }
                                break;
                            case 6:
                                if (map.canDrop(x - 1, y)) {
                                    x--;
                                }
                                break;
                            case 7:
                                if (map.canDrop(x - 1, y - 1)) {
                                    x--;
                                    y--;
                                }
                                break;
                            default:
                                break;
                        }
                        System.out.println(selected.getAbility().getClass().getSimpleName());
                        switch (selected.getAbility().getClass().getSimpleName()) {
                            case "BuildAbility": {
                                instruments.add(new Instrument(x, y, Instrument.SHOVEL));
                                break;
                            }
                            case "AttackAbility": {
                                instruments.add(new Instrument(x, y, Instrument.SWORD));
                                break;
                            }

                            default:
                                break;
                        }
                        selected.setAbility(new EmptyAbility());
                    }

                    if (selected.getAbility().getClass().getSimpleName().equals("AttackAbility") && (keyEvent.getKeyChar() == 'S' || keyEvent.getKeyChar() == 's')) {
                        //System.out.println("attack use");
                        for (Unit warrior : units) {
                            if (selected.getCoalition() != warrior.getCoalition()) {
                                HashMap<Integer, Integer> routeMap = new HashMap<>();
                                routeMap.put(-10, 0);
                                routeMap.put(-9, 1);
                                routeMap.put(1, 2);
                                routeMap.put(11, 3);
                                routeMap.put(10, 4);
                                routeMap.put(9, 5);
                                routeMap.put(-1, 6);
                                routeMap.put(-11, 7);

                                if (routeMap.get(warrior.getX() - selected.getX() + 10 * (warrior.getY() - selected.getY())) != null && selected.getRoute() == routeMap.get(warrior.getX() - selected.getX() + 10 * (warrior.getY() - selected.getY()))) {
                                    warrior.damage();
                                    if (!warrior.isAlive())
                                    {
                                        toDel.add(warrior);
                                        toDelSel.add(warrior);
                                    }
                                }
                            }
                        }
                    }
                }


                for (Unit del : toDel)
                {
                    units.remove(del);
                }
                for (Unit del : toDelSel)
                {
                    selectedUnits.remove(del);
                }
            }



            @Override
            public void keyPressed(KeyEvent e) {
                for (Unit selected : selectedUnits)
                {
                    if (selected.getAbility().getClass().getSimpleName().equals("BuildAbility") && (e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_RIGHT|| e.getKeyCode() == KeyEvent.VK_DOWN)) {
                        selected.getAbility().use(map, selected.getX(), selected.getY(), e.getKeyCode());
                    }
                }

            }

            @Override
            public void keyReleased(KeyEvent e) {
            }

        });
    }

    @Override
    public void run() {
        while (isWork) {
            for (Unit u: units) {
                u.tick();




                Instrument rIns = null;
                for (Instrument ins : instruments) {
                    if (u.getAbility().getClass().getSimpleName().equals("EmptyAbility") && u.getX()==ins.getX() && u.getY() == ins.getY()) {
                        //u.setAbility(new BuildAbility());
                        System.out.println("I GOT ABILITY MOTHEFAKA");

                        switch (ins.getInstrumentType())
                        {
                            case Instrument.SHOVEL:
                            {
                                u.setAbility(new BuildAbility());
                                break;
                            }
                            case Instrument.SWORD:
                            {
                                u.setAbility(new AttackAbility());
                                break;
                            }

                            default:
                                u.setAbility(new EmptyAbility());
                                break;
                        }
                        System.out.println(u.getAbility().getClass().getSimpleName());
                        rIns = ins;
                    }
                }
                instruments.remove(rIns);
            }


            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            repaint();
        }
    }

    public void paint(Graphics g) {
        this.createBufferStrategy(2);
        BufferStrategy bs = this.getBufferStrategy();
        g = bs.getDrawGraphics();
        super.paint(g);
        drawGrid(g);
        drawWall(g);
        drawUnit(g);

        drawFireBall(g);
        drawInstrument(g);
        bs.show();
    }
    private void drawFireBall(Graphics g)
    {
        for (FireBall b : fireBalls) {
            g.setColor(Color.red);
            g.fillOval(b.getX()+sizeX/2-5, b.getY()+sizeY/2-5, 10, 10);
            //g.fillOval(left + b.getX()*sizeX+sizeX/2-5, top+b.getY()*sizeY+sizeY/2-5, 10, 10);
        }
    }

    private void drawInstrument(Graphics g)
    {
        for (Instrument ins : instruments) {
            BufferedImage t = images.get("error");;
            switch (ins.getInstrumentType())
            {
                case Instrument.SHOVEL:
                {
                    t = images.get("shovel");
                    break;
                }
                case Instrument.SWORD:
                {
                    t = images.get("sword");
                    break;
                }

                default:
                    break;
            }
            g.drawImage(t, ins.getX()*sizeX+left, ins.getY()*sizeY+top, sizeX,sizeY, null);
        }
    }

    private void drawWall(Graphics g)
    {
        g.setColor(Color.GRAY);
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
//                if(field[i][j] == -2
                if (map.isWall(j, i)) {
//                    g.fillRect(left + j * sizeX, top + i * sizeY, sizeX, sizeY);
                    g.drawImage(images.get("wall"), left + j * sizeX, top + i * sizeY, sizeX, sizeY, null);
                }
            }
        }
    }

    private void drawUnit(Graphics g) {
        for (Unit selected : selectedUnits)
        {
            g.setColor(Color.red);
            g.drawOval(selected.getX() * sizeX + left, selected.getY() * sizeY + top, sizeX, sizeY);
        }
        for (int i = 0; i < units.size(); i++) {
            Unit u = units.get(i);

            g.setColor(new Color(u.getCoalition()*250, 120, 120));
            g.setFont(new Font("Arial",Font.BOLD, 16));
            g.drawString(u.getClass().getSimpleName()+" "+i, u.getX()*sizeX+left, u.getY()*sizeY+sizeY+top);


            g.setColor(Color.YELLOW);
            g.drawImage(spriteSheet.grabSprite(u.getRoute()), u.getX() * sizeX + left, u.getY() * sizeY + top, sizeX, sizeY, null);

//            if (selected == i) {
//                g.setColor(Color.red);
//                g.drawOval(u.getX() * sizeX + left, u.getY() * sizeY + top, sizeX, sizeY);
//            }




            g.setColor(Color.RED);
            g.fillRect(u.getX() * sizeX + left, u.getY() * sizeY + top, sizeX, sizeY / 10);

            g.setColor(Color.GREEN);
            g.fillRect(u.getX() * sizeX + left, u.getY() * sizeY + top, u.getLife() * sizeX / u.getMaxLife() , sizeY / 10);



            if (!u.getAbility().getClass().getSimpleName().equals("EmptyAbility")) {

                BufferedImage t = images.get("error");
                switch (u.getAbility().getClass().getSimpleName())
                {
                    case "BuildAbility":
                    {
                        t = images.get("shovel");
                        break;
                    }
                    case "AttackAbility":
                    {
                        t = images.get("sword");
                        break;
                    }

                    default: break;
                }

                g.drawImage(t, u.getX()*sizeX + left, u.getY()*sizeY + top,sizeX,sizeY,null);
            }
        }
    }

    private void drawGrid(Graphics g) {
        g.setColor(Color.BLACK);

        for (int i = 0; i < row + 1; i++) {
            g.drawLine(left, top + i * sizeY, left + sizeX * col, top + i * sizeY);
        }

        for (int i = 0; i < col + 1; i++) {
            g.drawLine(left + i * sizeX, top, left + i * sizeX, top + sizeY * row);
        }
    }

}
