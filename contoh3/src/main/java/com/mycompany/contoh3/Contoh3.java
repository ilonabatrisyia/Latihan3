package com.mycompany.contoh3;

import java.util.Scanner; 
class Contoh3 
{ 
public static void main (String[] arg) 
{ 
int nilai1; 
System.out.println("program mulai"); 
Scanner input = new Scanner(System.in);                 
System.out.print("Inputkan Nilai  : "); 
nilai1 = input.nextInt(); 
if (nilai1 > 0) 
System.out.println("bilangan positif"); 
else if (nilai1 < 0) 
System.out.println("bilangan negatif"); 
else 
System.out.println("bilangan nol"); 
System.out.println("program selesai"); 
} 
}