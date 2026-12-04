import edu.princeton.cs.algs4.*;

public class getTheWords{
    public static void main(String[] args){
        int wordCount = 0;
        
        while(!StdIn.isEmpty()){
            String word = StdIn.readString();
            wordCount++;
        }
        
        System.out.println(wordCount);
    }
}