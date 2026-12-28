
package in.kce.wad.dao;

import java.sql.*;
import java.util.*;
import in.kce.wad.model.Rental;
import in.kce.wad.util.DBUtil;

public class RentalDAO {

    public boolean insertRental(Rental r) {

        String sql = "INSERT INTO rental "
            + "(car_model, days, rate_per_day, driver) "
            + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, r.getCarModel());
            ps.setInt(2, r.getDays());
            ps.setDouble(3, r.getRatePerDay());
            ps.setString(4, r.getDriver());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Rental> getAllRentals() {

        List<Rental> list = new ArrayList<>();

        String sql = "SELECT * FROM rental ORDER BY id DESC";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Rental r = new Rental();

                r.setId(rs.getInt("id"));
                r.setCarModel(rs.getString("car_model"));
                r.setDays(rs.getInt("days"));
                r.setRatePerDay(rs.getDouble("rate_per_day"));
                r.setDriver(rs.getString("driver"));

                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
