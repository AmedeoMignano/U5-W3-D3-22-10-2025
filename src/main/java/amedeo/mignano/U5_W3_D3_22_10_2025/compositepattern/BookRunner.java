package amedeo.mignano.U5_W3_D3_22_10_2025.compositepattern;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BookRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        Book book = new Book("Design Patterns in Java", 30);
        book.addAuthor("Guido La Vespa");

        Page p1 = new Page("Introduzione");
        Page p2 = new Page("Cos'è il Composite Pattern");

        Section s1 = new Section("Capitolo 1");
        s1.addComponent(p1);
        s1.addComponent(p2);

        Section s2 = new Section("Capitolo 2");
        s2.addComponent(new Page("Esempi pratici"));
        s2.addComponent(new Page("Vantaggi e svantaggi"));

        book.addComponent(s1);
        book.addComponent(s2);

        book.print();
        System.out.println("Totale pagine: " + book.getPageCount());
    }
}
