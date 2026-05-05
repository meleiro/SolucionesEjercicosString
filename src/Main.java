public class Main {

    public static void main(String[] args) {

        informacionString("Jacinto");

        recorrerString("Programacion");

        contarVocales("murcielago");

        compararPalabras("Hola", "hola");

        invertirPalabra("Java");

        buscarLetra("programacion", 'a');

        extraerPartes();

        limpiarYTransformar();

        comprobarPalindromo("reconocer");
        comprobarPalindromo("java");

        contarPalabras("Java es un lenguaje potente");

        ocultarVocales("programacion");

        validarContrasena("Java1234");
        validarContrasena("java");
    }

    // Ejercicio 1
    public static void informacionString(String nombre) {
        System.out.println("\nEjercicio 1");

        System.out.println("Nombre: " + nombre);
        System.out.println("Longitud: " + nombre.length());
        System.out.println("Primera letra: " + nombre.charAt(0));
        System.out.println("Última letra: " + nombre.charAt(nombre.length() - 1));
    }

    // Ejercicio 2
    public static void recorrerString(String palabra) {
        System.out.println("\nEjercicio 2");

        for (int i = 0; i < palabra.length(); i++) {
            System.out.println(palabra.charAt(i));
        }
    }

    // Ejercicio 3
    public static void contarVocales(String palabra) {
        System.out.println("\nEjercicio 3");

        int contador = 0;
        palabra = palabra.toLowerCase();

        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);

            if (letra == 'a' || letra == 'e' || letra == 'i'
                    || letra == 'o' || letra == 'u') {
                contador++;
            }
        }

        System.out.println("\"" + palabra + "\" tiene " + contador + " vocales");
    }

    // Ejercicio 4
    public static void compararPalabras(String palabra1, String palabra2) {
        System.out.println("\nEjercicio 4");

        System.out.println("equals → " + palabra1.equals(palabra2));
        System.out.println("equalsIgnoreCase → " + palabra1.equalsIgnoreCase(palabra2));
    }

    // Ejercicio 5
    public static String invertirPalabra(String palabra) {
        System.out.println("\nEjercicio 5");

        String invertida = "";

        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }

        System.out.println(palabra + " → " + invertida);
        return invertida;
    }

    // Ejercicio 6
    public static void buscarLetra(String palabra, char letraBuscada) {
        System.out.println("\nEjercicio 6");

        int contador = 0;

        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letraBuscada) {
                contador++;
            }
        }

        System.out.println("La letra '" + letraBuscada + "' aparece " + contador + " veces");
    }

    // Ejercicio 7
    public static void extraerPartes() {
        System.out.println("\nEjercicio 7");

        String texto = "Java es genial";

        String parte1 = texto.substring(0, 4);
        String parte2 = texto.substring(5, 7);
        String parte3 = texto.substring(8);

        System.out.println(parte1);
        System.out.println(parte2);
        System.out.println(parte3);
    }

    // Ejercicio 8
    public static void limpiarYTransformar() {
        System.out.println("\nEjercicio 8");

        String texto = " hola mundo ";

        texto = texto.trim();
        texto = texto.replace("mundo", "Java");
        texto = texto.toUpperCase();

        System.out.println(texto);
    }

    // Ejercicio 9
    public static void comprobarPalindromo(String palabra) {
        System.out.println("\nEjercicio 9");

        String invertida = "";

        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }

        if (palabra.equalsIgnoreCase(invertida)) {
            System.out.println(palabra + " → sí es palíndromo");
        } else {
            System.out.println(palabra + " → no es palíndromo");
        }
    }

    // Ejercicio 10
    public static void contarPalabras(String frase) {
        System.out.println("\nEjercicio 10");

        String[] palabras = frase.split(" ");

        System.out.println("La frase tiene " + palabras.length + " palabras");
    }

    // Ejercicio 11
    public static void ocultarVocales(String palabra) {
        System.out.println("\nEjercicio 11");

        String resultado = "";

        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i);
            char letraMinuscula = Character.toLowerCase(letra);

            if (letraMinuscula == 'a' || letraMinuscula == 'e'
                    || letraMinuscula == 'i' || letraMinuscula == 'o'
                    || letraMinuscula == 'u') {
                resultado += "*";
            } else {
                resultado += letra;
            }
        }

        System.out.println(palabra + " → " + resultado);
    }

    // Ejercicio 12
    public static void validarContrasena(String contrasena) {
        System.out.println("\nEjercicio 12");

        boolean tieneLongitud = contrasena.length() >= 8;
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;

        for (int i = 0; i < contrasena.length(); i++) {
            char caracter = contrasena.charAt(i);

            if (Character.isUpperCase(caracter)) {
                tieneMayuscula = true;
            }

            if (Character.isDigit(caracter)) {
                tieneNumero = true;
            }
        }

        if (tieneLongitud && tieneMayuscula && tieneNumero) {
            System.out.println(contrasena + " → contraseña válida");
        } else {
            System.out.println(contrasena + " → contraseña no válida");
        }
    }
}