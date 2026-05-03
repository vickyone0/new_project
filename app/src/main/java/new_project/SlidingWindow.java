package new_project;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class SlidingWindow {
    

    public int longestSubArray( int[] arr) {

        int left = 0;
        int maxLen = 0;
        Map<Integer, Integer> lastSeen = new HashMap<>();

        for ( int right = 0; right < arr.length; right ++){

            if (lastSeen.containsKey(arr[right]) && lastSeen.get(arr[right]) >= left){

                left = lastSeen.get(arr[right]) + 1;

            }
            
            lastSeen.put(arr[right], right);
            maxLen = Math.max(maxLen, right-left + 1);

        }

        return maxLen;
    }

    public int longestSumArrayK( int[] arr, int k){

        int left =0;
        int maxLen =0;
        int sum = 0;

        for (int right = 0; right < arr.length; right ++){

            
            sum += arr[right];

            while (sum > k){
                sum -= arr[left];

                left++;

            }

            maxLen = Math.max(maxLen, right-left+1);
        }

        return maxLen;
    }

   public int longestSubArray(String s){
    
    Set<Character> seen = new HashSet<>();
    int left = 0;
    int max =0;

    for (int right =0; right < s.length(); right ++){

        while(seen.contains(s.charAt(right))){
            seen.remove(s.charAt(left));
            left++;
        }

        seen.add(s.charAt(right));
        
        max = Math.max(max, right - left + 1);
    }
    return max;
   }

   public int maxProfit(int[] prices){

    int minPriceSoFar = Integer.MAX_VALUE;
    int maxProfit = 0;

    for(int price : prices){

        int todayProfit = price - minPriceSoFar;

        if(minPriceSoFar > price){
            minPriceSoFar = price;
        }

        maxProfit = Math.max(maxProfit, todayProfit);

    }

    return maxProfit;
   }

   


}


