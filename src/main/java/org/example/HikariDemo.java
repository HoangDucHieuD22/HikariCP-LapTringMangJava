package org.example;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class HikariDemo {
    // Hàm hiển thị trạng thái pool
    private static void showPoolStatus(HikariDataSource ds) {
        System.out.println("\n   - Trạng thái Pool:");
        System.out.println("   Active connections: " + ds.getHikariPoolMXBean().getActiveConnections());
        System.out.println("   Idle connections: " + ds.getHikariPoolMXBean().getIdleConnections());
        System.out.println("   Total connections: " + ds.getHikariPoolMXBean().getTotalConnections());
        System.out.println("   Threads waiting: " + ds.getHikariPoolMXBean().getThreadsAwaitingConnection());
    }

    public static void main(String[] args) {
        // Cấu hình Connection Pool
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl("jdbc:mysql://localhost:3306/demo_db");
        config.setUsername("root");
        config.setPassword("Hieu1704");

        // Pool sizing
        config.setMinimumIdle(2);
        config.setMaximumPoolSize(5);
        config.setIdleTimeout(10000);
        config.setConnectionTimeout(5000);
        config.setMaxLifetime(30000);
        config.setLeakDetectionThreshold(5000);

        // Khởi tạo Pool
        HikariDataSource dataSource = new HikariDataSource(config);
        System.out.println("CONNECTION POOL ĐÃ ĐƯỢC KHỞI TẠO!");
        showPoolStatus(dataSource);

        try {
            // Mượn và sử dụng kết nối nhiều lần
            ArrayList<Connection> borrowedConnections = new ArrayList<>();
            for (int i = 1; i <= 5; i++) {
                Connection conn = dataSource.getConnection();
                borrowedConnections.add(conn);
                System.out.println("\nLần " + i + ":");
                System.out.println("   - Connection object: " + conn);
                PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users");
                ResultSet rs = stmt.executeQuery();
                System.out.println("\n   - Danh sách người dùng trong database:");
                while (rs.next()) {
                    String data = rs.getString("name") + " - " + rs.getString("email");
                    System.out.println("   " + data);
                }
            }

            // Trả các kết nối về pool
            for (Connection conn : borrowedConnections) {
                conn.close();
            }
            borrowedConnections.clear();

            System.out.printf("\nSau khi trả các kết nối về pool:");
            showPoolStatus(dataSource);

            // Chờ 30 giây để thu hồi các kết nối nhàn rỗi về mức tối thiểu
            System.out.println("\nCHỜ 30 GIÂY ĐỂ KIỂM TRA CƠ CHẾ IDLETIMEOUT...");
            Thread.sleep(30000);

            System.out.printf("\nPool sau khi thu hồi các kết nối nhàn rỗi:");
            showPoolStatus(dataSource);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Đóng pool
            dataSource.close();
            System.out.println("\nPOOL ĐÃ ĐÓNG, KẾT THÚC CHƯƠNG TRÌNH!");
        }
    }
}







