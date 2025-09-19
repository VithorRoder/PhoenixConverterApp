package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.BannerPanelFinal;
import javax.swing.JPanel;

public class BannerTable extends TableBase {

    public BannerTable() {
        super();
        ShowList("banner");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new BannerPanelFinal(id, "banner");
    }
}
