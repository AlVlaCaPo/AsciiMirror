package asciimirror;

import java.io.File;
import java.nio.file.Files;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the file path:");
        String path = scanner.nextLine();
        List<String> listASCII;
        try{
            //Read the file
            File txt = new File(path);
            listASCII = Files.readAllLines(txt.toPath());
            //Get the length of the longest string
            int maxlength = listASCII.stream()
                    .mapToInt(String::length)
                    .max()
                    .orElse(0);
            //Replace the strings with the same length with spaces
            listASCII.replaceAll(line -> line.length() < maxlength
                    ? line + " ".repeat(maxlength - line.length())
                    : line);
            //Print the result
            listASCII.forEach(line -> System.out.println(line + " | " + reverseLine(line)));


        }catch (Exception e){
            System.out.println("File not found");
        }
    }

    private static String reverseLine(String line){

        Map<Character, Character> swaps = Map.of(
                '<', '>', '>', '<',
                '[', ']', ']', '[',
                '{', '}', '}', '{',
                '(', ')', ')', '(',
                '\\', '/', '/', '\\'
        );
        StringBuilder sb = new StringBuilder();
        for(char c:line.toCharArray()){
            sb.append(swaps.getOrDefault(c, c));
        }
        return sb.reverse().toString();

    }

}