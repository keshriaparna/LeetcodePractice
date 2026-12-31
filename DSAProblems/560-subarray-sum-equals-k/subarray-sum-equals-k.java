// class Solution {
//     public int subarraySum(int[] nums, int k) {
//         HashMap<Integer,Integer> map = new HashMap<>();
//         int n = nums.length;
//         map.put(0,1);
//         int ans = 0;
//         int prefixSum[] = new int[n];
//         prefixSum[0]=nums[0];
//         for(int i=1;i<n;i++){
//             prefixSum[i] = prefixSum[i-1] + nums[i]; 
//         }
//         for(int ep = 0;ep < n; ep++){
//             int diff = prefixSum[ep] - k;
//             ans = ans + map.getOrDefault(diff,0);
//             map.put(prefixSum[ep],map.getOrDefault(prefixSum[ep],0)+1);
//         }
//         return ans;
//     }
// }
class Solution {
    public int subarraySum(int[] nums, int k) {
        // code here
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int ans = 0;
        int prefixSum = 0;
        for(int i=0;i<n;i++){
            prefixSum += nums[i];
            int diff = prefixSum - k;
            if(map.containsKey(diff)){
                ans += map.getOrDefault(diff,0);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);  
        }
        return ans;
    }
}