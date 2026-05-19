package padroescomportamentais.memento;

public class PedidoEstadoFinalizado
        implements PedidoEstado {

    private PedidoEstadoFinalizado(){}

    private static PedidoEstadoFinalizado instance =
            new PedidoEstadoFinalizado();

    public static PedidoEstadoFinalizado getInstance(){
        return instance;
    }

    public String getNomeEstado(){
        return "Finalizado";
    }
}