import java.util.Scanner;
public class Dardo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Digite a distância do primeiro lançamento: ");
        double d1 = scanner.nextDouble();

        System.out.print("Digite a distância do segundo lançamento: ");
        double d2 = scanner.nextDouble();   

        System.out.print("Digite a distância do terceiro lançamento: ");
        double d3 = scanner.nextDouble();   

        double maior = d1;
        if (d2 > maior) {
            maior = d2;
        }   
        else if (d3 > maior) {
            maior = d3;
        }
        System.out.println("O maior lançamento foi: " + maior + " metros.");
    }
}