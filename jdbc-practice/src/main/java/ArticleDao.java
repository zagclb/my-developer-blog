import java.sql.*;

public class ArticleDao {

    public Article findById(int id) throws SQLException {

        String url = "jdbc:mysql://localhost:3306/my_developer_blog";
        String username = "root";
        String password = System.getenv("BLOG_DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException("请先配置数据库密码环境变量");
        }

        String sql = "SELECT * FROM articles WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    // TODO 1：读取数据库中的四个字段
                    int articleId = rs.getInt("id");
                    String title = rs.getString("title");
                    String author = rs.getString("author");
                    String content = rs.getString("content");
                    // TODO 2：创建 Article 对象
                    Article article = new Article(articleId,title,author,content);
                    // TODO 3：返回 Article 对象
                    return article;
                }
            }
        }

        return null;
    }
}