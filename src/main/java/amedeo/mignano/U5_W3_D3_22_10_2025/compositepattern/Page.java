package amedeo.mignano.U5_W3_D3_22_10_2025.compositepattern;

public class Page implements BookComponent{
    private String content;

    public Page(String content) {
        this.content = content;
    }

    @Override
    public void print() {
        // stampo la singola pagina
        System.out.println("Pagina: " + content);
    }

    @Override
    public int getPageCount() {
        return 1;
    }
}
