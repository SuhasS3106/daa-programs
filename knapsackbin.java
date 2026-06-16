import java.util.*; 

class knapsackbin{ 

    static int max(int a, int b) { return (a > b) ? a : b; } 

    static int knapSackRec(int W, int wt[], int val[], int n, int[][] dp) 
    { 
        if (n == 0 || W == 0) 
            return 0; 

        if (dp[n][W] != -1) 
            return dp[n][W]; 

        if (wt[n - 1] > W) 

            return dp[n][W]= knapSackRec(W, wt, val, n - 1, dp); 

        else

            return dp[n][W] = max(
                (val[n - 1] + knapSackRec(W - wt[n - 1], wt, val, n - 1, dp)), 
                knapSackRec(W, wt, val, n - 1, dp)
            ); 
    } 

    static int knapSack(int W, int wt[], int val[], int N) 
    { 
        int dp[][] = new int[N + 1][W + 1]; 

        for (int i = 0; i < N + 1; i++) 
            for (int j = 0; j < W + 1; j++) 
                dp[i][j] = -1; 

        return knapSackRec(W, wt, val, N, dp); 
    } 

    public static void main(String[] args) 
    { 
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the number of items");
        int n=sc.nextInt();
        
        System.out.println("Enter the profits");
        int profit[] = new int[n]; 
        for (int i=0;i<n;i++) profit[i]=sc.nextInt();
        
        System.out.println("Enter the weights");
        int weight[] = new int[n]; 
        for (int i=0;i<n;i++) weight[i]=sc.nextInt();

        System.out.println("Enter the max capacity");
        int W = sc.nextInt();  

        System.out.println(knapSack(W, weight, profit, n)); 
        sc.close();
    } 
} 
/*
main func
    accept inputs 
    call knapsack func(with those outputs)
    knap
        create new matrix
        make new matrix fully -1
        call knap recursive function
        knaprec
            base case 1: return 0 if cell is empty
            base case 2: return cell if it is not -1 
            if last item's weight is greater than capacity, 
                call function with previous element
            else
                make the cell max of 
                    previous element's profit+ same function called with capacity reduced by previous elements weight
                    or
                    same function called for previous element
        matrix automatically gets modified 
    max element is automatically returned
*/
