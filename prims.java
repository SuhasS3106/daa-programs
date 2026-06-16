import java.util.*;

class prims {

    static void spanningTree(int V, ArrayList<ArrayList<int[]>> adj) {

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        boolean[] visited = new boolean[V];
        int res = 0;
        // {weight, vertex, parent}
        pq.add(new int[]{0, 0, -1});

        System.out.println("\nEdges in MST:");

        while (!pq.isEmpty()) {

            int[] p = pq.poll();

            int wt = p[0];
            int u = p[1];
            int parent = p[2];

            if (visited[u]) continue;

            res += wt;
            visited[u] = true;

            if (parent != -1)
                System.out.println(parent + " - " + u + " (cost = " + wt + ")");

            for (int[] v : adj.get(u)) 
                if (!visited[v[0]]) 
                    pq.add(new int[]{v[1], v[0], u});
                
        }
        System.out.println("\nTotal Cost = " + res);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int V = sc.nextInt();

        System.out.print("Enter number of edges: ");
        int E = sc.nextInt();

        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        System.out.println("Enter source destination weight:");

        for (int i = 0; i < E; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();
            int wt = sc.nextInt();

            adj.get(u).add(new int[]{v, wt});
            adj.get(v).add(new int[]{u, wt});
        }
        spanningTree(V, adj);
    }
}
/*
main funciton
    accept number of vertices and edges v and e
    adjecency list as list of list of ints 
    add empty list to the adjecency list v number of times

    accept source destination and weight e times
        add the edge as an edge to both the source and destination list in the adj list
    
    pass the adjecency list and number of verticies into spanning tree
    spanningTree(V,adj)
        priority queue of interger arrays comparing the 1st elements
        boolean visited array for all the verticies
        make sum as 0
        
        add {0,0,-1} to the pq
        


*/