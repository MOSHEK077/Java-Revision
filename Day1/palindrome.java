import  java.util.Scanner;

class palindrome{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, original, reverse = 0, digits;
        System.out.println("Enter a number: ");
        num = sc.nextInt();
        original = num;
        while(num > 0 ){
            digits = num % 10;
            reverse = reverse * 10 + digits;
            num  = num / 10;

        }
        if(original == reverse ){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}