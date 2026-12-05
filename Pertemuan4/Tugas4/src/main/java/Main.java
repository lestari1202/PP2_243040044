
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main extends JFrame {

    private final BarangDao dao = new BarangDao();
    private final BarangTableModel tableModel = new BarangTableModel();

    private final JTextField txtKode = new JTextField(18);
    private final JTextField txtNama = new JTextField(24);
    private final JComboBox<String> cmbKategori = new JComboBox<>(
            new String[]{"Elektronik", "ATK", "Furniture", "Peralatan", "Lainnya"});
    private final JTextField txtJumlah = new JTextField(10);
    private final JTextField txtHarga = new JTextField(14);
    private final JTextField txtCari = new JTextField(20);

    private final JButton btnTambah = new JButton("Tambah");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnBersihkan = new JButton("Bersihkan");
    private final JButton btnCari = new JButton("Cari");
    private final JButton btnTampilkanSemua = new JButton("Tampilkan Semua");

    private final JTable tblBarang = new JTable(tableModel);
    private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.of("id", "ID"));

    private String kodeTerpilih = null;

    public Main() {
        super("Inventaris Barang - Tugas 4 (JDBC)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(860, 560);
        setLocationRelativeTo(null);

        initLayout();
        initListeners();
        muatDataAwal();
    }

    private void initLayout() {
        JPanel panelAtas = new JPanel(new BorderLayout(8, 8));
        panelAtas.setBorder(BorderFactory.createEmptyBorder(10, 10, 6, 10));

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(BorderFactory.createTitledBorder("Data Barang"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panelForm.add(new JLabel("Kode Barang"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panelForm.add(txtKode, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panelForm.add(new JLabel("Nama Barang"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panelForm.add(txtNama, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panelForm.add(new JLabel("Kategori"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panelForm.add(cmbKategori, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panelForm.add(new JLabel("Jumlah"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panelForm.add(txtJumlah, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE; gbc.weightx = 0;
        panelForm.add(new JLabel("Harga"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1.0;
        panelForm.add(txtHarga, gbc);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 4));
        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        panelCari.setBorder(BorderFactory.createTitledBorder("Pencarian (Kode / Nama)"));
        panelCari.add(new JLabel("Kata Kunci:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnTampilkanSemua);

        JPanel panelFormDanTombol = new JPanel(new BorderLayout(4, 4));
        panelFormDanTombol.add(panelForm, BorderLayout.CENTER);
        panelFormDanTombol.add(panelTombol, BorderLayout.SOUTH);

        panelAtas.add(panelFormDanTombol, BorderLayout.NORTH);
        panelAtas.add(panelCari, BorderLayout.SOUTH);

        tblBarang.setRowHeight(24);
        JScrollPane scrollPane = new JScrollPane(tblBarang);

        setLayout(new BorderLayout());
        add(panelAtas, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initListeners() {
        btnTambah.addActionListener(e -> aksiTambah());
        btnUbah.addActionListener(e -> aksiUbah());
        btnHapus.addActionListener(e -> aksiHapus());
        btnBersihkan.addActionListener(e -> bersihkanForm());
        btnCari.addActionListener(e -> aksiCari());
        btnTampilkanSemua.addActionListener(e -> {
            txtCari.setText("");
            muatDataTabel();
        });

        tblBarang.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int barisDipilih = tblBarang.getSelectedRow();
                if (barisDipilih >= 0) {
                    int modelRow = tblBarang.convertRowIndexToModel(barisDipilih);
                    Barang terpilih = tableModel.getBarang(modelRow);
                    kodeTerpilih = terpilih.getKode();
                    txtKode.setText(terpilih.getKode());
                    txtNama.setText(terpilih.getNama());
                    cmbKategori.setSelectedItem(terpilih.getKategori());
                    txtJumlah.setText(String.valueOf(terpilih.getJumlah()));
                    txtHarga.setText(formatAngkaPolos(terpilih.getHarga()));
                }
            }
        });
    }

    private String formatAngkaPolos(double nilai) {
        if (nilai == Math.rint(nilai)) {
            return String.valueOf((long) nilai);
        }
        return String.valueOf(nilai);
    }

    private Barang ambilBarangDariForm() {
        String kode = txtKode.getText();
        String nama = txtNama.getText();
        String kategori = (String) cmbKategori.getSelectedItem();

        String rawJumlah = txtJumlah.getText().trim();
        String rawHarga = txtHarga.getText().trim();

        if (rawJumlah.isEmpty()) {
            throw new IllegalArgumentException("Jumlah tidak boleh kosong.");
        }
        if (rawHarga.isEmpty()) {
            throw new IllegalArgumentException("Harga tidak boleh kosong.");
        }

        int jumlah;
        try {
            jumlah = Integer.parseInt(rawJumlah);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Jumlah harus berupa bilangan bulat.");
        }

        double harga;
        try {
            harga = Double.parseDouble(rawHarga.replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Harga harus berupa angka yang valid.");
        }

        return new Barang(kode, nama, kategori, jumlah, harga);
    }

    private void muatDataAwal() {
        try {
            tableModel.setData(dao.muatSemua());
        } catch (IllegalStateException ex) {
            tampilkanErrorKonfigurasi(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanErrorSql(ex);
        }
    }

    private void muatDataTabel() {
        try {
            tableModel.setData(dao.muatSemua());
        } catch (IllegalStateException ex) {
            tampilkanErrorKonfigurasi(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanErrorSql(ex);
        }
    }

    private void aksiTambah() {
        try {
            Barang baru = ambilBarangDariForm();
            dao.tambah(baru);
            muatDataTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(
                    this,
                    "Barang berhasil ditambahkan.\nTotal Persediaan: " + formatRupiah.format(baru.getPersediaan()),
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            tampilkanPeringatanValidasi(ex.getMessage());
        } catch (IllegalStateException ex) {
            tampilkanErrorKonfigurasi(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanErrorSql(ex);
        }
    }

    private void aksiUbah() {
        if (kodeTerpilih == null || kodeTerpilih.trim().isEmpty()) {
            tampilkanPeringatanValidasi("Pilih baris barang pada tabel terlebih dahulu sebelum mengubah.");
            return;
        }
        try {
            Barang diperbarui = ambilBarangDariForm();
            dao.ubah(kodeTerpilih, diperbarui);
            muatDataTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(
                    this,
                    "Data barang berhasil diperbarui.",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalArgumentException ex) {
            tampilkanPeringatanValidasi(ex.getMessage());
        } catch (IllegalStateException ex) {
            tampilkanErrorKonfigurasi(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanErrorSql(ex);
        }
    }

    private void aksiHapus() {
        String targetKode = (kodeTerpilih != null && !kodeTerpilih.trim().isEmpty())
                ? kodeTerpilih
                : txtKode.getText().trim();

        if (targetKode.isEmpty()) {
            tampilkanPeringatanValidasi("Pilih baris barang pada tabel atau isi Kode Barang yang akan dihapus.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus barang dengan kode \"" + targetKode + "\"?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            dao.hapus(targetKode);
            muatDataTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(
                    this,
                    "Data barang berhasil dihapus.",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IllegalStateException ex) {
            tampilkanErrorKonfigurasi(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanErrorSql(ex);
        }
    }

    private void aksiCari() {
        try {
            tableModel.setData(dao.cariByKodeAtauNama(txtCari.getText()));
        } catch (IllegalStateException ex) {
            tampilkanErrorKonfigurasi(ex.getMessage());
        } catch (SQLException ex) {
            tampilkanErrorSql(ex);
        }
    }

    private void bersihkanForm() {
        txtKode.setText("");
        txtNama.setText("");
        cmbKategori.setSelectedIndex(0);
        txtJumlah.setText("");
        txtHarga.setText("");
        kodeTerpilih = null;
        tblBarang.clearSelection();
        txtKode.requestFocusInWindow();
    }

    private void tampilkanPeringatanValidasi(String pesan) {
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Validasi Input",
                JOptionPane.WARNING_MESSAGE);
    }

    private void tampilkanErrorKonfigurasi(String pesan) {
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Kesalahan Konfigurasi",
                JOptionPane.ERROR_MESSAGE);
    }

    private void tampilkanErrorSql(SQLException ex) {
        String sqlState = (ex.getSQLState() != null) ? ex.getSQLState() : "-";
        int errorCode = ex.getErrorCode();
        String pesan = "Operasi basis data gagal. Periksa koneksi, environment variable, dan izin akun.\n"
                     + "SQLState: " + sqlState + " | Kode Error: " + errorCode;
        JOptionPane.showMessageDialog(
                this,
                pesan,
                "Kesalahan Basis Data",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}