
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {

    private final String[] kolom = {
        "Kode", "Nama", "Kategori", "Jumlah", "Harga", "Persediaan"
    };

    private final List<Barang> data = new ArrayList<>();

    public void setData(List<Barang> daftarBaru) {
        data.clear();

        if (daftarBaru != null) {
            data.addAll(daftarBaru);
        }

        fireTableDataChanged();
    }

    public Barang getBarang(int barisModel) {
        return data.get(barisModel);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolom[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Barang b = data.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return b.getKode();
            case 1:
                return b.getNama();
            case 2:
                return b.getKategori();
            case 3:
                return b.getJumlah();
            case 4:
                return b.getHarga();
            case 5:
                return b.getPersediaan();
            default:
                return "";
        }
    }
}
