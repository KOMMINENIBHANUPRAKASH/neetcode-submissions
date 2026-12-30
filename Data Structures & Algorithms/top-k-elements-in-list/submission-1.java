class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       int res[] = new int[k];
       Map<Integer,Integer> hm = new HashMap<>();
       for(int i=0;i<nums.length;i++){
        hm.put(nums[i],hm.getOrDefault(nums[i], 0)+1);
       } 
       List<Integer> ls = new ArrayList<>(hm.keySet());
       ls.sort((a,b)->hm.get(b)-hm.get(a));
       for(int i=0;i<k;i++){
            res[i]=ls.get(i);
       }
       return res;
    }
}
