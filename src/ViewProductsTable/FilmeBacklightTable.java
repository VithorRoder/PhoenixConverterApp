package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.FilmeBacklightPanelFinal;
import javax.swing.JPanel;

public class FilmeBacklightTable extends TableBase {

    public FilmeBacklightTable() {
        super();
        ShowList("filme_backlight");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new FilmeBacklightPanelFinal(id, "filme_backlight");
    }
}
