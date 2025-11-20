public class App {

    // =========================
    //   Funciones de bajo nivel
    // =========================

    public static boolean isBetween(char c, char start, char end) {
        return c >= start && c <= end;
    }

    public static boolean isDigit(char c) {
        return isBetween(c, '0', '9');
    }

    public static boolean isLower(char c) {
        return isBetween(c, 'a', 'z');
    }

    public static boolean isUpper(char c) {
        return isBetween(c, 'A', 'Z');
    }

    public static boolean isLetter(char c) {
        return isLower(c) || isUpper(c);
    }

    public static boolean isSpace(char c) {
        return c == ' ';
    }

    public static boolean isSymbol(char c) {
        // Símbolo = no espacio y no letra y no dígito
        return !isSpace(c) && !isLetter(c) && !isDigit(c);
    }

    // ==============================
    //   Funciones "hasX" de medio nivel
    // ==============================

    public static boolean hasDigit(String s) {
        return containsCharType(s, "digit");
    }

    public static boolean hasLower(String s) {
        return containsCharType(s, "lower");
    }

    public static boolean hasUpper(String s) {
        return containsCharType(s, "upper");
    }

    public static boolean hasSymbol(String s) {
        return containsCharType(s, "symbol");
    }

    /**
     * Función genérica que evita repetir bucles.
     * Según type selecciona la función adecuada de bajo nivel.
     */
    private static boolean containsCharType(String s, String type) {
        if (s == null) {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (matchesType(c, type)) {
                return true;
            }
        }
        return false;
    }

    private static boolean matchesType(char c, String type) {
        switch (type) {
            case "digit":
                return isDigit(c);
            case "lower":
                return isLower(c);
            case "upper":
                return isUpper(c);
            case "symbol":
                return isSymbol(c);
            default:
                return false;
        }
    }

    // =========================
    //   Funciones de análisis
    // =========================

    public static boolean isLongEnough(String password, int minLength) {
        if (password == null) {
            return false;
        }
        return password.length() >= minLength;
    }

    public static int countCharacterTypes(String password) {
        if (password == null) {
            return 0;
        }

        int types = 0;

        if (hasLower(password))  types++;
        if (hasUpper(password))  types++;
        if (hasDigit(password))  types++;
        if (hasSymbol(password)) types++;

        return types;
    }

    public static boolean isOnlyLetters(String password) {
        if (password == null || password.isEmpty()) {
            return false;
        }

        for (int i = 0; i < password.length(); i++) {
            if (!isLetter(password.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    // =========================
    //   Clasificación principal
    // =========================

    public static String classifyPassword(String password) {
        // Sobrecarga: usa longitud mínima por defecto 8
        return classifyPassword(password, 8);
    }

    public static String classifyPassword(String password, int minLength) {
        if (password == null) {
            return "INVALIDA";
        }

        // 1. Limpieza
        String clean = sanitizePassword(password);

        // 2. Reglas de clasificación
        if (!isLongEnough(clean, minLength) || isOnlyLetters(clean)) {
            return "DEBIL";
        }

        int types = countCharacterTypes(clean);

        if (types >= 3) {
            return "FUERTE";
        }

        if (types >= 2) {
            return "MEDIA";
        }

        // Si llega aquí, es que casi solo tiene un tipo de carácter
        return "DEBIL";
    }

    // =========================
    //   Sanitización de entrada
    // =========================

    public static String sanitizePassword(String raw) {
        if (raw == null) {
            return "";
        }

        // 1. Recortar espacios al principio y al final
        String trimmed = trimSpaces(raw);

        // 2. Eliminar espacios internos
        return removeInternalSpaces(trimmed);
    }

    public static String trimSpaces(String s) {
        if (s == null) {
            return "";
        }

        int start = findFirstNonSpaceIndex(s);
        int end   = findLastNonSpaceIndex(s);

        if (start > end) {
            return "";
        }

        return substringManual(s, start, end + 1);
    }

    private static int findFirstNonSpaceIndex(String s) {
        int i = 0;
        while (i < s.length() && isSpace(s.charAt(i))) {
            i++;
        }
        return i;
    }

    private static int findLastNonSpaceIndex(String s) {
        int i = s.length() - 1;
        while (i >= 0 && isSpace(s.charAt(i))) {
            i--;
        }
        return i;
    }

    private static String substringManual(String s, int start, int endExclusive) {
        String result = "";
        for (int i = start; i < endExclusive; i++) {
            result = result + s.charAt(i);
        }
        return result;
    }

    public static String removeInternalSpaces(String s) {
        String result = "";
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!isSpace(c)) {
                result = result + c;
            }
        }
        return result;
    }

    // =========================
    //   Pequeño main de prueba
    // =========================

    public static void main(String[] args) {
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
        System.out.println("Sanitizada:       \"" + sanitizePassword(password) + "\"");
        System.out.println("Tipos de chars:   " + countCharacterTypes(sanitizePassword(password)));
        System.out.println("Clasificación:    " + classifyPassword(password));
        System.out.println("-------------------------------------");
    }
}
