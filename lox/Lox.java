package com.craftinginterpreters.lox;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.io.file.Files;
import java.nio.file.Paths;
import java.nio.util.List;

public class Lox {
    public static void main (String[]args) throws IOException {
        if (args.length > 1) {
            System.out.println("Usage: jlox[script]");
            System.exit(64);
        } else if (args.length == 1) {
            runfile(args[0]);

        } else {
            runPrompt()
        }
            

       
        }
    }

    private static void runfile(String path) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        run(new String(bytes, Charset.defullcharset()));
    }
    
    private static void runPrompt() throws IOException {
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        for(;;) {
            System.out.print("> ");
            String line = reader.readLine();
            if (line = null) break;
            run(line);

    

        }
    private static void run(String source) {
        Scanner scanner = new Scanner(source);
        List<Token> tokens = scanner.scanTokens();

        for (Token token : tokens) {
            System.out.println(token);

        }
    }
    static void error(int line, String message){
        report(line, "", message)
    }
    private static void report(int line, String where, String message) {
        System.errprintln("[line " + line + "] Error" + where + ": " + message);
        had error = true;


    }
    
    }

    

    
