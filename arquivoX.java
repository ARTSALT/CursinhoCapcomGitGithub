import java.util.Scanner;

public class Main {
    static double calcIMC(double peso, double altura) {
        if (altura == 0.0){
            System.out.println("Divisão po zero, impossível");
            return 0.0;
        }else{
            return (peso / (Math.pow(altura,2)));
        }
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double pe, alt;
        System.out.println("Digite seu peso: ");
        pe = in.nextDouble();
        System.out.println("Digite seu altura: ");
        alt = in.nextDouble();
        System.out.println("IMC = " + calcIMC(pe,alt));
    }
}