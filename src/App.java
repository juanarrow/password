import digitos.DigitosUtility;
import password.PasswordUtility;

public class App {

    

    // =========================
    //   Pequeño main de prueba
    // =========================
    
    public static void main(String[] args) {
        DigitosUtility.esCapicua(121);
        String saludo = " Hola me        llamo    Juan";        

        saludo = PasswordUtility.removeInternalSpaces(PasswordUtility.trimSpaces(saludo));
        test("   hola   ");

        test("Hola123");
        test("Hola123!");
        test("holaholahola");
        test("  A1!bcD  ");
        test("12345678");
        test("!!!!AAAA");
    }

    
    private static void test(String password) {
        
        System.out.println("Password original: \"" + password + "\"");
        System.out.println("Sanitizada:       \"" +  PasswordUtility.sanitizePassword(password) + "\"");
        System.out.println("Tipos de chars:   " +  PasswordUtility.countCharacterTypes( PasswordUtility.sanitizePassword(password)));
        System.out.println("Clasificación:    " +  PasswordUtility.classifyPassword(password));
        System.out.println("-------------------------------------");
    }

    

    
}
