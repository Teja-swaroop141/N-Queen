package com.RecurrssionConcepts;

import static java.lang.Math.min;

public class Nqueen {

    public static void main(String[] args) {
        int n=4;
        boolean[][] board=new boolean[n][n];
        System.out.println(queen(board,0));

    }


    static int queen(boolean[][] board,int row){
        if(row==board.length){
            display(board);
            return 1;
        }
        int count=0;
        for (int col = 0; col <board[0].length ; col++) {
          
            if(issafe(board,row,col)){
                board[row][col]=true;
                count+=queen(board,row+1);
                board[row][col]=false;

            }

        }
        return count;
    }

    private static boolean issafe(boolean[][] board, int row, int col) {

      for (int i=0;i<=row;i++){
            if(board[row-i][col]){
                return false;
            } 
        }

      for(int i=1 ;i<=min(row,col);i++){
            if(board[row-i][col-i]){
                return false;
            }
        }

      for(int i=1 ;i<=min(row,board.length-1-col);i++){
            if(board[row-i][col+i]){
                return false;
            }
        }

        return true;
    }

    static void display(boolean[][] board){
        for(boolean[] row:board){
            for(boolean i :row){
                if(i){
                    System.out.print("Q ");
                }
                else{
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
}
