/*************************************************************************
 *  Compilation:  javac LZWmod.java
 *  Execution:    java LZWmod - < input.txt   (compress)
 *  Execution:    java LZWmod + < input.txt   (expand)
 *  Dependencies: BinaryStdIn.java BinaryStdOut.java
 *
 *  Compress or expand binary input from standard input using LZW.
 *
 *
 *************************************************************************/

//input_2.txt .. diff.
// java LZWmod - n< code.txt > tmp2.lzw
// java LZWmod + < tmp.lzw > input2.txt
public class LZWmod {
    private static final int R = 256;        // number of input chars ASCII
    private static int L;       // number of codewords = 2^W
    private static int W;         // codeword width

    public static void compress(char reset) {
        //TODO: Modify TSTmod so that the key is a DONE
        //StringBuilder instead of String
        W = 9;
        TSTmod<Integer> st = new TSTmod<Integer>();
        for (int i = 0; i < R; i++)
            st.put(new StringBuilder("" + (char) i), i);
        int code = R+1;  // R is codeword for EOF

        boolean canReset = false; //writies flag for expansion
        if ((reset == 'r')) {
            BinaryStdOut.write(1, 1);
            canReset = true;
        } else if ((reset == 'n')){BinaryStdOut.write(0, 1);}


        //initialize the current string
        StringBuilder current = new StringBuilder();
        //read and append the first char
        char c = BinaryStdIn.readChar();
        current.append(c);
        Integer codeword = st.get(current);
        while (!BinaryStdIn.isEmpty()) {
            codeword = st.get(current);
            //TODO: read and append the next char to current read next character and append to current s = s + ch
            //char next = BinaryStdIn.readChar();
            //current.append(next);

            c = BinaryStdIn.readChar();
            current.append(c);

            if(!st.contains(current)){
                BinaryStdOut.write(codeword, W);

                if ((code == sizeofL()) & (W < 16)) { //if codebook is full and width is less than max increase width otherwise no increase to width for no reset
                    W++;
                } else if ((reset == 'r') & (code == sizeofL())) { //if codebook is full and reset, create new codebook
                    W = 9;
                    TSTmod<Integer> tempSt = new TSTmod<Integer>();
                    for (int i = 0; i < R; i++) {
                        tempSt.put(new StringBuilder("" + (char) i), i);
                    }
                    st = tempSt;
                    code = R + 1;  // R is codeword for EOF
                }


                if (code < sizeofL())    // Add to symbol table if not full//output encoded, add new entry, reset s 145
                    st.put(current, code++);
                current = new StringBuilder();
                current.append(c);
                //current = current.delete(0, current.length());
                //current.append(c);
                //TODO: reset current //return to first character only when matching, if can't find longest prefix, reset to first
                //
            }
        }

        //TODO: Write the codeword of whatever remains
        //in current
        codeword = st.get(current);
        BinaryStdOut.write(codeword, W);
        BinaryStdOut.write(R, W); //Write EOF

        BinaryStdOut.close();
    }


    public static void expand() {
        W = 9;
        String[] st = new String[sizeofL()];
        int i; // next available codeword value
        // initialize symbol table with all 1-character strings
        for (i = 0; i < R; i++) {
            st[i] = "" + (char) i; }
        st[i++] = "";
        int codeword = R + 1;// (unused) lookahead for EOF


        int resetDelimiter = BinaryStdIn.readInt(1); //reads flag to determine whether reset was used
        Boolean reset = false;
        if (resetDelimiter == 1) {reset = true; }
        else if (resetDelimiter == 0){reset = false;}

        int code = BinaryStdIn.readInt(W);
        if (code == R) return;
        String val = st[code];


        while (!BinaryStdIn.isEmpty()) {
            BinaryStdOut.write(val);

            if ((codeword == sizeofL()) & (W < 16)) {//if codebook gets full and no reset increase width
                W++;
               String[] tempSt = new String[sizeofL()];
                for (i = 0; i < st.length; i++) {
                    tempSt[i] = st[i];
                }
                st = tempSt;
            } else if ((reset & (codeword == sizeofL()))) { //if reset and codebook is full reset
                W = 9;
                String[] tempSt = new String[sizeofL()];
                for (i = 0; i < R; i++) {
                    tempSt[i] = "" + (char) i;
            }
                tempSt[i++] = "";
                st = tempSt;
                codeword = R+1;  // R is codeword for EOF
            }

            code = BinaryStdIn.readInt(W);
            if (code == R) break;
            String s = st[code];
            if (code == codeword) s = val + val.charAt(0);   // special case hack
            if (codeword < sizeofL()) st[codeword++] = val + s.charAt(0);
            val = s;

        }
        BinaryStdOut.close();
    }



    public static void main(String[] args) {

        if (args[0].equals("-")) {
            char reset = args[1].charAt(0);
            char testr = 'r'; //reads in reset flag
            char testn = 'n'; //reads in no reset flag
            if ((reset == testr) || ((reset == testn))) {
                compress(reset);
            } else throw new RuntimeException("Illegal command line argument");
        }
        else if (args[0].equals("+")) {
            expand();
        }
        else throw new RuntimeException("Illegal command line argument");
    }

    public static int sizeofL() {
        int base = 2;
        int power = W;
        L = (int) Math.pow(base, power);
        return L;
    }

}
