package in.kce.wad.dao;

import java.sql.*;
import java.util.*;
import in.kce.wad.model.User;
import in.kce.wad.util.DBUtil;

public class UserDAO {

  public boolean register(User u) {
    String sql = "INSERT INTO placement_users(username,password,email) VALUES(?,?,?)";
    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, u.getUsername());
      ps.setString(2, u.getPassword());
      ps.setString(3, u.getEmail());
      return ps.executeUpdate() > 0;
    } catch (Exception e) {
      e.printStackTrace();
      return false;   // duplicate username -> false
    }
  }

  public boolean login(String username, String password) {
    String sql = "SELECT 1 FROM placement_users WHERE username=? AND password=?";
    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
      ps.setString(1, username);
      ps.setString(2, password);
      try (ResultSet rs = ps.executeQuery()) {
        return rs.next();
      }
    } catch (Exception e) {
      e.printStackTrace();
      return false;
    }
  }

  public List<User> getAllUsers() {
    List<User> list = new ArrayList<>();
    String sql = "SELECT id, username, email, created_at FROM placement_users ORDER BY id";
    try (Connection con = DBUtil.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {
      while (rs.next()) {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        String created = rs.getString("created_at");
        if (created != null && created.length() >= 10) {
          created = created.substring(0, 10);   // 2026-12-05
        }
        u.setCreated(created);
        list.add(u);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
    return list;
  }
}