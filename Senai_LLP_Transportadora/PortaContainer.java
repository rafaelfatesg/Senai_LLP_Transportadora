public class PortaContainer extends VeiculoFluvial implements Transporte {

    private double capacidadeTEU;
    private String categoria;

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return (peso + (altura * largura) * distancia);
    }
}