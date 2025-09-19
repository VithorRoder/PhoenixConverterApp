package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.AdesivoPanelFinal;
import javax.swing.JPanel;

public class AdesivoTable extends TableBase {

    public AdesivoTable() {
        super();
        ShowList("adesivo");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new AdesivoPanelFinal(id, "adesivo");
    }
}
