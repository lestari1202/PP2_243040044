package Pertemuan3.Tugas3;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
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
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;

public class Main extends JFrame {

    private JTextField txtKode;
    private JTextField txtNama;
    private JComboBox<String> cmbKategori;
    private JTextField txtJumlah;
    private JTextField txtHarga;

    private JTable table;
    private BarangTableModel model;

    private JButton btnTambah;
    private JButton btnUbah;
    private JButton btnHapus;
    private JButton btnBersihkan;

    private final NumberFormat formatRupiah =
            NumberFormat.getCurrencyInstance(
                    Locale.forLanguageTag("id-ID"));

    public Main() {
        setTitle("Inventaris Barang - Tugas 3");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
        isiDataAwal();

        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private void initComponents() {

        model = new BarangTableModel();

        table = new JTable(model);
        table.setAutoCreateRowSorter(true);
        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        table.setDefaultRenderer(
                Double.class,
                new CurrencyRenderer());

        table.getSelectionModel()
                .addListSelectionListener(event -> {

                    if (!event.getValueIsAdjusting()) {
                        isiFormDariTabel();
                    }
                });

        txtKode = new JTextField(25);
        txtNama = new JTextField(25);

        cmbKategori = new JComboBox<>(
                new String[]{
                    "Elektronik",
                    "ATK",
                    "Perlengkapan"
                });

        txtJumlah = new JTextField(25);
        txtHarga = new JTextField(25);

        btnTambah = new JButton("Tambah");
        btnUbah = new JButton("Ubah");
        btnHapus = new JButton("Hapus");
        btnBersihkan = new JButton("Bersihkan");

        btnTambah.addActionListener(e -> tambahData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnBersihkan.addActionListener(e -> bersihkanForm());

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBorder(
                BorderFactory.createTitledBorder("Data Barang"));

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets = new Insets(5, 8, 5, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        tambahForm(panelForm, gbc, 0,
                "Kode Barang", txtKode);

        tambahForm(panelForm, gbc, 1,
                "Nama Barang", txtNama);

        tambahForm(panelForm, gbc, 2,
                "Kategori", cmbKategori);

        tambahForm(panelForm, gbc, 3,
                "Jumlah", txtJumlah);

        tambahForm(panelForm, gbc, 4,
                "Harga", txtHarga);

        JPanel panelTombol =
                new JPanel(new FlowLayout(
                        FlowLayout.CENTER, 8, 5));

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnBersihkan);

        JPanel bagianAtas =
                new JPanel(new BorderLayout());

        bagianAtas.add(
                panelForm,
                BorderLayout.CENTER);

        bagianAtas.add(
                panelTombol,
                BorderLayout.SOUTH);

        JScrollPane scrollPane =
                new JScrollPane(table);

        add(bagianAtas, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void tambahForm(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            String label,
            java.awt.Component component) {

        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;

        panel.add(
                new JLabel(label),
                gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;

        panel.add(component, gbc);
    }

    private void tambahData() {

        try {

            String kode = txtKode.getText().trim();
            String nama = txtNama.getText().trim();
            String kategori =
                    (String) cmbKategori.getSelectedItem();

            if (kode.isEmpty()) {
                throw new IllegalArgumentException(
                        "Kode barang tidak boleh kosong.");
            }

            if (model.kodeSudahAda(kode)) {
                throw new IllegalArgumentException(
                        "Kode barang sudah digunakan.");
            }

            if (nama.isEmpty()) {
                throw new IllegalArgumentException(
                        "Nama barang tidak boleh kosong.");
            }

            int jumlah =
                    Integer.parseInt(
                            txtJumlah.getText().trim());

            double harga =
                    Double.parseDouble(
                            txtHarga.getText().trim());

            if (jumlah < 0) {
                throw new IllegalArgumentException(
                        "Jumlah tidak boleh negatif.");
            }

            if (!Double.isFinite(harga)) {
                throw new IllegalArgumentException(
                        "Harga harus berupa angka yang valid.");
            }

            if (harga < 0) {
                throw new IllegalArgumentException(
                        "Harga tidak boleh negatif.");
            }

            Barang barang =
                    new Barang(
                            kode,
                            nama,
                            kategori,
                            jumlah,
                            harga);

            model.tambahBarang(barang);

            JOptionPane.showMessageDialog(
                    this,
                    "Data barang berhasil ditambahkan.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE);

            bersihkanForm();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Jumlah harus berupa bilangan bulat dan harga harus berupa angka.",
                    "Input Tidak Valid",
                    JOptionPane.WARNING_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Input Tidak Valid",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void ubahData() {

        int barisView =
                table.getSelectedRow();

        if (barisView < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih barang yang ingin diubah terlebih dahulu.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        int barisModel =
                table.convertRowIndexToModel(
                        barisView);

        try {

            String kode =
                    txtKode.getText().trim();

            String nama =
                    txtNama.getText().trim();

            String kategori =
                    (String) cmbKategori.getSelectedItem();

            if (kode.isEmpty()) {
                throw new IllegalArgumentException(
                        "Kode barang tidak boleh kosong.");
            }

            Barang barangLama =
                    model.getBarang(barisModel);

            if (!kode.equalsIgnoreCase(
                    barangLama.getKode())
                    && model.kodeSudahAda(kode)) {

                throw new IllegalArgumentException(
                        "Kode barang sudah digunakan.");
            }

            int jumlah =
                    Integer.parseInt(
                            txtJumlah.getText().trim());

            double harga =
                    Double.parseDouble(
                            txtHarga.getText().trim());

            if (jumlah < 0) {
                throw new IllegalArgumentException(
                        "Jumlah tidak boleh negatif.");
            }

            if (!Double.isFinite(harga)) {
                throw new IllegalArgumentException(
                        "Harga harus berupa angka yang valid.");
            }

            if (harga < 0) {
                throw new IllegalArgumentException(
                        "Harga tidak boleh negatif.");
            }

            Barang barangBaru =
                    new Barang(
                            kode,
                            nama,
                            kategori,
                            jumlah,
                            harga);

            model.ubahBarang(
                    barisModel,
                    barangBaru);

            JOptionPane.showMessageDialog(
                    this,
                    "Data barang berhasil diubah.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE);

            bersihkanForm();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Jumlah harus berupa bilangan bulat dan harga harus berupa angka.",
                    "Input Tidak Valid",
                    JOptionPane.WARNING_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Input Tidak Valid",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private void hapusData() {

        int barisView =
                table.getSelectedRow();

        if (barisView < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Pilih barang yang ingin dihapus terlebih dahulu.",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);

            return;
        }

        int barisModel =
                table.convertRowIndexToModel(
                        barisView);

        Barang barang =
                model.getBarang(barisModel);

        int pilihan =
                JOptionPane.showConfirmDialog(
                        this,
                        "Hapus barang "
                        + barang.getKode()
                        + " - "
                        + barang.getNama()
                        + "?",
                        "Konfirmasi Hapus",
                        JOptionPane.YES_NO_OPTION);

        if (pilihan ==
                JOptionPane.YES_OPTION) {

            model.hapusBarang(barisModel);

            JOptionPane.showMessageDialog(
                    this,
                    "Data barang berhasil dihapus.",
                    "Informasi",
                    JOptionPane.INFORMATION_MESSAGE);

            bersihkanForm();
        }
    }

    private void isiFormDariTabel() {

        int barisView =
                table.getSelectedRow();

        if (barisView < 0) {
            return;
        }

        int barisModel =
                table.convertRowIndexToModel(
                        barisView);

        Barang barang =
                model.getBarang(barisModel);

        txtKode.setText(
                barang.getKode());

        txtNama.setText(
                barang.getNama());

        cmbKategori.setSelectedItem(
                barang.getKategori());

        txtJumlah.setText(
                String.valueOf(
                        barang.getJumlah()));

        txtHarga.setText(
                String.valueOf(
                        barang.getHarga()));
    }

    private void bersihkanForm() {

        txtKode.setText("");
        txtNama.setText("");
        txtJumlah.setText("");
        txtHarga.setText("");

        if (cmbKategori.getItemCount() > 0) {
            cmbKategori.setSelectedIndex(0);
        }

        table.clearSelection();
        txtKode.requestFocus();
    }

    private void isiDataAwal() {

        model.tambahBarang(
                new Barang(
                        "BRG001",
                        "Laptop",
                        "Elektronik",
                        5,
                        7500000));

        model.tambahBarang(
                new Barang(
                        "BRG002",
                        "Mouse",
                        "Elektronik",
                        15,
                        150000));

        model.tambahBarang(
                new Barang(
                        "BRG003",
                        "Keyboard",
                        "Elektronik",
                        10,
                        300000));

        model.tambahBarang(
                new Barang(
                        "BRG004",
                        "Buku Tulis",
                        "ATK",
                        30,
                        12000));

        model.tambahBarang(
                new Barang(
                        "BRG005",
                        "Pulpen",
                        "ATK",
                        50,
                        5000));

        model.tambahBarang(
                new Barang(
                        "BRG006",
                        "Pensil",
                        "ATK",
                        40,
                        4000));

        model.tambahBarang(
                new Barang(
                        "BRG007",
                        "Kursi",
                        "Perlengkapan",
                        12,
                        350000));

        model.tambahBarang(
                new Barang(
                        "BRG008",
                        "Meja",
                        "Perlengkapan",
                        8,
                        750000));

        model.tambahBarang(
                new Barang(
                        "BRG009",
                        "Lemari",
                        "Perlengkapan",
                        5,
                        1500000));

        model.tambahBarang(
                new Barang(
                        "BRG010",
                        "Printer",
                        "Elektronik",
                        4,
                        2200000));
    }

    private class CurrencyRenderer
            extends DefaultTableCellRenderer {

        @Override
        protected void setValue(Object value) {

            if (value instanceof Number) {

                setHorizontalAlignment(
                        JLabel.RIGHT);

                setText(
                        formatRupiah.format(
                                ((Number) value)
                                        .doubleValue()));

            } else {

                setText(
                        value == null
                        ? ""
                        : value.toString());
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Main frame = new Main();
            frame.setVisible(true);
        });
    }
}

