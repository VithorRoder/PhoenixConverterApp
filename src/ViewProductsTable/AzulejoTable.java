package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.AzulejoPanelFinal;
import javax.swing.JPanel;

public class AzulejoTable extends TableBase {

    public AzulejoTable() {
        super();
        ShowList("azulejo");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new AzulejoPanelFinal(id,"azulejo");
    }
}
