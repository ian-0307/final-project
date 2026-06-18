import java.sql.*;

public class Main {
    public static void main(String[] args) {
        // 連線資料庫 (確保 library.db 跟 Main.java 在同一個資料夾)
        String url = "jdbc:sqlite:library.db";
        
        try (Connection conn = DriverManager.getConnection(url)) {
            System.out.println("資料庫連線成功！");
            
            // 查詢資料 (假設你的 table 叫做 borrow_records)
            String sql = "SELECT borrower_name, COUNT(*) as total FROM borrow_records GROUP BY borrower_name";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                String name = rs.getString("borrower_name");
                int total = rs.getInt("total");
                
                // 呼叫你的分類邏輯
                String category = classifyReader(total, 0.5); 
                System.out.println("讀者: " + name + " | 次數: " + total + " | 類別: " + category);
            }
        } catch (SQLException e) {
            System.out.println("發生錯誤: " + e.getMessage());
        }
    }

    public static String classifyReader(int count, double ratio) {
        if (count > 15 && ratio > 0.8) return "專一型重度讀者";
        if (count > 15 && ratio <= 0.4) return "博學型重度讀者";
        return "一般讀者";
    }
}