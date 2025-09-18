package org.example;

import org.example.service.WordCountService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a URL:");
        String url = scanner.nextLine();

        System.out.println("Digite a frase:");
        String phrase = scanner.nextLine();

        WordCountService service = new WordCountService();
        service.process(url, phrase);

        scanner.close();

    }
}
