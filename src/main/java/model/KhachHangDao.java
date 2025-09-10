/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBConnection;

public class KhachHangDao {

    // Lấy toàn bộ danh sách độc giả
    public static List<KhachHang> getAll() {
        List<KhachHang> list = new ArrayList<>();
        String sql = "SELECT * FROM KhachHang";

        try (Connection conn = DBConnection.getConnection(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                KhachHang dg = new KhachHang(
                        rs.getInt("MaKhachHang"),
                        rs.getString("TenKhachHang"),
                        rs.getString("DiaChi"),
                        rs.getString("SoDienThoai")
                );
                list.add(dg);
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách độc giả:");
            e.printStackTrace();
        }

        return list;
    }
 public static boolean insert(KhachHang kh) {
        String sql = "INSERT INTO KhachHang (TenKhachHang, DiaChi, SoDienThoai) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, kh.getHoTen());
            ps.setString(2, kh.getDiaChi());
            ps.setString(3, kh.getSoDienThoai());

            int affectedRows = ps.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        kh.setMaKhachHang(generatedKeys.getInt(1)); // Gán mã tự tăng cho đối tượng
                    }
                }
                return true;
            }

        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm khách hàng:");
            e.printStackTrace();
        }

        return false;
    }

    // Cập nhật thông tin khách hàng
    public static boolean update(KhachHang kh) {
        String sql = "UPDATE KhachHang SET TenKhachHang = ?, DiaChi = ?, SoDienThoai = ? WHERE MaKhachHang = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kh.getHoTen());
            ps.setString(2, kh.getDiaChi());
            ps.setString(3, kh.getSoDienThoai());
            ps.setInt(4, kh.getMaKhachHang());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật khách hàng:");
            e.printStackTrace();
            return false;
        }
    }

    // Xóa khách hàng theo mã
    public static boolean delete(int maKhachHang) {
        String sql = "DELETE FROM KhachHang WHERE MaKhachHang = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, maKhachHang);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa khách hàng:");
            e.printStackTrace();
            return false;
        }
    }
}
