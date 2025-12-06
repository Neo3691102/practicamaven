package practicamaven;

import lombok.extern.java.Log;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Log
public class Contexto {
    public static void main(String[] args) throws IOException {
        //clase para leer desde consola
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));//leer datos
        System.out.println("Numero A: ");
        int numA = Integer.parseInt(reader.readLine());
        System.out.println("Numero B: ");
        int numB = Integer.parseInt(reader.readLine());

        Calculadora calculadora = new Calculadora(numA, numB);
        log.info("La suma es: " + calculadora.suma());
        log.info("La resta es: " + calculadora.resta());
        log.info("La multiplicacion es  : " + calculadora.multiplicacion());
        log.info("La division es : " + calculadora.division());
    }
}
