package practicamaven;

public class Calculadora {
    private int A;
    private int B;

    public Calculadora(int a, int b) {
        A = a;
        B = b;
    }

    public int suma(){
        return A + B;

    }

    public int resta(){
        return A - B;
    }

    public int multiplicacion(){
        return A * B;
    }

    public int division(){
        return A / B;
    }
}
