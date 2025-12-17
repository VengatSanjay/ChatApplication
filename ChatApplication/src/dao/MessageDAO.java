package dao;

import util.DBUtil;
import java.sql.*;

public class MessageDAO {

    public void sendMessage(int senderId, int receiverId, String msg) {
        String sql = "INSERT INTO messages(sender_id, receiver_id, message) VALUES (?, ?, ?)";
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, senderId);
            ps.setInt(2, receiverId);
            ps.setString(3, msg);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewChat(int user1, int user2) {
        String sql = "SELECT * FROM messages WHERE " +
                "(sender_id=? AND receiver_id=?) OR (sender_id=? AND receiver_id=?) ORDER BY timestamp";

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user1);
            ps.setInt(2, user2);
            ps.setInt(3, user2);
            ps.setInt(4, user1);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("sender_id") + ": " +
                        rs.getString("message") + " [" + rs.getTimestamp("timestamp") + "]");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
