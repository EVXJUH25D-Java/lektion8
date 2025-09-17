package me.code.exercises;

// 2. Skapa en egen exception klass och skriv om funktionen från förra övningen så att klassen används vid minst ett av felen (exempelvis ArrayTooSmallException)
public class InvalidArrayElementException extends Exception {

    public InvalidArrayElementException(String message) {
        super(message);
    }
}
