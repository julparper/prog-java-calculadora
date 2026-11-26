public class Calculo {

    private int num1;
    private int num2;
    private Operacion operacion;


    public Calculo(int num1, int num2, Operacion operacion) {
        this.num1 = num1;
        this.num2 = num2;
        this.operacion = operacion;
    }

    public int calcular(){
        int resultado  = switch(this.operacion) {
                            case Operacion.SUMA ->  {
                                yield num1 + num2;
                            }
                            case Operacion.RESTA -> num1 - num2;
                            case Operacion.MULTIPLICACION -> num1 * num2;
                            case Operacion.DIVISION -> num1 / num2;
                        };
        return resultado;
    }

    
}
