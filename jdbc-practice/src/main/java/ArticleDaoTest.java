import java.sql.SQLException;
import java.util.Scanner;

public class ArticleDaoTest {
    public static void main(String[] args) throws SQLException {

        Scanner sc = new Scanner(System.in);

        System.out.println("请输入题卡ID：");

        if (!sc.hasNextInt()) {
            System.out.println("请输入整数ID");
            return;
        }

        int id = sc.nextInt();
        sc.nextLine();

        if (id <= 0) {
            System.out.println("ID必须大于0");
            return;
        }

        ArticleDao dao = new ArticleDao();
        Article article = dao.findById(id);

        if (article == null) {
            System.out.println("未找到题卡");
            return;
        }

        // TODO 1：输出文章标题，也就是题目
        System.out.println(article.getTitle());
        // TODO 2：提示用户按回车查看答案，并等待输入
        System.out.println("请思考，按回车查看答案");
        sc.nextLine();
        // TODO 3：输出文章内容，也就是答案
        System.out.println(article.getContent());
    }
}