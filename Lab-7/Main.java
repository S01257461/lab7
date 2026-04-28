class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (buildings) based on the campus map
          String[] vertices = {
            "Liberal Arts", //(vertex 0)
            "Student Services",   //(vertex 1)
            "Health Careers & Sciences", //(vertex 2)
            "Health Technologies Center", //(vertex 3)
            "Recreation Center", //(vertex 4)
            "Technology Learning Center", //(vertex 5)
            "Business & Technology", //(vertex 6)
            "Theatre", //(vertex 7)
          };


    // 2-Define Edges
          int[][] Edges = {
            {0, 1}, {0, 7},
            {1, 0}, {1, 2}, {1, 4},{1, 5},{1, 6},
            {2, 1}, {2, 3}, {2, 4}, 
            {3, 2},
            {4, 1}, {4, 2},
            {5, 1}, 
            {6, 5}, {6, 7}, 
            {7, 0}, {7, 6}
          };
    // 3. Create the graph (name "graph") using the vertices and edges
          Graph<String> graph = new UnweightedGraph<>(vertices, Edges);

    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building
          UnweightedGraph<String>.SearchTree dfs = graph.dfs(6);

    // 5. Retrieve and print the search order of the DFS traversal
          java.util.List<Integer> searchOrder = dfs.getSearchOrder();
          System.out.println("DFS Search Order: ");
          for (int i : searchOrder){
            System.out.print(vertices[i]+" ");
          
          }
          System.out.println();

    // 6. Print the parent-child relationships for each vertex during the DFS traversal
          dfs.printTree();

    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
          System.out.println("\nPaths from Business & Technology to: ");
          dfs.printPath(3);
          dfs.printPath(1);
          dfs.printPath(4);

     // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)
          dfs.printTree();
    
  }
}
