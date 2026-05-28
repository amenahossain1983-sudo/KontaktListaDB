/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kontaktlista;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author afnka01
 */
public class Kontaktlista {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
 ArrayList<Kontakt>konLista= new ArrayList<>();

        //Kontakt[] konLista = new Kontakt[100];
       // int antal = 0;
        int val = 0;
        boolean mer = true;
        
        do {

            System.out.println("1. Kontakt ");
            System.out.println("2. Förnamn först ");
            System.out.println("3. Efternamn först ");
            System.out.println("4. För att avsluta ");
            val = input.nextInt();
                input.nextLine();
            switch (val) {
                case 1:
                    System.out.println(" Ange förnamn ");
                    String förnamn = input.nextLine();
                    System.out.println("Ange Efternamn: ");
                    String efternamn = input.nextLine();
                    System.out.println("Ange telefonnumer: ");
                    String telefon = input.nextLine();
                    Kontakt kon = new Kontakt(förnamn, efternamn, telefon);
                    konLista.add(kon) ;
              
                    System.out.println();
                    break;
                case 2:
                    for(int i = 0; i < konLista.size(); i++) {
                        System.out.println(konLista.get(i).getNamn() 
                            + "\t" + konLista.get(i).getEfternamn() + "\t" 
                            + konLista.get(i).getTelefon() + "\n");

                        System.out.println();
                    }
                    break;
                case 3:
                    for(int i = 0; i < konLista.size(); i++) 
                         System.out.println(konLista.get(i).getEfternamn() 
                            + "\t" + konLista.get(i).getNamn() + "\t" 
                            + konLista.get(i).getTelefon() + "\n");
                       
                        System.out.println();
                    break;
                case 4: 
                    System.out.println(""); 
                    mer = false;
                    break;
                    
                    
                    
 
                   // input.nextLine();
            }
        } while (mer);
    }
}
