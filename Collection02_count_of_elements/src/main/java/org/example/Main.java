package org.example;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String[] array = {"bar", "foo", "bazz", "foo"};
        System.out.println(arrayToMap(array));

    }

    public static <T> Map<T, Integer> arrayToMap(T[] inputArray) {
        Map<T, Integer> answerMap = new HashMap<>();
        for(T element : inputArray) {
            answerMap.put(element, answerMap.getOrDefault(element, 0) + 1);
        }
        return answerMap;
    }
}