package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.RigidoAcrilicoPanelFinal;
import javax.swing.JPanel;

public class RigidoAcrilicoTable extends TableBase {

    public RigidoAcrilicoTable() {
        super();
        ShowList("rigido_acrilico");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new RigidoAcrilicoPanelFinal(id, "rigido_acrilico");
    }
}
