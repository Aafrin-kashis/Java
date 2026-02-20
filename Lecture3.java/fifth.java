import java.util.Scanner;
public  class fifth {
    public static void main(String[] args) {
        int button;
        Scanner obj=new Scanner(System.in);
        System.out.print("Press Button (1-3): ");
        button=obj.nextInt();

        switch(button) {
            case 1:
                System.out.println("You pressed Button 1");
                break;
            case 2:
                System.out.println("You pressed Button 2");
                break;
            case 3:
                System.out.println("You pressed Button 3");
                break;
            default:
                System.out.println("Invalid Button");
        }

        
        obj.close();
    }
}