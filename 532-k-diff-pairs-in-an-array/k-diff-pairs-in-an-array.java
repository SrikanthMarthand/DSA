class Solution {
    public int findPairs(int[] nums, int k) {
        HashSet<Integer> hs=new HashSet<>();
        HashSet<Integer> hs1=new HashSet<>();
        int count=0;
        if(k==0){
            for(int e : nums){
                if(hs.contains(e)){
                    hs1.add(e);
                }
               hs.add(e);
         } 
         return hs1.size();
        }

        for(int e : nums){
            hs.add(e);
        } 
        for(int e : nums){
            if(hs.contains(e+k)){
               hs1.add(e);
            }
        }
        
        return hs1.size();  
    }
}