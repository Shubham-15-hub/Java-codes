public class StringOperations {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Java";

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);

        System.out.println("Length: " + str1.length());
        System.out.println("Concatenation: " + str1.concat(str2));
        System.out.println("Uppercase: " + str1.toUpperCase());
        System.out.println("Lowercase: " + str2.toLowerCase());
        System.out.println("Character at index 1: " + str1.charAt(1));
        System.out.println("Substring: " + str1.substring(1, 4));
        System.out.println("Equals: " + str1.equals(str2));

        int a = 10;

        Integer obj = Integer.valueOf(a);

        int b = obj.intValue();

        System.out.println("Primitive value: " + a);
        System.out.println("Boxing: " + obj);
        System.out.println("Unboxing: " + b);

        Integer num = 20;
        int result = num;

        System.out.println("Autoboxing: " + num);
        System.out.println("Auto-unboxing: " + result);
    }
}
