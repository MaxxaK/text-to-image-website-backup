package com.example.renderer.core;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TextLoader {
    //legacy methods for loading text from file paths
    public static List<String> loadText(String path){
        try {
            String text = Files.readString(Paths.get(path));
            return Arrays.asList(text.split("\\s+"));
        } catch (IOException e) {
            throw new RuntimeException("could not load text file" + path);
        }
    }

    public static List<String> loadInputText(String input){
        return splitToWords(input);
    }

    public static List<String> loadTextAsChar(String path){
        try {
            String text = Files.readString(Paths.get(path));
            return Arrays.asList(text.split(""));
        } catch (IOException e) {
            throw new RuntimeException("could not load text file" + path);
        }
    }

    public static List<String>loadInputTextAsChar(String input){
        return splitToChar(input);
    }

    private static List<String> splitToWords(String input){
        String[] tokens = input.split("\\s+");
        return Arrays.asList(tokens);
    }

    private static List<String> splitToChar(String input){
        List<String> chars = new ArrayList<>();
        for(char c : input.toCharArray()){
            chars.add(String.valueOf(c));
        }
        return chars;
    }

    //used methods
    public static List<String> byWord(String input) {
        return Arrays.stream(input.split("\\s+"))
            .filter(s -> !s.isBlank())
            .toList();
    }

    public static List<String> byCharacter(String input) {
        return input.chars()
            .mapToObj(c -> String.valueOf((char) c))
            .filter(s -> !s.isBlank())
            .toList();
    }
}
