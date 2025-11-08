
// 1) It works with test program Assig4A.java
// 2) You can use it in your War program

import java.io.*;
import java.util.*;
public class MultiDS<T> implements PrimQ<T>, Reorder
{
    private T [] theData;

    private Random R;

    private int numItems;
    private int size;

    public MultiDS(int sz)
    {
        theData = (T []) new Object[sz];  // Note how this is created
        R = new Random();

        size = sz;

        numItems = 0;

    }

    public boolean addItem(T item) {

        numItems++;

        if (numItems == size)
        {
            T[] newArray = (T[]) new Object[size*100];

            for (int i=0; i<size; i++)
            {
                newArray[i] = theData[i];
            }

            theData = newArray;

        }

        theData[numItems-1] = item;

        return true;
    }

    public T removeItem() {

            if (numItems == 0) { return null; }

            T item = theData[0];
            theData[0] = null;

            numItems--;

            for (int i=0;i<numItems;i++)
            {
                theData[i] = theData[i+1];
            }

            return  item;
        }


    public boolean full() {

        if (numItems == size) {return true;}
        else {return false;}

    }


    public boolean empty() {

        if (numItems == 0) {return true;}
        else {return false;}

    }


    public int size() {
        return numItems;
    }


    public void clear() {

        for(int i=0;i<numItems;i++)
        { theData[i]=null; }

        numItems = 0;
    }

    public void reverse() {

        T [] newtheData = (T []) new Object[size];

        int placeHolder = numItems;

        for (int i = 0; i < numItems; i++) {
            theData[numItems - 1] = newtheData[i];
            numItems=-1;
        }

        numItems = placeHolder;

        theData = newtheData;

    }

    public void shiftRight() {

        T last = theData [numItems -1 ];

        for (int i = 0; i < numItems; i++) {
            theData[i + 1] = theData[i];
        }

        theData [0] = last;
    }

    public void shiftLeft() {
        T first = theData [0] ;

        for (int i = 0; i < numItems; i++) {
            theData[i] = theData[i + 1];
        }

        theData [numItems - 1] = first;

    }


    public void shuffle() {

            for (int i = 0; i < numItems; i++) {

                int change = R.nextInt(numItems - i);
                swap(theData, i, change);

            }

    }

    private void swap(T[] theData, int i, int change) {

        T con = theData [i];
        theData[i] = theData[change];
        theData[change] = con;

    }
}