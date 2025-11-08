/*************************************************************************
*  A directed graph implemented using adjacency lists.
*
*************************************************************************/

import java.util.*;
import java.io.*;

public class AirlineSystem {
  private String [] cityNames = new String[20]; //cityNames is nodes
  private Digraph G;
  /**
  * Test client.
  */
  public static void main(String[] args) throws IOException {
    AirlineSystem airline = new AirlineSystem();
    airline.readGraph(); //reads information of graph, builds adjacency list
    airline.printGraph(); //prints information to output file, these are the nighbors
  }


  public void readGraph() throws IOException {
    Scanner inScan = new Scanner(System.in);
    System.out.println("Please enter graph filename:");
    String fileName = inScan.nextLine();
    Scanner fileScan = new Scanner(new FileInputStream(fileName));
    //TODO: Complete this method to read the graph from the input file
    //      (e.g., data1.txt)

    int n = fileScan.nextInt();

    G = new Digraph(n);
    String nothing = fileScan.nextLine();

    for(int i = 0; i < G.v; i++) {
      cityNames[i] = fileScan.nextLine();
    }

    int v;
    int w;

    while(fileScan.hasNextInt()) {
      v = fileScan.nextInt();
      w = fileScan.nextInt();

      v--;
      w--;

      DirectedEdge e = new DirectedEdge(v, w);
      G.addEdge(e);
      //DirectedEdge e = DirectedEdge(G.adj[v], G.adj[w]);
    }

    fileScan.close();
  }

  /*Digraph, directed graph, y->x (y,x) From vertex y to vertex x
  * Adjacency lists. Array that points to linked list per array location
  * Array length = 9. Each node is directed edge. Linked list is neighbors. Array is nodes.
  * Null if no neighbors.
  *
  * 9 vertices followed by list of vertices. CityNames length = 9. 0-8. Each line map to one index.
  * DECREASE number by one to determine array position
  * Node 0 points to 1. 0 points to 3. 0 points to 4. 0 points to 5. ... etc.
  *
  * PRINT GRAPH, iterate array, for each element iterate the linked list.
  *
  *
  *
  * */

  public void printGraph() throws IOException{

    StringBuilder content = new StringBuilder();
    BufferedWriter writer = new BufferedWriter(new FileWriter("output3.txt"));

    int i = 0;

    while (i < G.v) {

      content.append(cityNames[i]);
      content.append(":");

      for (DirectedEdge e : G.adj(i)) {
        content.append(" ");
        String destination = cityNames[e.w];
        content.append(destination);
        content.append(" ");
      }

      content.append("\n");
      i++;
    }

    writer.append(content);
    writer.close();

    BufferedReader br = new BufferedReader(new FileReader("output3.txt"));
    String line;
    while ((line = br.readLine()) != null) {
      System.out.println(line);
    }

    //TODO: Complete this method to print the graph as in the expected output
    //      files (e.g., output1.txt)

  }

  /**
  *  The <tt>Digraph</tt> class represents an directed graph of vertices
  *  named 0 through v-1. It supports the following operations: add an edge to
  *  the graph, iterate over all of edges leaving a vertex.Self-loops are
  *  permitted.
  */
  private class Digraph {
    private final int v; //number of vertices
    private int e; //number of edges
    private LinkedList<DirectedEdge>[] adj; //adjacency list

    /**
    * Create an empty digraph with v vertices.
    */
    public Digraph(int v) { //builds empty digraph with v vertices
      if (v < 0) throw new RuntimeException("Number of vertices must be nonnegative");
      this.v = v;
      this.e = 0; //no edges in empty digraph
      @SuppressWarnings("unchecked") //suppress due to initialization with raw type converted to generic
      LinkedList<DirectedEdge>[] temp =
      (LinkedList<DirectedEdge>[]) new LinkedList[v]; //no type
      adj = temp; //suppress only works when we declare array
      for (int i = 0; i < v; i++) //iterates vertex
      adj[i] = new LinkedList<DirectedEdge>(); //creates empty linked list at each vertex
    }

    /**
    * Add the edge e to this digraph.
    */
    public void addEdge(DirectedEdge edge) {
      int from = edge.from(); //gets from vertex
      adj[from].add(edge); //adds edge
      e++; //increases number of edges
    }


    /**
    * Return the edges leaving vertex v as an Iterable.
    * To iterate over the edges leaving vertex v, use foreach notation:
    * <tt>for (DirectedEdge e : graph.adj(v))</tt>.
    */
    public Iterable<DirectedEdge> adj(int v) {
      return adj[v];
    } //use in readGraph. for-each loop for each directed graph in the linked list.
  }

  /**
  *  The <tt>DirectedEdge</tt> class represents an edge in an directed graph.
  */

  private class DirectedEdge {
    private final int v;
    private final int w;
    /**
    * Create a directed edge from v to w with given weight.
    */
    public DirectedEdge(int v, int w) { //v->w
      this.v = v;
      this.w = w;
    }

    public int from(){
      return v;
    } //returns from

    public int to(){
      return w;
    } //returns to
  }
}
