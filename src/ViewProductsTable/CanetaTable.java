package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.CanetaPanelFinal;
import javax.swing.JPanel;

public class CanetaTable extends TableBase {

    public CanetaTable() {
        super();
        ShowList("caneta");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new CanetaPanelFinal(id, "caneta");
    }
}
