package Backtracking;

import java.util.ArrayList;

public class permutation {
    // for serial numbers to count total outcomes
    public static int srno = 1;
    public static void main(String[] args) {
         // 1. Set up your starting pool of numbers [1, 2, 3]
        ArrayList<Integer> remaining =new ArrayList<>();
        for(int i=1;i<=3;i++){
            remaining.add(i);
        }
        // an emptyList 
        ArrayList<Integer> currPerm =new ArrayList<>();
        System.out.println("All permutations for the arrays are :");
        printPermutations(remaining,currPerm);
    }
    public static void printPermutations(ArrayList<Integer> remaining,ArrayList<Integer> currPerm){
        if(remaining.size()==0){
            System.out.println("("+srno+") "+currPerm);
            srno++;
            return;
        }
        for(int i=0;i<remaining.size();i++){
            int currNum=remaining.get(i); //storing the value at idx =i in some intger currNum
            // new set excluding the current num
            ArrayList<Integer> newRemaining = new ArrayList<>(remaining);
            newRemaining.remove(i);
            // newPerm set
            ArrayList<Integer> newPerm = new ArrayList<>(currPerm);
            newPerm.add(currNum);

            // #step of recurrsion
            printPermutations(newRemaining, newPerm);
        }
    }
}
