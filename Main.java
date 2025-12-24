public class Main {
    public static void main(String[] args) {
        String str1 = "Hello ";
        String str2 = "World!";
        
        // Method 1: Using + operator
        String result = str1 + str2;
        System.out.println(result);

        // Method 2: Using concat() method
        String result2 = str1.concat(str2);
        System.out.println(result2);
    }
}