package RandomPractice;

public class ReverseOnlyLetters {
    public static  String reverseLetter(String s){
        char[] arr=s.toCharArray();
         int left=0,right=s.length()-1;
          while(left<right){
              while(!Character.isLetter(arr[left])){
                  left++;
              }
              while(!Character.isLetter(arr[right])){
                  right--;
              }
              if(left<right){
                  char temp=arr[left];
                  arr[left]=arr[right];
                  arr[right]=temp;
                  left++;
                  right--;
              }
          }
          return new String(arr);
    }

    public static void printResult(String s){
        System.out.println("Input: " + s);
        System.out.println("Output: " + reverseLetter(s));
        System.out.println();
    }
    public static void main(String[] args){
        String s="ab-cd";
        String s2= "a-bC-dEf-ghIj";

        printResult(s);
        printResult(s2);
    }
}
