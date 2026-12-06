public class ConversorTest {

    public static void verificar(double esperado, double obtido) {
        if (Math.abs(esperado - obtido) > 0.0001) {
            throw new AssertionError(
                "Esperado: " + esperado + " Obtido: " + obtido
            );
        }

        System.out.println("Teste aprovado: " + obtido);
    }

    public static void main(String[] args) {

        verificar(32, Conversor.celsiusParaFahrenheit(0));

        verificar(212, Conversor.celsiusParaFahrenheit(100));

        verificar(0, Conversor.fahrenheitParaCelsius(32));

        verificar(100, Conversor.fahrenheitParaCelsius(212));

        System.out.println("Todos os testes passaram!");
    }
}