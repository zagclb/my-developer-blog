import java.sql.*;
import java.util.Scanner;

public class ArticleInsertTest {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/my_developer_blog";
        String username = "root";
        String password = System.getenv("BLOG_DB_PASSWORD");


        if (password == null || password.isBlank()) {
            System.out.println("请先配置数据库密码环境变量");
            return;
        }

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入文章标题：");
        String title = sc.nextLine();

        System.out.println("请输入文章作者：");
        String author = sc.nextLine();

        System.out.println("请输入文章内容：");
        String content = sc.nextLine();

        if (title.isBlank() || author.isBlank() || content.isBlank()) {
            System.out.println("标题、作者和内容均不能为空");
            return;
        }

        try (Connection conn = DriverManager.getConnection(url, username, password)) {

            System.out.println("数据库连接成功！");
            String sql = "INSERT INTO articles(title,author,content) VALUES (?,?,?)";

            try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                stmt.setString(1, title);
                stmt.setString(2, author);
                stmt.setString(3, content);
                int rows = stmt.executeUpdate();

                if (rows == 1) {
                    try (ResultSet rs = stmt.getGeneratedKeys()) {
                        if (rs.next()) {
                            System.out.println("新增成功，文章ID：" + rs.getInt(1));
                        } else {
                            System.out.println("失败");
                        }
                    }
                }


            }
        }

    }
}
