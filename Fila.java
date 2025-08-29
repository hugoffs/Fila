class Fila
{
    private int primeiro ;
    private int fim;  
    private int[] dados;
    private int tamanho;

    public Fila(int tamanho)
    {
        this.primeiro = 0;
        this.fim = 0;
        this.tamanho = tamanho;
        this.dados = new int[tamanho];
    }

    private boolean cheia()
    {
        return (fim + 1) % tamanho == primeiro;
    }

    private boolean vazia()
    {
        return primeiro == fim;
    }
    
    public void insere(int E)
    {
        if(!cheia())
        {
            dados[fim] = E;
            fim = (fim + 1) % tamanho;
            System.out.println("Elemento inserido: " + E);
        }
    }

    public void remover()
    {
        if(!vazia())
        {
            System.out.println("Elemento removido: " + dados[primeiro]);
            primeiro = (primeiro + 1) % tamanho;
        }
    }

    public void imprimir()
    {
        if(!vazia())
        {
            System.out.print("Elementos na fila: ");
            for (int i = primeiro; i != fim; i = (i + 1) % tamanho)
            {
                System.out.print(dados[i] + " ");
            }
            System.out.print("\n");
        }
    }
}