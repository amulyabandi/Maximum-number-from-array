import java.util.*;

public class Main {
    public static void main(String[] args) {
      int[] arr={9,7,0,3,4,5,8,29,4898,789};
      int max=arr[0];
    for(int i=0; i<arr.length; i++){
      if(arr[i]>max){
        max=arr[i];
      }
    }
    System.out.println("The maximum number from the array is:"+max);
    }
}
