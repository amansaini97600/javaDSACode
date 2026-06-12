import java.sql.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
//        int[] arr = {5, 9, 8, 7, 6};
//        int length,max,min,secondLarge;
//        length = arr.length;
//        max = min = secondLarge= arr[0];
//        for (int i = 1; i < length; i++) {
//            if(max<arr[i]){
//                secondLarge = max;
//                max = arr[i];
//            }else if(arr[i] > secondLarge) {
//                secondLarge = arr[i];
//            }
//            if(min>arr[i]){
//                min = arr[i];
//            }
//        }
//        System.out.println("Max element is " + max);
//        System.out.println("Min element is " + min);
//        System.out.println("Second large element is " + secondLarge);

//        int[] arr = {1, 2, 3, 4, 5,6};
//
//        int length,start,end;
//        length = arr.length;
//        start = 0;
//        end = length-1;
//        for (int i=0; i<length/2+1; i++){
//            int temp;
//            if(start<end){
//                temp = arr[end];
//                arr[end] = arr[start];
//                arr[start] = temp;
//            }
//            start++;
//            end--;
//        }
//        int temp;
//        while(start<end){
//            temp = arr[end];
//                arr[end] = arr[start];
//                arr[start] = temp;
//                start++;
//                end--;
//        }
//        for (int i : arr){
//            System.out.print(i+" ");
//        }

//        int[] arr = {1, 2, 3, 4, 5};
//        int length = arr.length;
//        int last = arr[length-1];
//
//        for (int i=length-1; i>0; i--){
//            arr[i] = arr[i-1];
//        }
//        arr[0] = last;
//
//        for (int i : arr){
//            System.out.print(i+" ");
//        }

//        int[] arr = {10,20,30,40,50,51,60,70};
//        int target = 50;
//
//        int start = 0;
//        int end = arr.length - 1;
//        int index = -1;
//
//        while(start <= end){
//
//            int mid = (start + end) / 2;
//
//            if(arr[mid] < target){
//                start = mid+1;
//            }else if(arr[mid]>target){
//                end = mid-1;
//            }else if(arr[mid]==target){
//                index = mid;
//                break;
//            }
//        }
//
//        if(index!=-1){
//            System.out.printf("%d found at index %d",target,index);
//        }else {
//            System.out.printf("%d not found ",target);
//        }


//        int[] arr = {5, 3, 8, 1, 2};
//
//        int length = arr.length;
//
//        for(int i=0; i<length-1; i++){
//            for(int j=0; j<length-1-i; j++){
//                if(arr[j]>arr[j+1]){
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                }
//            }
//        }
//
//        for(int i : arr){
//            System.out.print(i+" ");
//        }

//        int[] arr = {7, 2, 9, 4, 1};
//
//        int min, length, secondSmall;
//        min = secondSmall = arr[0];
//        length = arr.length;
//        for(int i=0; i<length; i++){
//            if(min>arr[i]){
//                secondSmall = min;
//                min = arr[i];
//            }else if(arr[i]<secondSmall  && arr[i]!=min){
//                secondSmall = arr[i];
//            }
//        }
//
//        System.out.println("Second Smallest Element " + secondSmall);

//        int[] arr = {1, 2, 3, 4, 5};
////        int[] arr = {1, 5, 3, 4, 2};
//        int length=arr.length-1;
//        boolean flage = true;
//
//        for(int i=0; i<length; i++){
//            if(arr[i]>arr[i+1]){
//                flage = false;
//                break;
//            }
//        }
//
//        if(flage){
//            System.out.println("Array is Sorted");
//        }else{
//            System.out.println("Array is not Sorted");
//        }
// todo find duplicate value

//        int[] arr = {1, 2, 3, 4, 5};
//        int n=arr.length,index=-1;
//
//        for(int i = 0; i < n; i++){
//            for(int j = i + 1; j < n; j++){
//                if(arr[i]==arr[j]){
//                    index = i;
//                    break;
//                }
//            }
//        }
//        if(index!=-1){
//            System.out.println("Found Duplicate Value " + arr[index]);
//        }else{
//            System.out.println("No found any Duplicate value");
//        }

//         time complexity O(n^2)

// todo find all duplicate value

//        int[] arr2 = {1, 2, 3, 4, 5, 4, 2, 1, 7,7,7,2};
////        int l=arr2.length;
//        HashSet<Integer> duplicateValue = new HashSet<Integer>();
//
//        for(int i = 0; i < l; i++){
//            for(int j = i + 1; j < l; j++){
//                if(arr2[i]==arr2[j]){
//                    duplicateValue.add(arr2[i]);
//                }
//            }
//        }
//
//        for (int i:duplicateValue){
//            System.out.print(i+" ");
//        }
// is array me yadi element two time se jayda h to be bhi arraylist me store hoge ye mujhe pta h but abhi to mene ye
// hi kiya h iski time complexity kya hogi

//todo        Missing Number = ?

//        int[] arr = {1,2,3,4,5};
//        int[] arr = {1, 2, 4, 5, 6};
//        int length = arr.length+1;
//        int sumOfNno,missElement, sum;
//
//        sumOfNno = (length*(length+1))/2;
//        sum=0;
//        for(int i:arr){
//            sum+=i;
//        }
//        missElement = sumOfNno-sum;
//        System.out.println("Missing Element " + missElement);

//todo      Find two numbers jinka sum target ke equal ho.

//        int[] arr = {1, 2, 3, 4, 5, 6};
//        int target = 7, find=0;
//
//        for(int i=0; i<arr.length; i++){
//            for(int j=i+1; j<arr.length; j++){
//                if(find!=2){
//                    if(target == (arr[i]+arr[j])){
//                        System.out.printf("%d + %d = %d\n",arr[i],arr[j],target);
//                        find++;
//                    }
//                }else {
//                    break;
//                }
//            }
//            if(find==2){
//                break;
//            }
//        }

        // time complexity O(n*n) space complexity O(1)
        // ye code sirf two pairs hi find karega yadi all pairs find karne h to find!=2 condition remove kr deg
        //todo      Ab Ek Interview Favorite Question Array Frequency Count
//        int[] arr = {1, 2, 1, 3, 2, 1};
//        boolean[] visited = new boolean[arr.length];
//
//        for (int i=0; i<arr.length; i++){
//            if(visited[i])
//                continue;
//            int count = 1;
//            for(int j=i+1; j<arr.length; j++){
//                if(arr[i]==arr[j]) {
//                    count++;
//                    visited[j] = true;
//                }
//            }
//            System.out.printf("%d -> %d\n", arr[i],count);
//        }

//        int[] arr = {1, 2, 1, 3, 2, 1};
//        HashMap<Integer, Integer> frequencyMap = new HashMap<>();
//        for (int num : arr) {
//            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
//        }
//
//        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
//            System.out.println("Element: " + entry.getKey() + " -> Frequency: " + entry.getValue());
//        }

    }
}