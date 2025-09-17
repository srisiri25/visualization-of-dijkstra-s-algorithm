/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package newpackage;

/**
 *
 * @author Gottumukkala
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.HeadlessException;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.util.*;
import java.awt.image.BufferedImage;
public class GamePanel extends JPanel{

   private GridListener gridListener;

   
   public interface GridListener{
       void gridReady();
       void click(int gridx,int gridy,int button);
   }
    public void setGridListener(GridListener gridListener)
   {
       this.gridListener=gridListener;
   }
   private static final long serialVersionVID=1L;
   private static final Font font=new Font("Courier",Font.BOLD,25);
   private static final int CELLSIZE=30;
   private int gridWidth;
   private int gridHeight;
   private int leftMargin;
   private int topMargin;
   private Map<Integer,BufferedImage> statesMap = new HashMap<>();
   private Integer[][] states;
   public GamePanel(){
       setBackground(Color.gray.darker());
       addState(0,Color.orange);
       addMouseListener(new MouseAdapter()
       {
           @Override
           public void mouseClicked(MouseEvent e)
           {
               int gridx=(e.getX()-leftMargin)/CELLSIZE;
               int gridy=(e.getY()-topMargin)/CELLSIZE;
               if(gridListener !=null)
               {
                   gridListener.click(gridx, gridy, e.getButton());
               }
               super.mouseClicked(e);
           }
       });
   }
   public void update()
   {
       repaint();
   }
   @Override
   public void paint(Graphics g)
   {
       super.paint(g);
       Graphics g2=(Graphics2D) g;
       int width = getWidth();
       int height= getHeight();
       gridWidth =(width/CELLSIZE)-1;
       gridHeight =(height/CELLSIZE)-1;
       initCells(gridWidth ,gridHeight);
       int xSpare = width-(gridWidth*CELLSIZE);
       int ySpare = height-(gridHeight*CELLSIZE);
       
       leftMargin = xSpare/2;
       topMargin =ySpare/2;
       
       g2.setColor(Color.BLUE);
       g2.fillRect(leftMargin ,topMargin ,width+1-xSpare,height+1-ySpare);
       g2.setColor(Color.black);
       for(int gridy=0;gridy<gridHeight;gridy++)
       {
           for(int gridx=0;gridx<gridWidth;gridx++)
           {
               int x= gridx*CELLSIZE+leftMargin;
               int y=gridy*CELLSIZE+topMargin;
              
               Integer state =states[gridy][gridx];
               BufferedImage bi = statesMap.get(state);
               //System.out.println(bi);
               g2.drawImage(bi,x+1,y+1,null);
           }
       }
   }
   
 
    public void addState(int i, Color blue) {
        BufferedImage bl=new BufferedImage(CELLSIZE-1,CELLSIZE-1,BufferedImage.TYPE_INT_RGB);
        Graphics2D g=bl.createGraphics();
        g.setColor(blue);
        g.fillRect(0, 0,CELLSIZE-1,CELLSIZE-1);
        g.dispose();
        statesMap.put(i,bl);
       
    }
     private void initCells(int gridWidth, int gridHeight) {
        if(states!=null)
           return;
        states =new Integer[gridHeight][gridWidth];
        Arrays.stream(states).forEach(a->Arrays.fill(a, 0));
        if(gridListener!=null)
            gridListener.gridReady();
    }
     public void setCell(int state, int x,int y)
     {
         states[y][x]=state;
     }
     public int getCell(int x,int y)
     {
         return states[y][x];
     }
        
    }
         
     

