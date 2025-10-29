package sorveteria.state;

public abstract class EstadoPedido {

    public abstract String getNomeEstado();

    public boolean receberPedido(PedidoSorvete pedido) {
        return false; // Por padrão, não pode receber se já está em outro estado
    }

    public boolean prepararPedido(PedidoSorvete pedido) {
        return false; // Por padrão, não pode preparar
    }

    public boolean marcarProntoParaEntrega(PedidoSorvete pedido) {
        return false; // Por padrão, não pode marcar como pronto
    }

    public boolean entregarPedido(PedidoSorvete pedido) {
        return false; // Por padrão, não pode entregar
    }

    public boolean cancelarPedido(PedidoSorvete pedido) {
        return false; // Por padrão, não pode cancelar diretamente de qualquer estado
    }
}