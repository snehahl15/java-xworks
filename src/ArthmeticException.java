public class ArthmeticException {

    public static void main(String[] args) {

        System.out.println("method started");
         try {
             int a = 10 / 0;

             System.out.println(a);
         }catch (ArithmeticException e){
             System.out.println("mathematical error:"+ e.getMessage());
         }

        System.out.println("method ended");

    }
}
