package password;
/**
 * Utilidades para análisis, validación y clasificación de contraseñas.
 * Incluye funciones de bajo nivel para identificar tipos de caracteres,
 * funciones de nivel medio para detectar tipos dentro de cadenas y
 * funciones avanzadas para sanitizar y clasificar contraseñas.
 */
public class PasswordUtility {

    
    public static final int MIN_VALUE = 1; //Mínimo valor de espacios en una cadena

    // ============================================================
    //   Funciones de bajo nivel (caracter individual)
    // ============================================================

    /**
     * Determina si un carácter es un símbolo.
     * Un símbolo se define como todo carácter que NO sea:
     * <ul>
     *   <li>espacio</li>
     *   <li>letra</li>
     *   <li>dígito</li>
     * </ul>
     *
     * @param c carácter a evaluar.
     * @return {@code true} si es un símbolo, {@code false} en caso contrario.
     */
    public static boolean isSymbol(char c) {
        return !isSpace(c) && !isLetter(c) && !isDigit(c);
    }

    /**
     * Determina si un carácter es un dígito ('0'–'9').
     *
     * @param c carácter a evaluar.
     * @return {@code true} si es un dígito, {@code false} en caso contrario.
     */
    public static boolean isDigit(char c) {
        return isBetween(c, '0', '9');
    }

    /**
     * Determina si un carácter es una letra, ya sea mayúscula o minúscula.
     *
     * @param c carácter a evaluar.
     * @return {@code true} si es letra, {@code false} en caso contrario.
     */
    public static boolean isLetter(char c) {
        return isLower(c) || isUpper(c);
    }

    /**
     * Determina si un carácter es una letra minúscula ('a'–'z').
     *
     * @param c carácter a evaluar.
     * @return {@code true} si es minúscula, {@code false} en caso contrario.
     */
    public static boolean isLower(char c) {
        return isBetween(c, 'a', 'z');
    }

    /**
     * Determina si un carácter es una letra mayúscula ('A'–'Z').
     *
     * @param c carácter a evaluar.
     * @return {@code true} si es mayúscula, {@code false} en caso contrario.
     */
    public static boolean isUpper(char c) {
        return isBetween(c, 'A', 'Z');
    }

    /**
     * Determina si un carácter está entre dos valores.
     *
     * @param c     carácter a evaluar.
     * @param start límite inferior (incluido).
     * @param end   límite superior (incluido).
     * @return {@code true} si c está en el rango, {@code false} si no.
     */
    public static boolean isBetween(char c, char start, char end) {
        return c >= start && c <= end;
    }

    /**
     * Determina si un carácter es un espacio.
     *
     * @param c carácter a evaluar.
     * @return {@code true} si es espacio, {@code false} si no.
     */
    public static boolean isSpace(char c) {
        return c == ' ';
    }


    // ============================================================
    //   Funciones “hasX” de nivel medio
    // ============================================================

    /**
     * Indica si una cadena contiene al menos un dígito.
     *
     * @param s cadena a analizar.
     * @return {@code true} si contiene algún dígito.
     */
    public static boolean hasDigit(String s) {
        return containsCharType(s, "digit");
    }

    /**
     * Indica si una cadena contiene al menos una letra minúscula.
     *
     * @param s cadena a analizar.
     * @return {@code true} si contiene alguna letra minúscula.
     */
    public static boolean hasLower(String s) {
        return containsCharType(s, "lower");
    }

    /**
     * Indica si una cadena contiene al menos una letra mayúscula.
     *
     * @param s cadena a analizar.
     * @return {@code true} si contiene alguna letra mayúscula.
     */
    public static boolean hasUpper(String s) {
        return containsCharType(s, "upper");
    }

    /**
     * Indica si una cadena contiene al menos un símbolo.
     *
     * @param s cadena a analizar.
     * @return {@code true} si contiene algún símbolo.
     */
    public static boolean hasSymbol(String s) {
        return containsCharType(s, "symbol");
    }

    /**
     * Función genérica para verificar si una cadena contiene un tipo
     * específico de carácter.
     * Evita repetir bucles en las funciones hasX().
     *
     * @param s    cadena a analizar.
     * @param type tipo de carácter: "digit", "lower", "upper", "symbol".
     * @return {@code true} si encuentra al menos un carácter del tipo solicitado.
     */
    private static boolean containsCharType(String s, String type) {
        if (s == null) return false;

        for (int i = 0; i < s.length(); i++) {
            if (matchesType(s.charAt(i), type)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Determina si un carácter coincide con un tipo dado.
     *
     * @param c    carácter a evaluar.
     * @param type cadena que representa el tipo.
     * @return {@code true} si coincide, {@code false} si no.
     */
    private static boolean matchesType(char c, String type) {
        switch (type) {
            case "digit": return isDigit(c);
            case "lower": return isLower(c);
            case "upper": return isUpper(c);
            case "symbol": return isSymbol(c);
            default: return false;
        }
    }


    // ============================================================
    //   Funciones de análisis general
    // ============================================================

    /**
     * Verifica si la contraseña tiene al menos una longitud mínima.
     *
     * @param password  contraseña a evaluar.
     * @param minLength longitud mínima requerida.
     * @return {@code true} si es suficientemente larga.
     */
    public static boolean isLongEnough(String password, int minLength) {
        return password != null && password.length() >= minLength;
    }

    /**
     * Cuenta cuántos tipos de caracteres distintos contiene una contraseña.
     * Tipos considerados:
     * <ul>
     *   <li>Minúsculas</li>
     *   <li>Mayúsculas</li>
     *   <li>Dígitos</li>
     *   <li>Símbolos</li>
     * </ul>
     *
     * @param password contraseña a analizar.
     * @return número de tipos presentes (0 a 4).
     */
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

    /**
     * Verifica si una cadena contiene exclusivamente letras.
     *
     * @param password cadena a evaluar.
     * @return {@code true} si solo contiene letras.
     */
    public static boolean isOnlyLetters(String password) {
        if (password == null || password.isEmpty()) return false;

        for (int i = 0; i < password.length(); i++) {
            if (!isLetter(password.charAt(i))) {
                return false;
            }
        }
        return true;
    }


    // ============================================================
    //   Clasificación de contraseñas
    // ============================================================

    /**
     * Clasifica una contraseña usando una longitud mínima por defecto (8).
     *
     * @param password contraseña a clasificar.
     * @return "DEBIL", "MEDIA", "FUERTE" o "INVALIDA".
     */
    public static String classifyPassword(String password) {
        return classifyPassword(password, 0);
    }

    /**
     * Clasifica una contraseña según:
     * <ul>
     *   <li>Longitud mínima</li>
     *   <li>Tipos de caracteres presentes</li>
     *   <li>Si contiene solo letras</li>
     * </ul>
     *
     * @param password  contraseña a evaluar.
     * @param minLength longitud mínima requerida.
     * @return categoría: "DEBIL", "MEDIA", "FUERTE" o "INVALIDA".
     */
    public static String classifyPassword(String password, int minLength) {
        if (password == null) return "INVALIDA";

        String clean = sanitizePassword(password);

        if (!isLongEnough(clean, minLength) || isOnlyLetters(clean)) {
            return "DEBIL";
        }

        int types = countCharacterTypes(clean);

        if (types >= 3) return "FUERTE";
        if (types >= 2) return "MEDIA";
        return "DEBIL";
    }


    // ============================================================
    //   Sanitización de entrada
    // ============================================================

    /**
     * Sanitiza una contraseña eliminando espacios innecesarios:
     * <ol>
     *   <li>Recorta espacios al inicio y al final</li>
     *   <li>Elimina espacios internos</li>
     * </ol>
     *
     * @param raw contraseña sin procesar.
     * @return contraseña saneada.
     */
    public static String sanitizePassword(String raw) {
        if (raw == null) return "";

        String trimmed = trimSpaces(raw);
        return removeInternalSpaces(trimmed);
    }

    /**
     * Elimina espacios al inicio y final de una cadena.
     *
     * @param s cadena de entrada.
     * @return cadena recortada.
     */
    public static String trimSpaces(String s) {
        if (s == null) return "";

        int start = findFirstNonSpaceIndex(s);
        int end = findLastNonSpaceIndex(s);

        if (start > end) return "";

        return substringManual(s, start, end + 1);
    }

    /**
     * Encuentra el índice del primer carácter no espacio.
     *
     * @param s cadena a analizar.
     * @return índice del primer carácter distinto de espacio.
     */
    private static int findFirstNonSpaceIndex(String s) {
        int i = 0;
        while (i < s.length() && isSpace(s.charAt(i))) i++;
        return i;
    }

    /**
     * Encuentra el índice del último carácter no espacio.
     *
     * @param s cadena a analizar.
     * @return índice del último carácter distinto de espacio.
     */
    private static int findLastNonSpaceIndex(String s) {
        int i = s.length() - 1;
        while (i >= 0 && isSpace(s.charAt(i))) i--;
        return i;
    }

    /**
     * Implementación manual de substring.
     *
     * @param s            cadena original.
     * @param start        índice inicial (incluido).
     * @param endExclusive índice final (excluido).
     * @return subcadena generada.
     */
    private static String substringManual(String s, int start, int endExclusive) {
        String result = "";
        for (int i = start; i < endExclusive; i++) {
            result += s.charAt(i);
        }
        return result;
    }

    /**
     * Elimina todos los espacios internos de una cadena.
     *
     * @param s cadena a procesar.
     * @return cadena sin espacios internos.
     */
    public static String removeInternalSpaces(String s) {
        return reduceSpaces(s, 0);
    }

    /**
     * Reduce grupos de espacios internos dejando solo un número mínimo permitido.
     *
     * @param text      cadena de entrada.
     * @param minSpaces mínimo de espacios consecutivos permitidos.
     * @return cadena con espacios reducidos.
     */
    public static String reduceSpaces(String text, int minSpaces) {
        if (text == null || text.isEmpty()) return "";

        String result = "";
        int spaces = 0;

        for (int i = 0; i < text.length(); i++) {
            if (!isSpace(text.charAt(i)) && spaces > minSpaces)
                spaces = 0;

            if (!isSpace(text.charAt(i)) || spaces < minSpaces)
                result += text.charAt(i);
            else
                spaces++;
        }

        return result;
    }
}
