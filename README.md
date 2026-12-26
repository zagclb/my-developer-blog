
# My Developer Blog

## 项目简介
这是我使用 Java 和 Spring Boot 开发的个人技术博客，用于展示我的编程学习成果和技术文章。

## 技术栈
- Java
- Spring Boot
- Thymeleaf
- H2 Database
- Git & GitHub

## 第一版功能
- 展示文章列表
- 查看文章详情
- 在本地发布文章
- 编辑和删除文章
- 文章分类

## 开发日志
### Day 1 - 2026.10.18
- 创建项目仓库
- 确定技术栈和项目目标

## Day 2 - 2026.10.19
- 今天复习了Java基础知识，增添文章

## Day 3 - 2026.10.20
-  今天把控制台项目的页面输出了，也用switch实现了查询文章和退出程序功能

- 实现博客功能菜单
- 使用 Scanner 读取用户输入
- 使用 switch 选择不同功能
- 使用 while 实现循环菜单
- 使用 break 和 return 控制程序流程
- 完成运行测试及 GitHub 提交

## Day 4+5 - 2026.10.20-21
- 使用 Scanner 输入文章信息
- 使用 ArrayList.add() 添加文章
- 使用 remove() 删除指定文章
- 使用 if...else 检查文章编号
- 完成添加、删除、连续操作测试

- 学习了用户的增删操作

## Day 6 - 2026.10.22
- 对方法进行了封装，使代码阅读性更高

## Day 7 - 2026.11.4
- MySQL 中使用 SQL 管理文章。
- 学会了Mysql增删改查

## Day 8 - 2026.11.7
- 学习了JDBC，配置了Mysql JDBC驱动
-连接了java和mysql数据库
- 使用 ResultSet 和 while(rs.next()) 读取文章数据。
- 成功在java中输出了mysql数据库中的内容

## Day 9 - JDBC 新增文章（2026.12.03）

    ### 学习内容
    - 复习 JDBC 数据库连接、查询及资源释放。
    - 掌握 executeUpdate() 和 SQL 参数绑定。
    - 使用 Scanner 接收用户输入，并进行非空校验。

    ### 项目进展
    - 新增 ArticleInsertTest.java。
    - 实现文章新增及 MySQL 数据持久化。
    - 通过正常输入、空白输入及数据库查询测试。

    ### 学习状态
    - Day 9 验收通过。
    - 后续需加强独立编程与 JDBC 知识巩固。

## Day 10 - JDBC 按 ID 查询文章（2026.12.04）

    ### 学习内容
    - 巩固 JDBC 查询与 SQL 参数绑定。
    - 学习 WHERE 条件查询和 setInt()。
    - 学习 hasNextInt() 与非法输入校验。

    ### 项目进展
    - 新增 ArticleFindByIdTest.java。
    - 实现按 ID 查询文章及查询失败提示。
    - 完成六项功能测试，均通过。

## Day 11 - JDBC 修改与删除文章（2026.12.16）

### 学习内容
- 学习 UPDATE、DELETE 及受影响行数的判断。
- 理解 JDBC 资源管理与 SQL 执行流程。
- 学习 getGeneratedKeys() 获取自增主键。

### 项目进展
- 新增 ArticleUpdateTest.java 和 ArticleDeleteTest.java。
- 优化文章新增功能，返回自动生成的 ID。
- 完成 JDBC 基础 CRUD 功能及运行测试。

## Day 12 - JDBC 方法封装与互动题卡（2026.12.27）

### 学习内容
- 学习 DAO 数据访问层及方法封装。
- 巩固构造方法、this 和对象返回值。
- 理解 Scanner 的输入与换行处理。

### 项目进展
- 新增 Article、ArticleDao 和 ArticleDaoTest 类。
- 实现按 ID 查询并返回 Article 对象。
- 完成互动翻牌题卡功能及四项功能测试。