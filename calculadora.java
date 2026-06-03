public class Calculadora {

    public static double somar(double a, double b) {
        return a + b;
    }

    public static double subtrair(double a, double b) {
        return a - b;
    }

    public static double multiplicar(double a, double b) {
        return a * b;
    }

    public static double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: divisão por zero!");
            return 0;
        }
        return a / b;
    }

    public static double potencia(double base, double expoente) {
        return Math.pow(base, expoente);
    }

    public static void main(String[] args) {
        System.out.println("Soma: " + somar(10, 5));
        System.out.println("Subtração: " + subtrair(10, 5));
        System.out.println("Multiplicação: " + multiplicar(10, 5));
        System.out.println("Divisão: " + dividir(10, 5));
        System.out.println("Potência: " + potencia(2, 10));
    }
}