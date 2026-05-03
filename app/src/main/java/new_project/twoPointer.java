package new_project;

public class twoPointer {
    
   public boolean isPalindrome(String s){

    int left = 0;
    int right = s.length() -1;

    while(left < right){

        while(left <right && !Character.isLetterOrDigit(s.charAt(left))) left ++;
        while(left <right && !Character.isLetterOrDigit(s.charAt(right))) right --;

        if(Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))){

            return false;

        }

        left ++;
        right --;
    }

    return true;
   }

   public int[]  twoSum2(int[] nums, int target){

    int left = 0;
    int right = nums.length -1;

    while ( left < right){

        int sum = nums[left] + nums[right];

        if (sum == target){
            return new int[]{left+1,right+1};
        }else if (sum < target) {
            left++;
            
        }else{
            right--;
        }
    }
    return new int[]{-1,-1};
   }

   public int maxArea(int[] heights){

    int left = 0;
    int right = heights.length -1;
    int maxArea =0;

    while(left < right){
        int height = Math.min(heights[left], heights[right]);
        int w = right - left;

        int area = height * w;

        maxArea = Math.max(maxArea, area);

        if(heights[left]< heights[right]){
            left++;
        }else {
            right--;
        }
        
    }
    return maxArea;
   }
}
