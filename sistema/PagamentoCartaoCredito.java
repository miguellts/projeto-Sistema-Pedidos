package sistema;

public class PagamentoCartaoCredito implements IPagamento {
    public boolean processarPagamento(double valor) {
        if(valor < 200.0){
            return true;
        }
        else {
            return false;
        }
    }
}