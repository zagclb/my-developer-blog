import java.sql.*;
import java.util.Scanner;

public class ArticleDeleteTest {
    public static void main(String[] args) throws SQLException {

        String url = "jdbc:mysql://localhost:3306/my_developer_blog";
        String username = "root";
        String password = System.getenv("BLOG_DB_PASSWORD");

        if (password == null || password.isBlank()) {
            System.out.println("请先配置数据库密码环境变量");
            return;
        }

        Scanner sc = new Scanner(System.in);

        System.out.println("请输入需要删除的文章ID：");

        if (!sc.hasNextInt()) {
            System.out.println("请输入整数ID");
            return;
        }

        int id = sc.nextInt();

        if (id <= 0) {
            System.out.println("请输入正确的文章ID");
            return;
        }

        try (Connection conn = DriverManager.getConnection(url, username, password)) {

            System.out.println("数据库连接成功！");

            // TODO 1：编写 DELETE SQL 语句
            String sql = "DELETE FROM articles WHERE id = ?";
            // TODO 2：创建 PreparedStatement
            try (PreparedStatement stmt = conn.prepareStatement(sql)){
                // TODO 3：绑定 ID 参数
                stmt.setInt(1,id);
                // TODO 4：执行 SQL，获取受影响的行数
                int rows = stmt.executeUpdate();
                // TODO 5：判断是否删除成功
                if (rows == 1) {
                    System.out.println("删除成功");
                } else {
                    System.out.println("该文章不存在，删除失败");
                }
            }






        }
    }
}