/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.capicua;

/**
 *
 * @author Usuario
 */

import java.util.Scanner;
public class CAPICUA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite un numero de 3 digitos: ");
        int num = sc.nextInt();
        int n1 = num / 100;
        int n2 = (num / 10) % 10;
        int n3 = num % 10;
        if (n1 == n3) {
            System.out.println("El numero es capicua");
        } else {
            System.out.println("El numero no es capicua");
        }
    }
}
