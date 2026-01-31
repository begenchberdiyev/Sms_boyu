
package sms_boyu;

import java.util.Scanner;

public class Sms_boyu {

    
    public static void main(String[] args) {
        Scanner girdi= new Scanner(System.in);
        
         System.out.print("Mesajinizi giriniz: ");
         String mesaj= girdi.nextLine();
         
         int smslength=(int)Math.ceil(mesaj.length() / 160.0);// Math.ceil uste yuvarlamak icin kullanilir.
         System.out.println("Mesajiniz "+mesaj.length()+ " karakterden olusmaktadir ve "+smslength+ " Sms'e bonunur.");
    }
    
}
