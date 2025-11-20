package digitos;

public class DigitosUtility{
    
    
    
    /**
     * Devuelve verdadero si el número que se pasa como parámetro es capicúa y falso en caso v
     * contrario.
     * @param numero
     * @return
     */
    public static boolean esCapicua(int numero){
        return numero==voltea(numero);        
    }

    /**
     * Voltea un número
     * @param numero número a voltear
     * @return el número volteado
     */
    private static int voltea(int numero){
        numero = numero*10+1;
        int volteado = 0;
        int digitos = longitud(numero);
        while(numero!=0){
            int digito = numero%10;
            volteado = volteado*10+digito;
            numero/=10;
        }
        return volteado%(int)Math.pow(10,digitos);
    }

    /**
     * 
     * @param numero
     * @return
     */
    private static int longitud(int numero){
        int numeros = 0;
        while(numero!=0){
            numero/=10;
            numeros++;
        }
        return numeros;
    }

    /**
     * Devuelve verdadero si el número que se pasa como parámetro es primo y falso en caso 
     * contrario.
     * @param numero
     * @return
     */
    public static boolean esPrimo(int numero){
        throw new UnsupportedOperationException("Unimplemented method 'esPrimo'");

    }


    
}
