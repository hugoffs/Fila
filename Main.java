public class Main {
    public static void main(String[] args)
    {
        Fila fila = new Fila(5);
        fila.insere(1);
        fila.insere(2);
        fila.insere(3);
        fila.imprimir();
        fila.remover();
        fila.imprimir();
    }
}
