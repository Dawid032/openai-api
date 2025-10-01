package org.example;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) throws IOException, URISyntaxException {

        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.println("Wybierz opcję: ");
            System.out.println("1. Wyświetl produkty");
            System.out.println("2. Dodaj produkt");
            System.out.println("3. Usuń produkt");
            System.out.println("4. Daj mi trzy pomysły na śniadania");
            System.out.println("5. Daj mi trzy pomysły na obiady");
            System.out.println("6. Poleć mi zdrowe produkty, które moge kupić");
            System.out.println("7. Koniec");

            int choice = Integer.parseInt(scanner.nextLine());
            ProductManager productManager = new ProductManager();
            ChatGPTHelper chatGPTHelper = new ChatGPTHelper();

            switch(choice){
                case 1 -> {
                    System.out.println("Produkty: ");
                    productManager.getAllProducts().forEach(System.out::println);
                }
                case 2 -> {
                    System.out.println("Jaki produkt chcesz dodać?");
                   String product = scanner.nextLine();
                   productManager.addProduct(product);
                }
                case 3 -> {
                    System.out.println("Jaki produkt chcesz usunąć?");
                    String product = scanner.nextLine();
                    productManager.removeProduct(product);
                }
                case 4 -> {
                    System.out.println("Pomysły na śniadanie od ChatGPT: ");
                    String breakfastIdea = chatGPTHelper.getBreakfastIdea(productManager.getAllProducts());
                    System.out.println(breakfastIdea);
                }
                case 5 -> {
                    System.out.println("Pomysły na obiad od ChatGPT: ");
                    String lunchIdea = chatGPTHelper.getLaunchIdea(productManager.getAllProducts());
                    System.out.println(lunchIdea);
                }
                case 6 -> {
                    System.out.println("Zdrowe produkty, które poleca ChatGPT:");
                    String recommendation =  chatGPTHelper.getHealthyProductsRecommendation(productManager.getAllProducts());
                    System.out.println(recommendation);
                }
                case 7 -> {
                    System.out.println("Dzieki, do zobaczenia!");
                    System.exit(0);
                }
            }
        }

    }
}