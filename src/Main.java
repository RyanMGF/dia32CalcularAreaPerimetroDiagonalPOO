import entidades.retangulo;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        retangulo retangulo = new retangulo();
        //Variaveis
        System.out.println("Vamos calcular as areas de um retangulo");
        System.out.print("Digite a largura do retangulo: ");
        retangulo.largura = input.nextDouble();
        System.out.print("Digite a altura do retangulo: ");
        retangulo.altura = input.nextDouble();
        //Métodos
        retangulo.getArea();
        retangulo.getPerimetro();
        retangulo.diagonal();
        //Tela
        System.out.println("A área do retângulo é de: " + retangulo.getArea());
        System.out.println("O perimetro do retângulo é de : " + retangulo.getPerimetro());
        System.out.printf("A diagonal do retãngulo é de: %.2f%n", retangulo.diagonal());
        input.close();
        System.out.println("Obrigado por testar!");
    }
}
