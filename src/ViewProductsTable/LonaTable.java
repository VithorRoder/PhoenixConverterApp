package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.LonaPanelFinal;
import javax.swing.JPanel;

public class LonaTable extends TableBase {

    public LonaTable() {
        super();
        ShowList("lona");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new LonaPanelFinal(id, "lona");
    }
}
