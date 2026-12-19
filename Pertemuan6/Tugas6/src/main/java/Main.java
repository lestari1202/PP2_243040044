
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

public class Main {

    private JFrame frame;
    private JTextField txtKode;
    private JTextField txtNama;
    private JTextField txtKategori;
    private JTextField txtJumlah;
    private JTextField txtHarga;
    private JTextField txtCari;

    private JComboBox<String> cmbKategori;

    private JTable tabel;
    private BarangTableModel tableModel;
    private BarangService service;

    private String kodeTerpilih = null;

    public Main() {
        String mode = System.getProperty("app.dao", "jdbc");

        BarangDAO dao;

        if ("memory".equalsIgnoreCase(mode)) {
            dao = new MemoryBarangDAO();
        } else {
            dao = new JdbcBarangDAO();
        }

        service = new BarangService(dao);

        buatTampilan();
        tampilkanSemua();
        isiKategori();
    }

    private void buatTampilan() {
        frame = new JFrame("Aplikasi Inventaris Barang");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(950, 650);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout(10, 10));

        // Form input barang
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 8, 8));
        panelForm.setBorder(
                javax.swing.BorderFactory.createTitledBorder("Form Data Barang"));

        txtKode = new JTextField();
        txtNama = new JTextField();
        txtKategori = new JTextField();
        txtJumlah = new JTextField();
        txtHarga = new JTextField();

        panelForm.add(new JLabel("Kode Barang"));
        panelForm.add(txtKode);

        panelForm.add(new JLabel("Nama Barang"));
        panelForm.add(txtNama);

        panelForm.add(new JLabel("Kategori"));
        panelForm.add(txtKategori);

        panelForm.add(new JLabel("Jumlah"));
        panelForm.add(txtJumlah);

        panelForm.add(new JLabel("Harga"));
        panelForm.add(txtHarga);

        // Tombol operasi
        JButton btnSimpan = new JButton("Simpan");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnBersihkan = new JButton("Bersihkan");

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        JPanel panelAtas = new JPanel(new BorderLayout(5, 5));
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        // Pencarian barang
        txtCari = new JTextField(25);
        JButton btnCari = new JButton("Cari");
        JButton btnSemua = new JButton("Tampilkan Semua");

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelCari.setBorder(
                javax.swing.BorderFactory.createTitledBorder("Pencarian Barang"));

        panelCari.add(new JLabel("Kata kunci:"));
        panelCari.add(txtCari);
        panelCari.add(btnCari);
        panelCari.add(btnSemua);

        // Pilihan kategori dan laporan
        cmbKategori = new JComboBox<>();
        cmbKategori.addItem("Semua Kategori");

        JButton btnLaporan = new JButton("Tampilkan Laporan");

        JPanel panelLaporan = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelLaporan.setBorder(
                javax.swing.BorderFactory.createTitledBorder("Laporan Inventaris"));

        panelLaporan.add(new JLabel("Pilih Kategori:"));
        panelLaporan.add(cmbKategori);
        panelLaporan.add(btnLaporan);

        // Tabel barang
        tableModel = new BarangTableModel();
        tabel = new JTable(tableModel);
        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setAutoCreateRowSorter(true);

        JScrollPane scrollPane = new JScrollPane(tabel);
        scrollPane.setBorder(
                javax.swing.BorderFactory.createTitledBorder("Daftar Barang"));

        // Panel pencarian dan laporan
        JPanel panelKontrol = new JPanel(new GridLayout(2, 1, 5, 5));
        panelKontrol.add(panelCari);
        panelKontrol.add(panelLaporan);

        JPanel panelTengah = new JPanel(new BorderLayout(5, 5));
        panelTengah.add(panelKontrol, BorderLayout.NORTH);
        panelTengah.add(scrollPane, BorderLayout.CENTER);

        frame.add(panelAtas, BorderLayout.NORTH);
        frame.add(panelTengah, BorderLayout.CENTER);

        // Aksi tombol
        btnSimpan.addActionListener(e -> simpanBarang());
        btnUbah.addActionListener(e -> ubahBarang());
        btnHapus.addActionListener(e -> hapusBarang());
        btnBersihkan.addActionListener(e -> bersihkanForm());
        btnCari.addActionListener(e -> cariBarang());
        btnSemua.addActionListener(e -> tampilkanSemua());
        btnLaporan.addActionListener(e -> tampilkanLaporan());

        txtCari.addActionListener(e -> cariBarang());

        // Pilih baris tabel untuk mengisi form
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int barisView = tabel.getSelectedRow();

                if (barisView >= 0) {
                    int barisModel = tabel.convertRowIndexToModel(barisView);
                    Barang barang = tableModel.getBarang(barisModel);

                    kodeTerpilih = barang.getKode();

                    txtKode.setText(barang.getKode());
                    txtNama.setText(barang.getNama());
                    txtKategori.setText(barang.getKategori());
                    txtJumlah.setText(String.valueOf(barang.getJumlah()));
                    txtHarga.setText(String.valueOf(barang.getHarga()));

                    txtKode.setEditable(false);
                }
            }
        });

        frame.setVisible(true);
    }

    private Barang ambilDataForm() {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String kategori = txtKategori.getText().trim();

        if (kode.isEmpty() || nama.isEmpty() || kategori.isEmpty()
                || txtJumlah.getText().trim().isEmpty()
                || txtHarga.getText().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Semua kolom harus diisi.");
        }

        int jumlah = Integer.parseInt(txtJumlah.getText().trim());
        double harga = Double.parseDouble(txtHarga.getText().trim());

        return new Barang(kode, nama, kategori, jumlah, harga);
    }

    private void simpanBarang() {
        try {
            Barang barang = ambilDataForm();
            service.simpan(barang);

            JOptionPane.showMessageDialog(
                    frame, "Data barang berhasil disimpan.");

            bersihkanForm();
            tampilkanSemua();
            isiKategori();

        } catch (NumberFormatException ex) {
            pesanError("Jumlah harus bilangan bulat dan harga harus angka.");
        } catch (IllegalArgumentException | SQLException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void ubahBarang() {
        if (kodeTerpilih == null) {
            pesanError("Pilih data barang pada tabel yang akan diubah.");
            return;
        }

        try {
            Barang barangBaru = ambilDataForm();
            service.ubah(kodeTerpilih, barangBaru);

            JOptionPane.showMessageDialog(
                    frame, "Data barang berhasil diubah.");

            bersihkanForm();
            tampilkanSemua();
            isiKategori();

        } catch (NumberFormatException ex) {
            pesanError("Jumlah harus bilangan bulat dan harga harus angka.");
        } catch (IllegalArgumentException | SQLException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void hapusBarang() {
        if (kodeTerpilih == null) {
            pesanError("Pilih data barang pada tabel yang akan dihapus.");
            return;
        }

        int pilihan = JOptionPane.showConfirmDialog(
                frame,
                "Yakin ingin menghapus barang dengan kode "
                        + kodeTerpilih + "?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (pilihan == JOptionPane.YES_OPTION) {
            try {
                service.hapus(kodeTerpilih);

                JOptionPane.showMessageDialog(
                        frame, "Data barang berhasil dihapus.");

                bersihkanForm();
                tampilkanSemua();
                isiKategori();

            } catch (SQLException ex) {
                pesanError(ex.getMessage());
            }
        }
    }

    private void cariBarang() {
        try {
            tableModel.setData(
                    service.cariDaftar(txtCari.getText().trim()));

            bersihkanPilihanTabel();

        } catch (SQLException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void tampilkanSemua() {
        try {
            tableModel.setData(service.ambilSemua());
            txtCari.setText("");
            bersihkanPilihanTabel();

        } catch (SQLException ex) {
            pesanError(ex.getMessage());
        }
    }

    // Mengisi pilihan kategori dari database
    private void isiKategori() {
        try {
            String kategoriTerpilih =
                    (String) cmbKategori.getSelectedItem();

            cmbKategori.removeAllItems();
            cmbKategori.addItem("Semua Kategori");

            Set<String> daftarKategori = new LinkedHashSet<>();

            for (Barang barang : service.ambilSemua()) {
                daftarKategori.add(barang.getKategori());
            }

            for (String kategori : daftarKategori) {
                cmbKategori.addItem(kategori);
            }

            if (kategoriTerpilih != null) {
                cmbKategori.setSelectedItem(kategoriTerpilih);
            }

        } catch (SQLException ex) {
            pesanError(ex.getMessage());
        }
    }

    // Menampilkan laporan berdasarkan kategori
    private void tampilkanLaporan() {
        try {
            String kategori = (String) cmbKategori.getSelectedItem();

            if (kategori == null) {
                kategori = "Semua Kategori";
            }

            List<Barang> data =
                    service.cariBerdasarkanKategori(kategori);

            LaporanBarang laporan =
                    new LaporanBarang(data, kategori);

            laporan.tampilkan(frame);

        } catch (SQLException ex) {
            pesanError(ex.getMessage());
        }
    }

    private void bersihkanPilihanTabel() {
        tabel.clearSelection();
        kodeTerpilih = null;
    }

    private void bersihkanForm() {
        txtKode.setText("");
        txtNama.setText("");
        txtKategori.setText("");
        txtJumlah.setText("");
        txtHarga.setText("");

        txtKode.setEditable(true);
        kodeTerpilih = null;
        tabel.clearSelection();
        txtKode.requestFocus();
    }

    private void pesanError(String pesan) {
        JOptionPane.showMessageDialog(
                frame,
                pesan,
                "Peringatan",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new Main();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        null,
                        "Aplikasi gagal dijalankan: " + ex.getMessage(),
                        "Kesalahan",
                        JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });
    }
}
