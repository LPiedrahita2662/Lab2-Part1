/** Program to show imprecision.
 * @Luke Piedrahita
 * @version v1.1
 * @since 9/6/2022
 */

public class Imprecision
{
   public static void main (String[]args)
   {
       double x = 12345.6789e200, y, z;
       y=1/x;
       z=x*y;
       
       System.out.println("The value of x is: " + x);
       System.out.println("The value of y is: " + y);
       System.out.println("The value of z (x*y) is: " + z);
       System.out.println("The value of 1-z is: " + (1-z));
   }
}