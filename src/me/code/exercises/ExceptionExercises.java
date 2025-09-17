package me.code.exercises;

public class ExceptionExercises {

    public static void run() {
        try {
            //sumArrayOfNumbers(null);
            sumArrayOfNumbers(new int[]{
                    1, 2, 3, 4, 5, 6, 7, 8, 9, -8
            });
        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
    1. Skriv en funktion som tar in en array med 10 tal och returnerar summan. Kasta (använd existerande klasser) fel om:
        Arrayen är null
        Arrayen inte innehåller 10 element
        Arrayen innehåller ett eller flera negativa tal
     */
    private static int sumArrayOfNumbers(int[] numbers)
            throws NullPointerException, InvalidArrayElementException, IllegalArgumentException
    {
        if (numbers == null) {
            throw new NullPointerException("Numbers may not be null");
        }

        if (numbers.length != 10) {
            throw new IllegalArgumentException("Numbers must be a length of 10");
        }

        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            int num = numbers[i];
            if (num < 0) {
                // 2. Skapa en egen exception klass och skriv om funktionen från förra övningen så att klassen används vid minst ett av felen (exempelvis ArrayTooSmallException)
                throw new InvalidArrayElementException("Numbers may not contain negative numbers");
            }

            sum += num;
        }

        return sum;
    }
}
