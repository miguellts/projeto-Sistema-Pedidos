package sistema;

public class PagamentoBoleto implements IPagamento {
    public boolean processarPagamento(double valor) {
        if (valor < 1000.0){
            return true;
        } else {
            return false;
        }
    }
}
