package ViewProductsTable;

import ViewProductsBase.TableBase;
import ViewProductsPanelFinal.CanvasPanelFinal;
import javax.swing.JPanel;

public class CanvasTable extends TableBase {

    public CanvasTable() {
        super();
        ShowList("canvas");
    }

    @Override
    protected JPanel createDetailPanel(int id) {
        return new CanvasPanelFinal(id, "canvas");
    }
}
