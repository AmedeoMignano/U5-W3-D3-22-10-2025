package amedeo.mignano.U5_W3_D3_22_10_2025.compositepattern;

import java.util.ArrayList;
import java.util.List;

public class Book implements BookComponent{
    private String title;
    private double price;
    private List<String> authors = new ArrayList<>();
    private List<BookComponent> components = new ArrayList<>();

    public Book(String title, int price) {
        this.title = title;
        this.price = price;
    }

    public void addAuthor(String author){
        authors.add(author);
    }
    public void addComponent(BookComponent component){
        components.add(component);
    }

    @Override
    public void print() {
        System.out.println("Title: " + title);
        System.out.println("Price " + price);
        System.out.println("Autori:");
        authors.forEach(System.out::println);
        for(BookComponent child : components){
            child.print();
        }
    }

    @Override
    public int getPageCount() {
        int total = 0;
        for (BookComponent component : components) {
            total += component.getPageCount();
        }
        return total;
    }
}
