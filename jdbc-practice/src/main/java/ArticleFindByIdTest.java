import java.sql.*;
import java.util.Scanner;

public class ArticleFindByIdTest {
    public static void main(String[] args) throws SQLException {

        String url = "jdbc:mysql://localhost:3306/my_developer_blog";
        String username = "root";
        String password = System.getenv("BLOG_DB_PASSWORD");

        if (password == null || password.isBlank()) {
            System.out.println("请先配置数据库密码环境变量");
            return;
        }

        Scanner sc = new Scanner(System.in);

        // TODO 1：接收用户输入的整数 ID
        System.out.println("请输入需要查询的文章ID：");
        //判断是否为整数
        if (!sc.hasNextInt()) {
            System.out.println("请输入整数ID");
            return;
        }
        int id = sc.nextInt();
        // TODO 2：判断 ID 是否大于 0
        if (id<=0){
            System.out.println("请输入正确的序号");
            return;
        }

        try (Connection conn = DriverManager.getConnection(url, username, password)) {

            System.out.println("数据库连接成功！");

            // TODO 3：编写带 WHERE 条件的 SQL
            String sql = "SELECT * FROM articles WHERE id = ?";
            // TODO 4：创建 PreparedStatement，并自动释放资源
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                // TODO 5：使用 setInt() 绑定 ID
                stmt.setInt(1,id);
                // TODO 6：执行查询，获取 ResultSet
                try (ResultSet rs = stmt.executeQuery()) {

                    if (rs.next()) {
                        System.out.println("文章ID：" + rs.getInt("id"));
                        System.out.println("标题：" + rs.getString("title"));
                        System.out.println("作者：" + rs.getString("author"));
                        System.out.println("内容：" + rs.getString("content"));
                    } else {
                        System.out.println("未找到该文章");
                    }
                }
            }
        }
    }
}