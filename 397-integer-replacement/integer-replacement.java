class Solution {
    

    int stepa=Integer.MAX_VALUE;
    public void find(long n, int step){
    
    if(n==1) {


        stepa=Math.min(stepa, step);
        return;
    }

if(n%2==0){

    step++;
    find(n/2, step);
}

else{
    step++;

    find(n-1,step);
    find(n+1, step);
}

    }
    public int integerReplacement(long n) {
        stepa=Integer.MAX_VALUE;

        find(n, 0);

        return stepa;


    }
}