package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransaksiModel {

    Connection conn;

    public TransaksiModel() {
        conn = new Koneksi().getConnection();
    }

    // ================= INSERT TRANSAKSI =================
    public boolean insertTransaksi(int idBarang, int jumlah) {
        try {
            String sql = "INSERT INTO transaksi (id_barang, jumlah, tanggal) VALUES (?, ?, NOW())";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idBarang);
            ps.setInt(2, jumlah);
            ps.executeUpdate();

            // Kurangi stok
            String stokSql = "UPDATE barang SET stok = stok - ? WHERE id_barang = ?";
            PreparedStatement ps2 = conn.prepareStatement(stokSql);
            ps2.setInt(1, jumlah);
            ps2.setInt(2, idBarang);
            ps2.executeUpdate();

            return true;
        } catch (Exception e) {
            System.out.println("Insert Transaksi Error: " + e.getMessage());
            return false;
        }
    }

    // ================= LAPORAN =================
    public ResultSet getLaporanTransaksi() {
        ResultSet rs = null;
        try {
            String sql = "SELECT t.id_transaksi, b.nama_barang, t.jumlah, t.tanggal " +
                         "FROM transaksi t JOIN barang b ON t.id_barang = b.id_barang " +
                         "ORDER BY t.tanggal DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Laporan Error: " + e.getMessage());
        }
        return rs;
    }

    // ================= GET BY ID (INI YANG KURANG) =================
    public ResultSet getById(int idTransaksi) {
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM transaksi WHERE id_transaksi=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTransaksi);
            rs = ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Get By ID Error: " + e.getMessage());
        }
        return rs;
    }

    // ================= UPDATE TRANSAKSI =================
    public boolean updateTransaksi(int idTransaksi, int jumlahBaru) {
        try {
            String sql = "UPDATE transaksi SET jumlah=? WHERE id_transaksi=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, jumlahBaru);
            ps.setInt(2, idTransaksi);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
            return false;
        }
    }

    // ================= HAPUS TRANSAKSI =================
    public boolean hapusTransaksi(int idTransaksi) {
        try {
            String sql = "DELETE FROM transaksi WHERE id_transaksi=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, idTransaksi);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Hapus Error: " + e.getMessage());
            return false;
        }
    }
}
