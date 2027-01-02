class Solution {

    public void find(List<List<Integer>> ans, List<Integer> curele, int[] candidate, int target, int cursum, int index){


        if(cursum==target){

            ans.add(new ArrayList<>(curele));
            return;
        }

        HashSet<Integer> set = new HashSet<>();

        for(int i=index; i<candidate.length; i++){

            // if(i > index && candidate[i] == candidate[i-1]) continue;

            if(set.contains(candidate[i])) continue;

            set.add(candidate[i]);

            if(cursum + candidate[i] > target) break;

            cursum+=candidate[i];
            curele.add(candidate[i]);
            find(ans, curele, candidate, target, cursum, i+1);
            curele.remove(curele.size()-1);
            cursum-=candidate[i];

        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        List<List<Integer>> ans=new ArrayList<>();

        List<Integer> curele=new ArrayList<>();
        Arrays.sort(candidates);

        find(ans, curele, candidates, target, 0, 0);

        return ans;



        
    }
}