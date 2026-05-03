package new_project;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HashMap {
    

    public boolean containDuplicate(int[] arr){
        
        Set<Integer> seen = new HashSet<>();

        for (int i = 0; i < arr.length; i++){

            if(!seen.add(arr[i])){
                return true;
            }

        }
        return false;
    }

    public boolean isAnagram(String s1, String s2){
        if(s1.length() != s2.length() ) return false;

        int[] count = new int[26];

        for (int i = 0; i < s1.length(); i++){
            count[s1.charAt(i) - 'a'] ++;
            count[s2.charAt(i) - 'a'] --;
        }

        for ( int c : count){
            if(c !=0 ) return false;
        }
        return true;
    }

    public List<List<String>> groupAnagram(List<String> words){
       
        Map<String, List<String>> map = new HashMap<>();
        
        for ( String word : words){

            char[] sortWord = word.toCharArray();

            Arrays.sort(sortWord);

            String key = new String(sortWord);

            if(!map.containsKey(key)){
                map.put(key, new ArrayList<String>());
            }

            map.get(key).add(word);



        }
        return new ArrayList<>(map.values());
    }
}





