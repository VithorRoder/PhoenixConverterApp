package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.CopoTermicoPanelFinal;
import javax.swing.JPanel;

public class CopoTermicoTable extends TableBase {

    public CopoTermicoTable() {
        super();
        ShowList("copo_termico");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new CopoTermicoPanelFinal(id, "copo_termico");
    }
}
