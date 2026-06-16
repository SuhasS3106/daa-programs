import java.util.*;
public class nqueens{
    static void printSolution(int board[][],int N)
    {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) System.out.print(" " + board[i][j]+ " ");
            System.out.println();
        }
    }
    static boolean isSafe(int board[][], int row, int col,int N)
    {
        int i, j;
        for (i = 0; i < col; i++) if (board[row][i] == 1) return false;
        for (i = row, j = col; i >= 0 && j >= 0; i--, j--) if (board[i][j] == 1) return false;
        for (i = row, j = col; j >= 0 && i < N; i++, j--) if (board[i][j] == 1) return false;
        return true;
    }
    static boolean solveNQUtil(int board[][], int col,int N)
    {
        if (col >= N)
            return true;

        for (int i = 0; i < N; i++) {
            if (isSafe(board, i, col,N)) {
                board[i][col] = 1;

                if (solveNQUtil(board, col + 1,N) == true)
                    return true;
                board[i][col] = 0; // BACKTRACK
            }
        }
        return false;
    }
    static boolean solveNQ(int[][] board, int n)
    {
        if (solveNQUtil(board, 0,n) == false) {
            System.out.print("Solution does not exist");
            return false;
        }
        printSolution(board,n);
        return true;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of N");
        int N=sc.nextInt();
        int board[][]=new int[N][N];
        for(int i=0;i<N;i++)for(int j=0;j<N;j++)board[i][j]=0;
        solveNQ(board,N);
    }
}
/*
main func
    accept N value
    make an NxN board of 0s
    call solve func (board,N)
        if solve recursive function=False print no solution
        else print the board
        
        solve recursive function(board,col,N)
            base case: if col >= N return true
            go row by row,
                if the cell is safe 
                    then make it 1
                    check recursively if the next column has safe points
                        if so return true
                    else make the  cell 0 
            return false cuz this means no solution possible

        safe function(board,col,row,N)
            check the row to the left
            check the upper left diagonal
            check the lower left diagonal
            return true if all are safe
            else return false.
*/