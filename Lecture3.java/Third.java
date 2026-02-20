import java.util.Scanner;
public  class Third {
    public static void main(String[] args) {
        int a,b;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter first no: ");
        a=obj.nextInt();

        System.out.print("Enter second no: ");
        b=obj.nextInt();

        if(a==b) {
            System.out.println("Both numbers are equal");
        }
        else if(a>b) {
            System.out.println(a + " is greater than " + b);
        }
        else{
            System.out.println(b + " is greater than " + a);
        }
        obj.close();
    }
}