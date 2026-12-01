package RandomPractice;

public class ReverseVowelsOfaString {
    public static String reverse(String s) {
        char[] arr = s.toCharArray();
        String word = "aeiouAEIOU";
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            if (left < right && word.indexOf(arr[left]) == -1) {
                left++;
            } else if (left < right && word.indexOf(arr[right]) == -1) {
                right--;
            } else {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

       return new String(arr);
    }

    public static void printResult(String s){
        System.out.println("Input: " + s);
        System.out.println("Output: " + reverse(s));
        System.out.println();
    }

    public static void main(String[] args){
    String s= "IceCreAm";

    printResult(s);
    }
}
