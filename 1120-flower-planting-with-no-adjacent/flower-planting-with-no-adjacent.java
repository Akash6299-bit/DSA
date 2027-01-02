class Solution {

   public void find(ArrayList<ArrayList<Integer>> adj,
                 boolean[] visitedd,
                 int[] ans,
                 int curindex){

    visitedd[curindex] = true;

    boolean[] used = new boolean[5];

    for(int i = 0; i < adj.get(curindex).size(); i++){

        int nebo = adj.get(curindex).get(i);

        if(ans[nebo] != 0){
            used[ans[nebo]] = true;
        }
    }

    for(int j = 1; j <= 4; j++){

        if(!used[j]){
            ans[curindex] = j;
            break;
        }
    }

    for(int i = 0; i < adj.get(curindex).size(); i++){

        int nebo = adj.get(curindex).get(i);

        if(!visitedd[nebo]){
            find(adj, visitedd, ans, nebo);
        }
    }
}

public int[] gardenNoAdj(int n, int[][] paths) {

    ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

    for(int i = 0; i < n; i++){
        adj.add(new ArrayList<>());
    }

    for(int i = 0; i < paths.length; i++){

        int start = paths[i][0] - 1;
        int end = paths[i][1] - 1;

        adj.get(start).add(end);
        adj.get(end).add(start);
    }

    int[] ans = new int[n];
    boolean[] visited = new boolean[n];

    for(int i = 0; i < n; i++){

        if(!visited[i]){
            find(adj, visited, ans, i);
        }
    }

    return ans;
}
//     public int[] gardenNoAdj(int n, int[][] paths) {
        

//         ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

//         for(int i=0; i<=n; i++){
//             adj.add(new ArrayList<>());
//         }

//         for(int i=0;i< paths.length; i++){
//             int start=paths[i][0];
//             int end=paths[i][1];

//             adj.get(start).add(end);
//             adj.get(end).add(start);
//         }

//         int[] ans=new int[n];


//         for(int i=1; i<=n; i++){

        
// // int [] visited=new int[n+1];

//         if(visited[i]) continue;
        

//         find( adj, visited, ans, 1, -1);
//         }
//         return ans;
//     }
}