import java.util.List;
import java.util.ArrayList;

public class subset {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int n = arr.length; // Length of the array which is 3 right now 
        int totalSubsets = 1 << n; // 2^n subsets it is it is 8 
        List<List<Integer>> subsets = new ArrayList<>(); // save the list into another to make the list of list
        // loop from the 0 to no of subsets 
        for(int num =0;num<totalSubsets; num++) {
            List<Integer> subset = new ArrayList<>();// for to create a new subset to save the single list
            for(int i = 0; i < n; i++) {// it is for to check the bit of number in the array if it is 3 length then it have 3 bit 
                if((num & (1 << i)) != 0) { // check if the ith bit is set in number 1ANDnum == 1 then ther is a
                    subset.add(arr[i]);
                }
                subsets.add(subset);
            }
        }   
        System.out.println("Subsets: " + subsets);
    }
}
