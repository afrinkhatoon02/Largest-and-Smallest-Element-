public class smallestElement {
    public static void main(String[] args) {
        int num[] ={10,15,5,20,25,30};
        int result=smallElement(num);
        System.out.println("Smallest Element in an Array is : "+result);

    }
    public static int smallElement(int num[]){
        int smallest=Integer.MAX_VALUE;

        for(int i=0; i<num.length; i++){
            if(smallest > num[i]){
                smallest=num[i];
            }
        }
        return smallest;
    }
}
