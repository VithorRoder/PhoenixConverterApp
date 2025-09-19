package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.RigidoDisplayPanelFinal;
import javax.swing.JPanel;

public class RigidoDisplayTable extends TableBase {

    public RigidoDisplayTable() {
        super();
        ShowList("rigido_display");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new RigidoDisplayPanelFinal(id, "rigido_display");
    }

}
