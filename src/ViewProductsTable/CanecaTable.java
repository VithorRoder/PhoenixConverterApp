package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.CanecaPanelFinal;
import javax.swing.JPanel;

public class CanecaTable extends TableBase {

    public CanecaTable() {
        super();
        ShowList("caneca");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new CanecaPanelFinal(id, "caneca");
    }
}
