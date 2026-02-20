import java.util.Scanner;
public  class fourth {
    public static void main(String[] args) {
        //String button;
        char ch;
        Scanner obj=new Scanner(System.in);
        System.out.print("Enter a charector according to your country: ");
        ch=obj.next().charAt(0);

        

        if(ch=='F') {
            System.out.println("Bonjour");
        }
        else if(ch=='I') {
            System.out.println("Ciao");
        }
        else{
            System.out.println("Hello");
        }
        obj.close();
    }
}