package com.practice;

import java.lang.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        String prompt = "cbacabcab";

        char highestFrequentChar = findHighestFrequentChar(prompt);

        System.out.println(highestFrequentChar);
    }

    private static char findHighestFrequentChar(String prompt){
        char highestFrequentChar = 0;
        int n = prompt.length();
        Map<Character, Integer> freqMap = new HashMap<>();
        Character characterkey;
        int highestOccurance = 0;
        int currentOccurance;
        List<Character> uniqueCharList = new ArrayList<>();

        for(int i=0; i<n; ++i){
            characterkey = prompt.charAt(i);
            freqMap.put(characterkey, freqMap.getOrDefault(characterkey, 0) + 1);
            currentOccurance= freqMap.get(characterkey);
            if(currentOccurance > highestOccurance){
                highestOccurance = currentOccurance;
            }
        }

        for(Character character: freqMap.keySet()){
            if(freqMap.get(character) == highestOccurance){
                uniqueCharList.add(character);
            }
        }

        if(uniqueCharList.size() == 1){
            highestFrequentChar = uniqueCharList.get(0);
        }else{
            for(int i=0; i<n; ++i){
                if(uniqueCharList.contains(prompt.charAt(i))){
                    highestFrequentChar = prompt.charAt(i);
                    break;
                }
            }
        }

        System.out.println("Highest Frequency: " + highestOccurance);

        return highestFrequentChar;
    }
}