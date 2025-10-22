package amedeo.mignano.U5_W3_D3_22_10_2025.compositepattern;

import java.util.ArrayList;
import java.util.List;

public class Section implements BookComponent{
    private String title;
    private List<BookComponent> children = new ArrayList<>();

    public Section(String title) {
        this.title = title;
    }
    // creo un metodo per aggiungere componenti
    public void addComponent(BookComponent component){
        children.add(component);
    }

    @Override
    public void print() {
        System.out.println("Title: " + title);
        for(BookComponent child : children){
            child.print();
        }

    }

    @Override
    public int getPageCount() {
        int total = 0;
        for(BookComponent child : children){
           total += child.getPageCount();
        }
        return total;
    }
}
