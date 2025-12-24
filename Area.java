import java.util.Scanner;
  public class Area{
          public static void main (String args[]){
              Scanner sc = new Scanner (System.in);
                System.out.println("Enter the value of radius :");
                float radius = sc.nextFloat();
                float area = 3.14f *radius * radius;
                System.out.println("Area is :" +area);
              }
          }
  