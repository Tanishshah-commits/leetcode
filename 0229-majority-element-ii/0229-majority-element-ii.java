class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;
        int freq = 1;
        if(n == 1){
            list.add(nums[0]);
            return list;
        }
        if(n == 2){
            list.add(nums[0]);
            if(nums[0] != nums[1]){
                list.add(nums[1]);
            }
            return list;
        }
        for(int i=0;i<n-1;i++){
            if(nums[i] == nums[i+1]){
                freq++;
                if(freq > (n/3)){
                    list.add(nums[i]);
                    freq = 1;
                    while(i<n-1 && nums[i] == nums[i+1]){
                        i++;
                    }
                }
            }
            else{
                freq = 1;
            }
        }
        return list;
    }
}