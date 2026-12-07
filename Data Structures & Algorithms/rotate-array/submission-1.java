class Solution {
    public void rotate(int[] nums, int k) {
        int[] numscopy = Arrays.copyOf(nums, nums.length);
        if(k>=nums.length){
            k = k%nums.length;
        }
        for(int i =0; i<numscopy.length; i++){
            int tagetIndex = i+k;
            if(tagetIndex>=numscopy.length){
                tagetIndex -=numscopy.length;
            }
            nums[tagetIndex]= numscopy[i];
        }
        //System.out.println(Arrays.toString(nums));
    }
}