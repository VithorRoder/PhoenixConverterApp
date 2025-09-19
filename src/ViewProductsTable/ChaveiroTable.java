package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.ChaveiroPanelFinal;
import javax.swing.JPanel;

public class ChaveiroTable extends TableBase {

    public ChaveiroTable() {
        super();
        ShowList("chaveiro");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new ChaveiroPanelFinal(id, "chaveiro");
    }
}
