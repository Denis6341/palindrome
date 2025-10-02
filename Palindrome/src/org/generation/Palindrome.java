package org.generation;

public class Palindrome {

    public boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }
        
        /*
         * Necesitamos normalizar el texto de entrada
         * .toLowerCase() convierte las letras a minúsculas
         * .replace(" ", "") quita todos los espacios -> remplaza por cadenas vacías
         */
        String normalizeText = text.toLowerCase().replace(" ", "");

        /*
         * Creamos otra cadena con el texto al reverso
         * StringBuilder clase para editar o construir cadenas de forma eficiente
         * .reverse() invierte la cadena
         * .toString() convierte de nuevo a string
         */
        String reversedText = new StringBuilder(normalizeText).reverse().toString();

        //.equals() compara normalizeText con reversedText
        return normalizeText.equals(reversedText);
    }
}
