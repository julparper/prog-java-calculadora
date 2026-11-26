import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        final String OPERA_SUMA ="+";

        int num1, num2;
        String operacionUsuario;
        Operacion operacion =null;


        Scanner sc = new Scanner(System.in);

        // Leemos los 2 números y la operación.
        num1 = Integer.valueOf(sc.nextLine());
        num2 = Integer.valueOf(sc.nextLine());
        operacionUsuario = sc.nextLine();

        // Convertimos el String de la operación en un valor de la enumeración Operacion.
        if(operacionUsuario.equals(OPERA_SUMA)){
            operacion = Operacion.SUMA;
        }
        // implementa la parte del if que falta

        Calculo calculo = new Calculo(num1, num2, operacion);

        System.out.println(calculo.calcular());

        sc.close();


    }
}
