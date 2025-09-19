package ViewProductsPanelFinal;

import ViewProductsBase.PanelBaseUnd;

public class BonePanelFinal extends PanelBaseUnd {

    public BonePanelFinal(int id, String nomeTable) {
        super(id, nomeTable);
        carregarDadosDoBanco(id, "bone");
        setPrecoMin(id, "bone");
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/png/Bone.png")));
    }
}
