package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.BonePanelFinal;
import javax.swing.JPanel;

public class BoneTable extends TableBase {

    public BoneTable() {
        super();
        ShowList("bone");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new BonePanelFinal(id, "bone");
    }
}
