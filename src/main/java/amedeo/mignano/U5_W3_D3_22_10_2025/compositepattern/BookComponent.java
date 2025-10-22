package amedeo.mignano.U5_W3_D3_22_10_2025.compositepattern;
// creo un'interfaccia comune a tutti gli elementi del libro
// questa avrà 2 metodi uno per printare(pagine, libro, sezioni ecc..) e una per prendere il numero delle pagine
public interface BookComponent {
    public void print();
    public int getPageCount();
}
