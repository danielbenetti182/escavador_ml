public class ProdutoMonitorado {
    String nome;
    String linkProduto;
    double precoMedioMercado;
    double precoAtual;
    double percentualDescontoMinimo;

    public ProdutoMonitorado(String nome, String linkProduto, double precoMedioMercado, double precoAtual, double percentualDescontoMinimo) {
        this.nome = nome;
        this.linkProduto = linkProduto;
        this.precoMedioMercado = precoMedioMercado;
        this.precoAtual = precoAtual;
        this.percentualDescontoMinimo = percentualDescontoMinimo;
    }

    public boolean estaEmPromocao() {
            /*comparando valores da página do ML e o
              que é considerado desconto*/
        double valorDesconto;
        double percentualDesconto;
        valorDesconto = precoMedioMercado - precoAtual;
        percentualDesconto =  (valorDesconto/precoMedioMercado) * 100;
        return percentualDesconto >= percentualDescontoMinimo;
        }
    }

