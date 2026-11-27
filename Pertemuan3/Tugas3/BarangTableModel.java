package Pertemuan3.Tugas3;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {

    private final String[] kolom = {
        "Kode",
        "Nama",
        "Kategori",
        "Jumlah",
        "Harga",
        "Persediaan"
    };

    private final List<Barang> data = new ArrayList<>();

    public void tambahBarang(Barang barang) {
        data.add(barang);
        int baris = data.size() - 1;
        fireTableRowsInserted(baris, baris);
    }

    public void ubahBarang(int barisModel, Barang barangBaru) {
        data.set(barisModel, barangBaru);
        fireTableRowsUpdated(barisModel, barisModel);
    }

    public void hapusBarang(int barisModel) {
        data.remove(barisModel);
        fireTableRowsDeleted(barisModel, barisModel);
    }

    public Barang getBarang(int barisModel) {
        return data.get(barisModel);
    }

    public int getJumlahData() {
        return data.size();
    }

    public boolean kodeSudahAda(String kode) {
        for (Barang barang : data) {
            if (barang.getKode().equalsIgnoreCase(kode.trim())) {
                return true;
            }
        }

        return false;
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
    public Class<?> getColumnClass(int column) {
        switch (column) {
            case 0:
            case 1:
            case 2:
                return String.class;

            case 3:
                return Integer.class;

            case 4:
            case 5:
                return Double.class;

            default:
                throw new IndexOutOfBoundsException(
                        "Kolom tidak dikenal: " + column);
        }
    }

    @Override
    public Object getValueAt(int row, int column) {
        Barang barang = data.get(row);

        switch (column) {
            case 0:
                return barang.getKode();

            case 1:
                return barang.getNama();

            case 2:
                return barang.getKategori();

            case 3:
                return barang.getJumlah();

            case 4:
                return barang.getHarga();

            case 5:
                return barang.getPersediaan();

            default:
                throw new IndexOutOfBoundsException(
                        "Kolom tidak dikenal: " + column);
        }
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        return false;
    }
}