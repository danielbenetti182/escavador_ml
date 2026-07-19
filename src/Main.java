public class Main {

    public static void main(String[] args) {
    ProdutoMonitorado marioKart = new ProdutoMonitorado("Mario Kart 8 Deluxe", "https://www.mercadolivre.com.br/mario-kart-8-deluxe-switch-midia-fisica/p/MLB6407334?pdp_filters=item_id%3AMLB4010417606&matt_tool=38524122&ua=hQuaOR1CWk6_jcw4ez1BRTnAKCaJ4bGjK4MTvcfxuyz8KFY#origin=share&sid=share&wid=MLB4010417606&action=copy", 299.9, 209.9, 15);
    ProdutoMonitorado zeldaBotw = new ProdutoMonitorado("Zelda Breath Of The Wild", "https://www.mercadolivre.com.br/the-legend-of-zelda-breath-of-the-wild-standard-edition-fisico/p/MLB6334852?pdp_filters=item_id%3AMLB4437904881&attributes=FORMAT%3AMLB6334852&matt_tool=38524122&ua=Y8irotXUBtNE1WWMYOd5GvR2tY3aCjipOX1aC5lIupZJvGY#origin=share&sid=share&wid=MLB4437904881&action=copy", 299.9, 282.9, 15);
    System.out.println(marioKartarioKart.estaEmPromocao());
    System.out.println(zeldaBotw.estaEmPromocao());
    }
}
