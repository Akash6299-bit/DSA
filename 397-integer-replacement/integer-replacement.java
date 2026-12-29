class Solution {
    

    // int stepa=Integer.MAX_VALUE;
    public int find(long n, HashMap<Long, Integer> map){
    
    if(n==1) {


        // stepa=Math.min(stepa, step);
        return 0;
    }

    

    if(map.containsKey(n)) return map.get(n);

    long ans=Integer.MAX_VALUE;
    // int right=Integer.MAX_VALUE;

if(n%2==0){

    
    ans=1+ find(n/2,  map);
}

else{
    

     int left=1+ find(n-1, map);
     int right= 1+find(n+1,  map);

     ans=(long)Math.min(left, right);
}

map.put(n, (int)ans);
return (int)map.get(n);



    }
    public int integerReplacement(int n) {
        // stepa=Integer.MAX_VALUE;
       HashMap<Long, Integer> map=new HashMap<>();

        

        return find((long)n, map);



        // return stepa;


    }
}