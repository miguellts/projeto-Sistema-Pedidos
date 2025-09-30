package sistema;

public class ItemPedido {
    private Produto produto;
    private int quantidade;

public ItemPedido (Produto produto, int quantidade) {
    this.produto = produto;
    this.quantidade = quantidade;
}

public Produto getProduto(){
    return produto;
}

public int getQuantidade(){
    return quantidade;
}

public double getSubtotal(){
    return produto.getPreco() * quantidade;//
}

public void setProduto(Produto produto){
    this.produto = produto;
}

public void setQuantidade(int quantidade){
    this.quantidade = quantidade;
}
}
