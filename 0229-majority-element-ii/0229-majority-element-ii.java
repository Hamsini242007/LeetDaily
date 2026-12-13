class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list=new ArrayList<>();
        // for(int i=0;i<nums.length;i++){
        //     int count=0;
        //     for(int j=0;j<nums.length;j++){
        //         if(nums[i]==nums[j]){
        //             count++;
        //         }
        //         }
        //         if(count>nums.length/3 && !list.contains(nums[i])){
        //             list.add(nums[i]);

        //     }
        // }
        Arrays.sort(nums);
        int k=0;
        for(int i=0;i<nums.length;i++){
            int count=0;
            for(int j=i;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                    k=j;
                }else
                break;
            }
            if(count>nums.length/3){
                list.add(nums[i]);
            }
            i=k;

        }
        return list;
    }
}