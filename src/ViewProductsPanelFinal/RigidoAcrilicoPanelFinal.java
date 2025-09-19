package ViewProductsPanelFinal;

import ViewProductsBase.PanelBaseMt2;

public class RigidoAcrilicoPanelFinal extends PanelBaseMt2 {

    public RigidoAcrilicoPanelFinal(int id, String nomeTable) {
        super(id, nomeTable);
        carregarDadosDoBanco(id, "rigido_acrilico");
        setPrecoMin(id, "rigido_acrilico");
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/png/RigidoAcrilico.png")));
    }

}
