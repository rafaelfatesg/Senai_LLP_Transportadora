import java.util.Scanner;

public class Transportadora {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Peso: ");
        double peso = sc.nextDouble();

        System.out.print("Altura: ");
        double altura = sc.nextDouble();

        System.out.print("Largura: ");
        double largura = sc.nextDouble();

        System.out.print("Distância: ");
        double distancia = sc.nextDouble();

        Caminhao caminhao = new Caminhao();
        Aviao aviao = new Aviao();
        PortaContainer navio = new PortaContainer();

        System.out.println("\nFrete Caminhão: R$ " +
                caminhao.calcularFrete(peso, altura, largura, distancia));

        System.out.println("Frete Avião: R$ " +
                aviao.calcularFrete(peso, altura, largura, distancia));

        System.out.println("Frete PortaContainer: R$ " +
                navio.calcularFrete(peso, altura, largura, distancia));

        sc.close();
    }
}