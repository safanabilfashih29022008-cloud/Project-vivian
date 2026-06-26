package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import koneksi.Koneksi;
import model.KasMasuk;

public class KasMasukDAO {
    private final Connection conn;

    public KasMasukDAO() {
        conn = Koneksi.getKoneksi();
    }

    // Menyimpan data ke database
    public boolean insert(KasMasuk kas) {
        String sql = "INSERT INTO tb_transaksi (tanggal, keterangan, tipe, nominal) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, kas.getTanggal());
            pst.setString(2, kas.getKeterangan());
            pst.setString(3, kas.getTipe());
            pst.setDouble(4, kas.getNominal());
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Menghapus data dari database
    public boolean delete(int id) {
        String sql = "DELETE FROM tb_transaksi WHERE id = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Mengambil semua data untuk ditampilkan di tabel
    public List<KasMasuk> getAll() {
        List<KasMasuk> listKas = new ArrayList<>();
        String sql = "SELECT * FROM tb_transaksi ORDER BY id DESC";
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                KasMasuk kas = new KasMasuk(
                    rs.getInt("id"),
                    rs.getString("tanggal"),
                    rs.getString("keterangan"),
                    rs.getString("tipe"),
                    rs.getDouble("nominal")
                );
                listKas.add(kas);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listKas;
    }

    // Mengambil total saldo spesifik
    public double getTotal(String tipe) {
        double total = 0;
        String sql = "SELECT SUM(nominal) as total FROM tb_transaksi WHERE tipe = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, tipe);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    total = rs.getDouble("total");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return total;
    }
}