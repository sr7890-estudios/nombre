import nombre.apellido;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("¿cual es tu nombre?:");
        String Nombre = scan.nextLine();

        System.out.print("¿cual es tu apellido?:");
        String Apellido = scan.nextLine();

        apellido p1 = new apellido(Nombre,Apellido);

        p1.nombrar();
    }
}