package org.example;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class NoPool_and_Pool {
    private static void showPoolStatus(HikariDataSource ds) {
        System.out.println("   - Trạng thái Pool:");
        System.out.println("   Active connections: " + ds.getHikariPoolMXBean().getActiveConnections());
        System.out.println("   Idle connections: " + ds.getHikariPoolMXBean().getIdleConnections());
        System.out.println("   Total connections: " + ds.getHikariPoolMXBean().getTotalConnections());
        System.out.println("   Threads waiting: " + ds.getHikariPoolMXBean().getThreadsAwaitingConnection());
    }

    // Hàm đo thời gian truy vấn
    private static long runQuery(Connection conn) throws Exception {
        long start = System.nanoTime();
        PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users");
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            String data = rs.getString("name") + " - " + rs.getString("email");
        }
        long end = System.nanoTime();
        return (end - start) / 1000000; // nano-giây -> mili-giây
    }

    public static void main(String[] args) {
        try {
            // Không dùng pool
            System.out.println("1. KHÔNG DÙNG CONNECTION POOL");
            long totalNoPoolTime = 0;
            for (int i = 1; i <= 5; i++) {
                long borrowStart = System.nanoTime();
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/demo_db", "root", "Hieu1704");
                long borrowTime = (System.nanoTime() - borrowStart) / 1000000;
                long queryTime = runQuery(conn);
                totalNoPoolTime += (borrowTime + queryTime);
                System.out.printf("Lần %d | Thời gian tạo kết nối: %d ms | Thời gian truy vấn: %d ms | Connection object: %s\n", i, borrowTime, queryTime, conn);
                conn.close();
            }
            System.out.printf("Tổng thời gian (không pool): %d ms\n", totalNoPoolTime);


            // Có pool
            System.out.println("\n2. SỬ DỤNG HIKARI CONNECTION POOL");
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl("jdbc:mysql://localhost:3306/demo_db");
            config.setUsername("root");
            config.setPassword("Hieu1704");
            config.setMinimumIdle(2);
            config.setMaximumPoolSize(5);
            config.setIdleTimeout(10000);
            config.setConnectionTimeout(5000);
            config.setMaxLifetime(30000);
            config.setLeakDetectionThreshold(5000);

            HikariDataSource dataSource = new HikariDataSource(config);
            System.out.println("- Pool khi được khởi tạo:");
            showPoolStatus(dataSource);

            long totalWithPoolTime = 0;
            System.out.println("\n- Mượn kết nối từ pool:");
            for (int i = 1; i <= 5; i++) {
                long borrowStart = System.nanoTime();
                Connection conn = dataSource.getConnection();
                long borrowTime = (System.nanoTime() - borrowStart) / 1000000;
                long queryTime = runQuery(conn);
                totalWithPoolTime += (borrowTime + queryTime);
                System.out.printf("Lần %d | Thời gian tạo kết nối: %d ms | Thời gian truy vấn: %d ms | Connection object: %s\n", i, borrowTime, queryTime, conn);
                conn.close();
            }
            System.out.printf("Tổng thời gian (có pool): %d ms\n", totalWithPoolTime);
            System.out.println("\n- Pool sau khi đóng các kết nối:");
            showPoolStatus(dataSource);
            dataSource.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
