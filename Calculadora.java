package sobrecarga;

public final class Calculadora {

    /**
     *
     * @param a primeiro valor recebido
     * @param b segundo valor recebido
     * @return documentação variáveis
     */
    public int somar(final int a, final int b) {
        return a + b;
    }

    /**
     *
     * @param a primeiro valor recebido
     * @param b segundo valor recebido
     * @param c terceiro valor recebido
     * @return soma de três valores
     */
    public int somar(final int a, final int b, final int c) {
        return a + b + c;
    }

    /**
     *
     * @param a primeiro valor a ser recebido
     * @param b segundo valor a ser recebido
     * @return soma de valores double
     */
    public double somar(final double a, final double b) {
        return a + b;
    }
}
