import java.util.*;
import java.io.*;
import java.lang.Object;
import java.util.ArrayList;

public class AutoComplete{

  //TO-DO: Add instance variable: you should have at least the tree root
  private static final char SENTINEL = '^';
  private DLBNode root;
  DLBNode search;
  int position = 0;

  public AutoComplete(String dictFile) throws java.io.IOException {
    root = new DLBNode(null,0);//TO-DO Initialize the instance variables
    Scanner fileScan = new Scanner(new FileInputStream(dictFile));
    while(fileScan.hasNextLine()){
      StringBuilder word = new StringBuilder(fileScan.nextLine());
      search = root;
      add(word);//TO-DO call the public add method or the private helper method if you have one
    }
    fileScan.close();
  }

  /**
   * Part 1: add, increment score, and get score
   */

  //add word to the tree
  public void add(StringBuilder word){

    word.append(SENTINEL);

    while (word.charAt(position) != SENTINEL ) { //while word is valid
      if (word.charAt(position) == search.data) { //if letter equals letter
          position = +1; //next position for next iteration
          search = search.child;
          add(word); //
          /*TODO: Recurse on the child node*/;
      } else {
        search = search.sibling; //moves to next sibling to check
        while (search.data != null) { //while not NULL
          if (word.charAt(position) == search.data) {
            position += 1;
            search = search.child;
            add(word);
            break;
          } //if true insert here
          search = search.sibling; //moves over
        }
        if (search.data == null) {
          search = new DLBNode(word.charAt(position), 0);
          search = search.child;
          position += 1;
          add(word);
        } //if NULL or matches with sibling it will insert at search position
        /*TODO: Recurse on the sibling node*/;
      }
      position += 1; //moves to next letter
    }

    notifyWordSelected(word); //SENTINEL SCORE incremented per word
    search.child = new DLBNode(SENTINEL, getScore(word));
    search = search.child;
    search.data = SENTINEL;

    //attached new tree to root
    position = 0;
    //TO-DO Implement this method
  }

  //increment the score of word
  public void notifyWordSelected(StringBuilder word){     //TO-DO Implement this method

      int size = word.length();

    DLBNode incrementHere = getNode(root, word.toString(), size);

    incrementHere.score = incrementHere.score + 1;
  }
  
  //get the score of word
  public int getScore(StringBuilder word){    //TO-DO Implement this method

    DLBNode returnHere = getNode(root, word.toString(), word.length());

    return returnHere.score;
  }
 
  /**
   * Part 2: retrieve word suggestions in sorted order.
   */
  
  //retrieve a sorted list of autocomplete words for word. The list should be sorted in descending order based on score.
  public ArrayList<Suggestion> retrieveWords(StringBuilder word){ //TO-DO Implement this method

    DLBNode current = getNode(root, word.toString(), word.length());
    DLBNode sibling = current;

    ArrayList<Suggestion> scoreList = new ArrayList<Suggestion>();


    if(root == null) { return scoreList; }

    while(sibling != null) {
      current = sibling;
      if (current.data == SENTINEL) {
          Suggestion x = new Suggestion(word, current.score);
          scoreList.add(x);
      }
      else {
        while (current.data != null) {
          if (current.data == SENTINEL) {
              Suggestion x = new Suggestion(word, current.score);
              scoreList.add(x);
          }
          current = current.child;
        }
      }
      sibling = current.sibling;
    }

    return scoreList;
  }

  /**
   * Helper methods for debugging.
   */

  //Print the subtree after the start string
  public void printTree(String start){
    System.out.println("==================== START: DLB Tree Starting from "+ start + " ====================");
    DLBNode startNode = getNode(root, start, 0);
    if(startNode != null){
      printTree(startNode.child, 0);
    }
    System.out.println("==================== END: DLB Tree Starting from "+ start + " ====================");
  }

  //A helper method for printing the tree
  private void printTree(DLBNode node, int depth){
    if(node != null){
      for(int i=0; i<depth; i++){
        System.out.print(" ");
      }
      System.out.print(node.data);
      if(node.isWord){
        System.out.print(" *");
      }
        System.out.println(" (" + node.score + ")");
      printTree(node.child, depth+1);
      printTree(node.sibling, depth);
    }
  }

  //return a pointer to the node at the end of the start string. Called from printTree.
  private DLBNode getNode(DLBNode node, String start, int index){
    DLBNode result = node;
    if(node != null){
      if((index < start.length()-1) && (node.data.equals(start.charAt(index)))) {
          result = getNode(node.child, start, index+1);
      } else if((index == start.length()-1) && (node.data.equals(start.charAt(index)))) {
          result = node;
      } else {
          result = getNode(node.sibling, start, index);
      }
    }
    return result;
  }


  //A helper class to hold suggestions. Each suggestion is a (word, score) pair. 
  //This class should be Comparable to itself.
  public class Suggestion<T> implements Comparable<Suggestion<T>>  {
    public Suggestion<T> suggestion;
    public StringBuilder word;
    public int score;

    public Suggestion(StringBuilder word, int score){
        this.word = word;
        this.score = score;
    }
  }


    //TO-DO Fill in the fields and methods for this class. Make sure to have them public as they will be accessed from the test program A2Test.java.

  //The node class.
  private class DLBNode{
    private Character data;
    private int score;
    private boolean isWord;
    private DLBNode sibling;
    private DLBNode child;

    private DLBNode(Character data, int score){
        this.data = data;
        this.score = score;
        isWord = false;
        sibling = child = null;
    }
  }
}
