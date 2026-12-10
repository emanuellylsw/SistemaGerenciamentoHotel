package modelo;

public class DescontoVintePorCento implements EstrategiaDesconto {
    @Override
    public double calcularDesconto(double valor){
        return valor * 0.20;
    }
}
