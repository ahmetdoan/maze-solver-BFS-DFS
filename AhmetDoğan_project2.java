package projeZamani;
/*	PROJECT2
 * Ahmet Doğan 220504026
 * Purpose: Maze solution with BFS algorithm and queue data structure.
 * find() functions are finding the two hole on the maze by searching the out wall of the maze.
 * readMaze() function is reading the maze from maze.txt file.(It should be adjust according to your file path.)
 * MyQueue and Node classes are for queue implementation.
 * bfsSolve() is finding the shortest path and returning the reverse step list.  
 * OUTPUT
 * (0,1) (1,1) (2,1) (3,1) (3,2) (3,3) (3,4) (4,4) (5,4) (5,5) (5,6) (6,6) (7,6) (7,5) (7,4) (7,3) (8,3) (9,3) (9,4) (9,5) (9,6) (9,7) (9,8) (9,9) (9,10) (8,10) (7,10) (7,11) (7,12) (7,13) (8,13) (9,13) (10,13) (11,13) (12,13) (13,13) (14,13)
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AhmetDoğan_project2 {
	// function to find the entrance and exit
	public static int[] findEntrance(int[][] maze) {
	    for (int i = 0; i < maze.length; i++) {
	        for (int j = 0; j < maze[i].length; j++) {
	     
	            if ((i == 0 || i == maze.length - 1 || j == 0 || j == maze[i].length - 1)
	                    && maze[i][j] == 0) {
	                return new int[]{i, j};
	            }
	        }
	    }
	    return null;
	}

	public static int[] findExit(int[][] maze, int[] entrance) {
	    for (int i = 0; i < maze.length; i++) {
	        for (int j = 0; j < maze[i].length; j++) {

	            if ((i == 0 || i == maze.length - 1 || j == 0 || j == maze[i].length - 1)
	                    && maze[i][j] == 0 && !(i == entrance[0] && j == entrance[1])) {
	                return new int[]{i, j};
	            }
	        }
	    }
	    return null;
	}
	// function to read the maze from .txt file
	public static int[][] readMaze(String filePath) {
        List<int[]> mazeList = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                int[] row;
                if (line.contains(" ")) {
                    String[] parts = line.split("\\s+");
                    row = new int[parts.length];
                    for (int i = 0; i < parts.length; i++) {
                        row[i] = Integer.parseInt(parts[i]);
                    }
                } else {
                    row = new int[line.length()];
                    for (int i = 0; i < line.length(); i++) {
                        row[i] = Character.getNumericValue(line.charAt(i));
                    }
                }
                mazeList.add(row);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return new int[0][0];
        }

        int[][] maze = new int[mazeList.size()][];
        for (int i = 0; i < mazeList.size(); i++) {
            maze[i] = mazeList.get(i);
        }
        return maze;
    }
	//Queue implementation
	static class Node {
        int x, y;
        Node parent;
        Node(int x, int y, Node parent) {
            this.x = x;
            this.y = y;
            this.parent = parent;
        }
    }
    // Custom Queue
    static class MyQueue {
        private static class MyNode {
            Node data;
            MyNode next;
            MyNode(Node data) { 
            	this.data = data; 
            }
        }

        private MyNode front, rear;

        public boolean isEmpty() { return front == null; }

        public void enqueue(Node n) {
            MyNode qn = new MyNode(n);
            if (rear == null) {
                front = rear = qn;
            } else {
                rear.next = qn;
                rear = qn;
            }
        }
        public Node dequeue() {
            if (front == null) return null;
            Node data = front.data;
            front = front.next;
            if (front == null) rear = null;
            return data;
        }
    }
    // BFS
    public static List<int[]> bfsSolve(int[][] maze, int[] start, int[] exit) {
 
        boolean[][] visited = new boolean[maze.length][maze[0].length];
        MyQueue queue = new MyQueue();
        // up down right left
        int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        // start from start
        queue.enqueue(new Node(start[0], start[1], null));
        visited[start[0]][start[1]] = true;

        while (!queue.isEmpty()) {
            Node current = queue.dequeue();
            // are we there yet?
            if (current.x == exit[0] && current.y == exit[1]) {
                return path(current);
            }
            for (int[] d : directions) {
                int nx = current.x + d[0];
                int ny = current.y + d[1];

                if (nx >= 0 && ny >= 0 && nx < maze.length && ny < maze[0].length &&
                    maze[nx][ny] == 0 && !visited[nx][ny]) {

                    visited[nx][ny] = true;
                    Node next = new Node(nx, ny, current);
                    queue.enqueue(next);
                }
            }
        }
        System.out.println("No path found");
        return null;
    }

    public static List<int[]> path(Node end) {
        List<int[]> path = new ArrayList<>();
        for (Node n = end; n != null; n = n.parent) {
            path.add(new int[]{n.x, n.y});
        }
        return path;
    } 
	public static void main(String[] args) {
		// create solution list
		List<int[]> solutionPath = new ArrayList<>();
		// reading and storing the maze 
		int[][] maze =readMaze("maze.txt");//maze.txt path should be adjusted!
	
		// print the maze
		for (int i = 0; i < maze.length; i++) {
		    for (int j = 0; j < maze[i].length; j++) {
		        System.out.print(maze[i][j] + " ");
		    }
		    System.out.println();
		}
		// find entrance and exit(if exists)
		int[] entrance=findEntrance(maze);
		int[] exit=findExit(maze,entrance);
		
		// Run the BFS function	
		solutionPath=bfsSolve(maze,entrance,exit);
		
		// manual reverse
		for (int i = 0; i < solutionPath.size() / 2; i++) {
		    int[] temp = solutionPath.get(i);
		    solutionPath.set(i, solutionPath.get(solutionPath.size() - 1 - i));
		    solutionPath.set(solutionPath.size() - 1 - i, temp);
		}
		// printed
		for (int[] arr : solutionPath) {
		    System.out.print("("+arr[0]+","+arr[1]+") ");
		}
	}}