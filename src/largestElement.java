import java.util.*;
public class largestElement {
    public static void main(String[] args) {
        int num[]={5,2,8,9,15,4,6};
        int result=largeElement(num);
        System.out.println("Largest Element is : "+result);

    }
    public static int largeElement(int num[]){
        int largest=Integer.MIN_VALUE;

        for(int i=0; i< num.length; i++){
            if(largest < num[i]){
                largest=num[i];
            }
        }
        return largest;
    }
}
