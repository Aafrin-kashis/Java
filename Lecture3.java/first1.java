import java.util.Scanner;
public class first1 {
    public static void main(String[] args) {
        int age;
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter your age: ");
        age=obj.nextInt();

        if(age>=18 && age<=60) {
            System.out.println("You are adult");
        }
        else if(age<18) {
            System.out.println("You are a child");
        }
        else{
            System.out.println("You are not old");
        }
      obj.close();
    }
}
