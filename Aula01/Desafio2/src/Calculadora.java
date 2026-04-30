import java.util.Scanner;

public class Calculadora {
     int dobro(){
        Scanner valor = new Scanner(System.in);
        System.out.print("Digite o valor: ");
        int numero = valor.nextInt();
        return numero * 2;
    }
}
