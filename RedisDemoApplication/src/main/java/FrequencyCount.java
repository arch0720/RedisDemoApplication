import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyCount {
    public static void main(String[] args) {
        String s="archana";
        Map<Character,Integer> frequencyMap=new HashMap<>();
        /*Map<Character,Long> map=s.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(c->c,Collectors.counting()));
        System.out.println(map);*/
       /* for(char c:s.toCharArray()){
            frequencyMap.put(c,frequencyMap.getOrDefault(c,0)+1);
        }

        System.out.println(frequencyMap);*/
        char[] arr=s.toCharArray();

        int l=0;
        int r=arr.length-1;
        while(l<r){
            char temp=arr[l];
            arr[l]=arr[r];
            arr[r]=temp;
            l++;
            r--;
        }
        System.out.println(Arrays.toString(arr));


    }
}
