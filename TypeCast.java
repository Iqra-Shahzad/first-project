public class TypeCast {
    public static void main(String[] args) {
        int myInt =123;
        double myDouble = 123.0;
        String myStr = "123"; 
        String txtStr= "Iqra";

     System.out.println("myInt/5 gives :- " + (myInt/5));
     System.out.println("myInt%5 gives :- " + (myInt% 5));
     System.out.println("myDouble/5 gives :-" + (myDouble / 5));
     System.out.println("myInt/5.0 gives :- " + (myInt/ 5.0)); 
     System.out.println("Converting string to int:-" + Integer.parseInt(myStr)); 
    //  System.out.println("Converting string to int:-" + Integer.parseInt(txtStr)); 

    }
}
