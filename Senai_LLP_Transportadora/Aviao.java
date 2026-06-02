public class Aviao extends VeiculoAereo implements Transporte {

    private double capacidadeCarga;
    private double mtow;

    @Override
    public double calcularFrete(double peso, double altura, double largura, double distancia) {
        return ((peso * peso) + (altura * largura)) * (distancia * 9.99);
    }
}