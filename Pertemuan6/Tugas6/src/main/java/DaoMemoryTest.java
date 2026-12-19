
public class DaoMemoryTest {
    public static void main(String[] args) throws Exception {
        BarangDAO dao=new MemoryBarangDAO();
        dao.simpan(new Barang("BRG001","Buku","ATK",5,10000));
        dao.simpan(new Barang("BRG002","Pensil","ATK",10,2000));
        if(dao.ambilSemua().size()!=2) throw new AssertionError("Baca daftar");
        dao.simpan(new Barang("BRG003","Mouse","Elektronik",2,50000));
        if(dao.cariByKode("BRG003")==null) throw new AssertionError("Cari kode");
        dao.ubah("BRG003",new Barang("BRG003","Mouse Wireless","Elektronik",3,60000));
        if(!dao.cariByKode("BRG003").getNama().equals("Mouse Wireless")) throw new AssertionError("Ubah");
        if(dao.cariDaftar("wireless").size()!=1) throw new AssertionError("Cari nama");
        if(dao.cariByKode("KOSONG")!=null) throw new AssertionError("Kode tidak ditemukan");
        boolean duplikat=false; try { dao.simpan(new Barang("BRG001","Duplikat","ATK",1,1)); } catch(java.sql.SQLException e) { duplikat=true; }
        if(!duplikat) throw new AssertionError("Duplikasi harus ditolak");
        dao.hapus("BRG003"); if(dao.cariByKode("BRG003")!=null) throw new AssertionError("Hapus");
        System.out.println("SEMUA PENGUJIAN DAO MEMORI LULUS.");
    }
}
