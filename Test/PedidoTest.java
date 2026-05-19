package padroescomportamentais.memento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PedidoTest {

    @Test
    void deveRestaurarEstadoPedido(){

        Pedido pedido = new Pedido();

        pedido.setEstado(
                PedidoEstadoEmAnalise.getInstance()
        );

        pedido.setEstado(
                PedidoEstadoAguardandoPagamento.getInstance()
        );

        pedido.setEstado(
                PedidoEstadoFinalizado.getInstance()
        );

        pedido.restauraEstado(1);

        assertEquals(
                "Aguardando pagamento",
                pedido.getEstado().getNomeEstado()
        );

    }

    @Test
    void deveRetornarErroIndiceInvalido(){

        try{

            Pedido pedido = new Pedido();

            pedido.restauraEstado(0);

            fail();

        }catch (IllegalArgumentException e){

            assertEquals(
                    "Índice inválido",
                    e.getMessage()
            );

        }

    }

}