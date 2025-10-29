package sorveteria.state;

public class EstadoPedidoEmPreparo extends EstadoPedido {

    private EstadoPedidoEmPreparo() {};
    private static EstadoPedidoEmPreparo instance = new EstadoPedidoEmPreparo();
    public static EstadoPedidoEmPreparo getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Em Preparo";
    }

    @Override
    public boolean marcarProntoParaEntrega(PedidoSorvete pedido) {
        pedido.setEstado(EstadoPedidoProntoParaEntrega.getInstance());
        return true;
    }

    @Override
    public boolean cancelarPedido(PedidoSorvete pedido) {
        pedido.setEstado(EstadoPedidoCancelado.getInstance());
        return true;
    }
}