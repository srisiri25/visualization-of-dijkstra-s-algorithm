/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package newpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 *
 * @author Gottumukkala
 */

public class Dijkstra2D {
    static class Node {
        int x, y, cost;

        Node(int x, int y, int cost) {
            this.x = x;
            this.y = y;
            this.cost = cost;
        }
    }

    private static final int[] dX = {-1, 1, 0, 0};
    private static final int[] dY = {0, 0, -1, 1};

    public  List<int[]>  findShortestPath( int start0,int start1, int end0,int end1,boolean [][]shouldnotbevisited) {
        int rows = 18;
        int cols = 17;
        int [][]matrix=new int[rows][cols];
        int []end={end0,end1};
        int[][] dist = new int[rows][cols];
        Node[][] prev = new Node[rows][cols];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.cost));

        dist[start0][start1] = 0;
        pq.add(new Node(start0, start1, 0));

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            int x = current.x;
            int y = current.y;
            int cost = current.cost;

            if (x == end0&& y == end1) {
                return constructPath(prev, end);
                
            }

            for (int i = 0; i < 4; i++) {
                int newX = x + dX[i];
                int newY = y + dY[i];

                if (newX >= 0 && newX < rows && newY >= 0 && newY < cols&&!shouldnotbevisited[newX][newY]) {
                    int newCost = cost + 1 + matrix[newX][newY]; // Weight increases with distance + matrix value
                    if (newCost < dist[newX][newY]) {
                        dist[newX][newY] = newCost;
                        prev[newX][newY] = current;
                        pq.add(new Node(newX, newY, newCost));
                    }
                }
            }
        }
           
        return Collections.emptyList(); // If the end node is not reachable
    }

   public  List<int[]> constructPath(Node[][] prev, int[] end) {
        List<int[]> path = new ArrayList<>();
        for (Node at = new Node(end[0], end[1], 0); at != null; at = prev[at.x][at.y]) {
            path.add(new int[]{at.x, at.y});
        }
        Collections.reverse(path);
        return path;
    }
    
}

    

