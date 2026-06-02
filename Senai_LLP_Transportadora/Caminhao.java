public class Caminhao extends VeiculoTerrestre implements Transporte {

    private int qtdEixos;
    private double capacidade;
    private String carroceria;

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return (peso + altura + largura) * distancia;
    }
}