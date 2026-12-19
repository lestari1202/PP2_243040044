
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class LaporanBarang {

    private final List<Barang> daftarBarang;
    private final String kategori;
    private final String tanggal;

    private final NumberFormat rupiah =
            NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    public LaporanBarang(List<Barang> daftarBarang, String kategori) {
        this.daftarBarang = daftarBarang;
        this.kategori = kategori;

        this.tanggal = new SimpleDateFormat(
                "dd-MM-yyyy HH:mm:ss"
        ).format(new Date());
    }

    public void tampilkan(javax.swing.JFrame pemilik) {
        if (daftarBarang == null || daftarBarang.isEmpty()) {
            JOptionPane.showMessageDialog(
                    pemilik,
                    "Tidak ada data barang untuk ditampilkan.",
                    "Laporan Kosong",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        JTextArea areaLaporan = new JTextArea(buatIsiLaporan());
        areaLaporan.setEditable(false);
        areaLaporan.setFont(new Font("Monospaced", Font.PLAIN, 12));

        JButton tombolCetak = new JButton("Cetak");
        JButton tombolTutup = new JButton("Tutup");

        JPanel panelTombol = new JPanel();
        panelTombol.add(tombolCetak);
        panelTombol.add(tombolTutup);

        JDialog dialog = new JDialog(
                pemilik,
                "Pratinjau Laporan Inventaris",
                true
        );

        dialog.setLayout(new BorderLayout(8, 8));
        dialog.add(new JScrollPane(areaLaporan), BorderLayout.CENTER);
        dialog.add(panelTombol, BorderLayout.SOUTH);
        dialog.setSize(850, 550);
        dialog.setLocationRelativeTo(pemilik);

        tombolCetak.addActionListener(e -> cetak(dialog));
        tombolTutup.addActionListener(e -> dialog.dispose());

        dialog.setVisible(true);
    }

    private String buatIsiLaporan() {
        StringBuilder sb = new StringBuilder();

        sb.append("                         LAPORAN INVENTARIS BARANG\n");
        sb.append("================================================================================================================\n");
        sb.append("Tanggal       : ").append(tanggal).append("\n");
        sb.append("Kategori      : ").append(kategori).append("\n");
        sb.append("================================================================================================================\n");

        for (String baris : buatHeaderTabel()) {
            sb.append(baris).append("\n");
        }

        for (String baris : buatBarisData()) {
            sb.append(baris).append("\n");
        }

        sb.append("----------------------------------------------------------------------------------------------------------------\n");
        sb.append("Jumlah jenis barang : ").append(daftarBarang.size()).append("\n");
        sb.append("TOTAL NILAI PERSEDIAAN : ").append(rupiah.format(hitungTotal())).append("\n");
        sb.append("================================================================================================================\n");

        return sb.toString();
    }

    private String[] buatHeaderTabel() {
        return new String[] {
            String.format(
                    "%-10s %-22s %-15s %8s %18s %20s",
                    "Kode", "Nama Barang", "Kategori",
                    "Jumlah", "Harga", "Nilai Persediaan"
            ),
            "----------------------------------------------------------------------------------------------------------------"
        };
    }

    private String[] buatBarisData() {
        String[] hasil = new String[daftarBarang.size()];

        for (int i = 0; i < daftarBarang.size(); i++) {
            Barang barang = daftarBarang.get(i);

            hasil[i] = String.format(
                    "%-10s %-22s %-15s %8d %18s %20s",
                    barang.getKode(),
                    potong(barang.getNama(), 22),
                    potong(barang.getKategori(), 15),
                    barang.getJumlah(),
                    rupiah.format(barang.getHarga()),
                    rupiah.format(barang.getPersediaan())
            );
        }

        return hasil;
    }

    private double hitungTotal() {
        double total = 0;

        for (Barang barang : daftarBarang) {
            total += barang.getPersediaan();
        }

        return total;
    }

    private String potong(String teks, int panjang) {
        if (teks.length() <= panjang) {
            return teks;
        }

        return teks.substring(0, panjang - 3) + "...";
    }

    private void cetak(JDialog dialog) {
        PrinterJob job = PrinterJob.getPrinterJob();
        job.setJobName("Laporan Inventaris Barang");

        job.setPrintable((graphics, pageFormat, pageIndex) -> {
            Graphics2D g2 = (Graphics2D) graphics.create();

            try {
                Font font = new Font("Monospaced", Font.PLAIN, 9);
                g2.setFont(font);

                FontMetrics metrics = g2.getFontMetrics();
                int tinggiBaris = metrics.getHeight() + 2;

                String[] header = buatHeaderCetak();
                String[] data = buatBarisData();

                int tinggiHeader = header.length * tinggiBaris;
                int tinggiRingkasan = 3 * tinggiBaris;
                int tinggiFooter = tinggiBaris * 2;

                int ruangData = (int) pageFormat.getImageableHeight()
                        - tinggiHeader
                        - tinggiRingkasan
                        - tinggiFooter
                        - 20;

                int barisPerHalaman = Math.max(
                        1,
                        ruangData / tinggiBaris
                );

                int jumlahHalaman = (int) Math.ceil(
                        (double) data.length / barisPerHalaman
                );

                if (pageIndex >= jumlahHalaman) {
                    return Printable.NO_SUCH_PAGE;
                }

                int awal = pageIndex * barisPerHalaman;
                int akhir = Math.min(
                        awal + barisPerHalaman,
                        data.length
                );

                double lebarTeks = metrics.stringWidth(
                        "----------------------------------------------------------------------------------------------------------------"
                );

                for (String baris : header) {
                    lebarTeks = Math.max(
                            lebarTeks,
                            metrics.stringWidth(baris)
                    );
                }

                for (int i = awal; i < akhir; i++) {
                    lebarTeks = Math.max(
                            lebarTeks,
                            metrics.stringWidth(data[i])
                    );
                }

                double skalaX = Math.min(
                        1.0,
                        pageFormat.getImageableWidth() / lebarTeks
                );

                g2.translate(
                        pageFormat.getImageableX(),
                        pageFormat.getImageableY()
                );

                g2.scale(skalaX, 1.0);

                int y = tinggiBaris;

                // Judul dan informasi laporan diulang setiap halaman
                for (String baris : header) {
                    g2.drawString(baris, 0, y);
                    y += tinggiBaris;
                }

                // Data barang pada halaman saat ini
                for (int i = awal; i < akhir; i++) {
                    g2.drawString(data[i], 0, y);
                    y += tinggiBaris;
                }

                // Ringkasan ditampilkan pada halaman terakhir
                if (pageIndex == jumlahHalaman - 1) {
                    y += tinggiBaris;

                    g2.drawString(
                            "Jumlah jenis barang : " + daftarBarang.size(),
                            0,
                            y
                    );

                    y += tinggiBaris;

                    g2.drawString(
                            "TOTAL NILAI PERSEDIAAN : " + rupiah.format(hitungTotal()),
                            0,
                            y
                    );
                }

                g2.drawString(
                        "Halaman " + (pageIndex + 1) + " dari " + jumlahHalaman,
                        0,
                        (int) pageFormat.getImageableHeight() - 5
                );

                return Printable.PAGE_EXISTS;

            } finally {
                g2.dispose();
            }
        });

        // Jika pengguna membatalkan dialog, tidak ada proses cetak
        if (!job.printDialog()) {
            return;
        }

        try {
            job.print();

            JOptionPane.showMessageDialog(
                    dialog,
                    "Laporan berhasil dikirim ke printer."
            );

        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(
                    dialog,
                    "Gagal mencetak laporan: " + ex.getMessage(),
                    "Kesalahan Cetak",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String[] buatHeaderCetak() {
        return new String[] {
            "LAPORAN INVENTARIS BARANG",
            "================================================================================================================",
            "Tanggal  : " + tanggal,
            "Kategori : " + kategori,
            "----------------------------------------------------------------------------------------------------------------",
            String.format(
                    "%-10s %-22s %-15s %8s %18s %20s",
                    "Kode", "Nama Barang", "Kategori",
                    "Jumlah", "Harga", "Nilai Persediaan"
            ),
            "----------------------------------------------------------------------------------------------------------------"
        };
    }
}
