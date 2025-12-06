package practicamaven;

import org.junit.Before;

import static org.junit.Assert.*;
public class CalculadoraTest {

    private Calculadora calculadora;

    @Before
    public void setUp(){
        calculadora = new Calculadora(8,5);// metodo para validar resultado esperado en los metodos
    }


    @org.junit.Test
    public void suma() {
        int expected = 13;
        int actual = calculadora.suma();

        assertEquals(expected, actual);
    }

    @org.junit.Test
    public void resta() {
        int expected = 3;
        int actual = calculadora.resta();

        assertEquals(expected, actual);
    }

    @org.junit.Test
    public void multiplicacion() {
        int expected = 40;
        int actual = calculadora.multiplicacion();

        assertEquals(expected, actual);
    }

    @org.junit.Test
    public void division() {
        int expected = 1;
        int actual = calculadora.division();

        assertEquals(expected, actual);
    }
}