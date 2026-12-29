import jdk.swing.interop.SwingInterOpUtils;

public class day1 {
   public static void main(String[] args){
//       TABLE OF 5
//        int num = 5;
//        for ( int i =1 ; i<=10 ; i++){
//            System.out.println(num+" x "+i+" = "+(num*i));
//        }

//       NAME AGE COLLEGE
       System.out.println("Name= Kanishka " + "\ncollege= Medicaps" + "\nage=21");

//       DECLARE VARIABLE OF EACH PRIMITIVE TYPE
       int a = 10;
       double b = 123948;
       String c = "hello";
       System.out.println(a);
       System.out.println(b);
       System.out.println(c);

//       AREA ANd PERIMETER OF TRIANGLE
       int l = 10;
       int br =5;
       double area = l*b;
       int perimeter = 2*(l+br);
       System.out.println("AREA=" + area);
       System.out.println("PERIMETER = " +perimeter);

//       CALCULATE SIMPLE INTEREST FROM PRINCIPLE , RATE AND TIME
       double principle = 1000;
       int rate =5;
       int time = 2;
       double si = (rate*principle*time)/100;
       System.out.println("SIMPLE INTEREST = "+si);

//       AVERAGE OF THREE NUMBER AND PRINTED AS DECIMEL
       double x =12.5;
       double y = 15 ;
       double z = 129.4;
       double avg = (x+y+z)/3;
       System.out.println("AVERAGE OF 3 NUMBERS = " +avg);

//     CAST 9.99 INTO INT AND 65 TO CHAR
       double s = 9.99;
       int i =(int)s;
       char ch = (char)65;
       System.out.println("CASTED INT = " +i);
       System.out.println("CASTED CHAR = " +ch);


       //  TAKE THE 5 IN ARRAY AND GET THE FIRST AND LAST DIGIT OF IT
       int[] arr = {1,3,4,5,6,6};
       System.out.println(arr[0]);
       System.out.println(arr[arr.length - 1]);




   }
}

