 import java.util.Scanner;

 class rafay {
    public static void main(String[] args) throws Exception {
        Scanner keya = new Scanner(System.in);
        double om;
        double mm; 
        System.out.print("ENTER OBTAINED MARKS: ");
        om = keya.nextDouble();
         System.out.print("ENTER MINIMUN MARKS: ");
        mm = keya.nextDouble();
        while (om > mm){
            System.out.println("OBTAINED MARKS COULD NOT BE GREATER THEN MINIMUM MARKS... ");
             System.out.print("AGAIN ENTER OBTAINED MARKS: ");
        om = keya.nextDouble();
         System.out.print("ENTER MINIMUN MARKS: ");
        mm = keya.nextDouble();
        }
        double p;
        System.out.print("YOUR PERCANTAGE: ");
        p = (om/mm)*100;
        System.out.println(p);
        System.out.println("GOOD BYE");
    

    }
}
