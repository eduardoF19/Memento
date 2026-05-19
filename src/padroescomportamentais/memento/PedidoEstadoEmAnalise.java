package padroescomportamentais.memento;

public class PedidoEstadoEmAnalise
        implements PedidoEstado {

    private PedidoEstadoEmAnalise(){}

    private static PedidoEstadoEmAnalise instance =
            new PedidoEstadoEmAnalise();

    public static PedidoEstadoEmAnalise getInstance(){
        return instance;
    }

    public String getNomeEstado(){
        return "Em análise";
    }
}