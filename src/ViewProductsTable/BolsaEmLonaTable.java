package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.BolsaEmLonaPanelFinal;
import javax.swing.JPanel;

public class BolsaEmLonaTable extends TableBase {

    public BolsaEmLonaTable() {
        super();
        ShowList("bolsa_em_lona");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new BolsaEmLonaPanelFinal(id, "bolsa_em_lona");
    }
}
