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
import java.awt.HeadlessException;
import javax.swing.JFrame;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

   
public class GameFrame extends JFrame
{
    private static final long serialVersionVID=1L;
    private int count=0;
    private int l=0;
    private int rows = 17+1;
    private int cols=16+1;
    private boolean[][] visited = new boolean[rows][cols];
    private boolean[][] shouldnotbevisited = new boolean[rows][cols];
    private int startX0=-1;
    private int startX1=-1;
    private int startY0=-1;
    private int startY1=-1;
     static class Node {
        int x, y, cost;

        Node(int x, int y, int cost) {
            this.x = x;
            this.y = y;
            this.cost = cost;
        }
    }
    
    public GameFrame() throws HeadlessException
    {
        super("GridComponent");
       var gridPanel=new GamePanel();
       gridPanel.addState(1,Color.blue);
       gridPanel.addState(2,Color.white);
       gridPanel.addState(3, Color.red);
       gridPanel.addState(4, Color.pink);
       gridPanel.setGridListener(new GamePanel.GridListener() {
            public void gridReady() {
                 //To change body of generated methods, choose Tools | Templates.
                 //gridPanel.setCell(1,0,16);
                 //gridPanel.setCell(1,17,0);
                  //gridPanel.update();   
            }
            public void click(int gridx, int gridy, int button) {
                //To change body of generated methods, choose Tools | Templates.
                int state = gridPanel.getCell(gridx, gridy);
                if(state==0&&count<2)
                {
                    gridPanel.setCell(4,gridx,gridy);
                    gridPanel.update(); 
                    if(count==0)
                    {
                        startX0=gridx;
                        startY0=gridy;
                    }
                    else
                    {
                        startX1=gridx;
                        startY1=gridy;
                    }
                    count++;
                } 
                else
                {
                gridPanel.setCell(3,gridx,gridy);
                gridPanel.update(); 
                shouldnotbevisited[gridx][gridy]=true;
                l++;
                }
                if(l==5)
                {
                    int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} };
                     Queue<int[]> queue = new LinkedList<>();
                    queue.add(new int[]{startX0, startY0});
                    visited[startX0][startY0] = true;
                     while (!queue.isEmpty()) {
                           int[] current = queue.poll();
                           int x = current[0];
                           int y = current[1];
            //System.out.println("Visited: (" + x + ", " + y + ")");
                         for (int[] direction : directions) {
                         int newX = x + direction[0];
                         int newY = y + direction[1];
                       if (newX >= 0 && newX < rows && newY >= 0 && newY < cols && !visited[newX][newY]&& !shouldnotbevisited[newX][newY]) {
                          if(newX==startX1&&newY==startY1)
                          {
                              visited[newX][newY] = true;
                              gridPanel.setCell(1,newX,newY);
                               gridPanel.update(); 
                               while(!queue.isEmpty())
                                    queue.poll();
                               break;
                          }
                           queue.add(new int[]{newX, newY});
                         visited[newX][newY] = true;
                         gridPanel.setCell(2,newX,newY);
                         gridPanel.update(); 
                       }
                     }
                   } 
                    Dijkstra2D  dj=new Dijkstra2D();
                    
                   List<int[]> l1= dj.findShortestPath(startX0, startY0,startX1, startY1,shouldnotbevisited);
                    for(int i=0;i<l1.size();i++)
                    {
                        int klx=l1.get(i)[0];
                        int kly=l1.get(i)[1];
                        gridPanel.setCell(4,klx,kly);
                        gridPanel.update();
                    }
               }
            }
       });
       setSize(600,600);
       this.setResizable(false);
       setContentPane(gridPanel);
       this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setVisible(true);
    }
   
    }

