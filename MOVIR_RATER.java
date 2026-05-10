import java.util.Scanner;

public class MOVIR_RATER{
    public static void main(String[]  args){
        Scanner scn = new Scanner(System.in);
        
        System.out.println("-----Rate the Movies Out of 5 Given Below-----");
        System.out.println("1.Your Name : ");
        System.out.println("2.Silent Voice : ");
        System.out.println("3.Infinity Castle Arc[Demon Slayer]  : ");
        System.out.println("4.Jujutsu Kaisen zero : ");
        System.out.println("5.Spirited Away : ");
        
        int r1 = scn.nextInt();
        int r2 = scn.nextInt();
        int r3 = scn.nextInt();
        int r4 = scn.nextInt();
        int r5 = scn.nextInt();
        
        if (r1 / r2 / r3 / r4 / r5 == 5) {
            System.out.print("seems like you have chosen a best movie");
        }
        
        else{
            System.out.print("seems like nothing suited your taste");
        }
        





        




        
    }
}