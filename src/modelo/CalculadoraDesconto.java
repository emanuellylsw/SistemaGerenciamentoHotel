package modelo;

public class CalculadoraDesconto {
    public double aplicarDesconto(double valor, EstrategiaDesconto estrategia){
        double desconto = estrategia.calcularDesconto(valor);
        return valor - desconto;
    }
}
