CREATE DATABASE IF NOT EXISTS blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE blog;

CREATE TABLE IF NOT EXISTS `user` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `username` VARCHAR(50) UNIQUE NOT NULL,
    `password` VARCHAR(255) NOT NULL,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `log` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `title` VARCHAR(200) NOT NULL,
    `content` TEXT NOT NULL,
    `time` DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `photos` (
    `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
    `img_url` VARCHAR(255) NOT NULL,
    `title` VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `message` (
    `id` int(11) NOT NULL AUTO_INCREMENT,
    `user_id` int(11) NOT NULL,
    `content` text NOT NULL,
    `is_pinned` tinyint(1) DEFAULT 0,
    `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `about` (
    `id` INT(11) NOT NULL AUTO_INCREMENT,
    `avatar_path` VARCHAR(255) NOT NULL,
    `name` VARCHAR(50) NOT NULL,
    `title` VARCHAR(100) NOT NULL,
    `years` VARCHAR(20) NOT NULL,
    `projects` VARCHAR(20) NOT NULL,
    `intro` TEXT NOT NULL,
    `email` VARCHAR(100) NOT NULL,
    `home_photo_ids` VARCHAR(100) DEFAULT '1,2,3',
    `project_name` VARCHAR(100) DEFAULT '个人博客系统',
    `project_role` VARCHAR(50) DEFAULT '全栈设计与开发',
    `project_desc` TEXT,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `tech_stack` (
    `id` BIGINT NOT NULL AUTO_INCREMENT,
    `name` VARCHAR(50) NOT NULL,
    `sort_order` INT DEFAULT 0,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS `admin` (
    `id` INT(11) NOT NULL AUTO_INCREMENT,
    `username` VARCHAR(50) UNIQUE NOT NULL,
    `password` VARCHAR(255) NOT NULL,
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT IGNORE INTO `user` (`id`, `username`, `password`) VALUES (1, 'user', '123456');

INSERT IGNORE INTO `admin` (`id`, `username`, `password`) VALUES (1, 'admin', '123456');

INSERT IGNORE INTO `message` (`id`, `user_id`, `content`, `is_pinned`, `create_time`) VALUES
(1, 0, '这里是Blog的留言列表。', 1, NOW());

INSERT IGNORE INTO `about` (`id`, `avatar_path`, `name`, `title`, `years`, `projects`, `intro`, `email`, `home_photo_ids`, `project_name`, `project_role`, `project_desc`) 
VALUES (1, '/images/renwu.jpg', 'Yu', '全栈开发者', '1+', '5+', 
        '你好,我是 Yu。一名全栈开发者,专注后端架构与数据科学。致力于构建稳定高效的系统,以技术解决实际问题。', 
        '1190289@qq.com', '1,2,3',
        '个人博客系统 (Personal Blog)', '全栈设计与开发',
        '基于 Spring Boot 3 + MyBatis-Flex + Thymeleaf 构建的现代化博客。支持日志发布、相册管理、留言板互动及后台权限管理，集成 MySQL 持久化与 Lombok 简化开发。');

INSERT IGNORE INTO `tech_stack` (`id`, `name`, `sort_order`) VALUES 
(1, 'Java 21', 1),
(2, 'Spring Boot 3', 2),
(3, 'MyBatis-Flex', 3),
(4, 'MySQL', 4),
(5, 'Thymeleaf', 5),
(6, 'HTML5/CSS3', 6),
(7, 'Maven', 7),
(8, 'Lombok', 8);

INSERT IGNORE INTO `photos` (`id`, `img_url`, `title`) VALUES 
(1, '/uploads/1.jpg', '相册图片1'),
(2, '/uploads/2.jpg', '相册图片2'),
(3, '/uploads/3.jpg', '相册图片3'),
(4, '/uploads/4.jpg', '相册图片4'),
(5, '/uploads/5.jpg', '相册图片5'),
(6, '/uploads/6.jpg', '相册图片6');

INSERT IGNORE INTO `log` (`id`, `title`, `content`, `time`) VALUES
(1, 'Java Spring Boot 实战开发笔记', 'Spring Boot 核心在于约定优于配置。通过自动配置（Auto-configuration）和 Starter 依赖管理，极大地简化了 Spring 应用的搭建。实战中，建议优先使用 @ConfigurationProperties 管理配置，利用 Actuator 监控应用健康状态，并结合 Spring Security 实现安全控制。对于微服务场景，Spring Cloud 是最佳搭档。', '2025-09-18 09:30:00'),
(2, 'MyBatis-Flex 快速入门指南', 'MyBatis-Flex 相比原声 MyBatis，提供了更强大的 BaseMapper 接口，无需编写 XML 即可完成 CRUD。其核心特性包括：APT 自动生成 QueryWrapper，支持链式调用，代码提示友好；多租户、逻辑删除、乐观锁等插件开箱即用。不仅性能损耗极低，还能大幅提升开发效率。', '2025-09-15 14:20:00'),
(3, 'Web前端设计美学探讨', '现代 Web 设计趋向于简洁与功能性的统一。色彩搭配上，推荐使用低饱和度的莫兰迪色系或高对比度的黑白灰主调；排版上，注重留白（White Space）和字体层级，提升阅读体验。交互方面，微交互（Micro-interactions）如按钮悬停反馈、加载动画能显著增加产品的精致感。', '2025-09-12 16:55:00'),
(4, '深入理解 JVM 垃圾回收机制', 'JVM GC 机制核心在于分代收集理论。堆内存分为新生代（Young Gen）和老年代（Old Gen）。新生代常用复制算法（Survivor区），老年代常用标记-清除或标记-整理算法。CMS 收集器追求低停顿，G1 收集器则实现了可预测的停顿模型。JDK 11+ 推荐使用 ZGC，实现毫秒级停顿。', '2025-09-10 11:15:00'),
(5, 'Docker 容器化部署最佳实践', 'Docker 容器化的最佳实践包括：构建轻量级镜像，使用 Alpine 等精简基础镜像；利用多阶段构建（Multi-stage builds）减小最终镜像体积；由于容器是短暂的，务必通过 Volume 挂载持久化数据；安全方面，避免以 root 用户运行容器进程，并定期扫描镜像漏洞。', '2025-09-08 10:20:00'),
(6, 'Spring Cloud 微服务架构解析', 'Spring Cloud 提供了微服务全家桶解决方案。Eureka/Nacos 用于服务注册与发现；Ribbon/LoadBalancer 实现客户端负载均衡；Feign 简化服务间调用；Hystrix/Sentinel 提供熔断降级保护；Gateway 作为统一网关入口。架构设计时，需重点关注服务拆分粒度、分布式事务（Seata）及链路追踪（Sleuth/Zipkin）。', '2025-09-05 15:40:00'),
(7, 'Redis 缓存穿透与雪崩解决方案', '缓存穿透：查询不存在的数据导致请求直达 DB。解决方案：布隆过滤器（Bloom Filter）或缓存空对象。缓存雪崩：大量缓存同一时间过期。解决方案：给过期时间添加随机值，或使用 Redis 集群高可用。缓存击穿：热点 Key 过期。解决方案：互斥锁（Mutex Key）或逻辑过期策略。', '2025-09-02 09:10:00'),
(8, 'Git 版本控制进阶使用技巧', '除了基础的 add/commit/push，Git 还有很多高级技巧。git rebase -i 可以交互式整理提交记录，保持提交历史整洁；git cherry-pick 用于跨分支挑选特定提交；git stash 暂存工作区修改；git bisect 利用二分查找快速定位引入 Bug 的提交。掌握这些能极大提升协作效率。', '2025-08-30 13:25:00'),
(9, 'Linux 常用运维命令汇总', '运维核心命令：top/htop 监控系统负载；netstat -tulpn 查看端口占用；ps -ef | grep 查找进程；tail -f 实时查看日志；find / -name 查找文件；chmod/chown 修改权限；tar -zxvf 解压文件；df -h 查看磁盘空间；free -m 查看内存使用。', '2025-08-28 17:00:00'),
(10, 'Effective Java 读书笔记（一）', '《Effective Java》首章强调静态工厂方法优于构造器，因为它们有名称且不必每次创建新对象。Builder 模式在处理多参数构造器时更加优雅。单例模式推荐使用枚举类型实现，既防序列化破坏又防反射攻击。避免创建不必要的对象，优先使用基本类型而非装箱类型，尤其在循环中。', '2025-08-25 20:15:00'),
(11, 'MySQL 性能优化实战指南', 'MySQL 优化三板斧：索引、SQL 调优、架构设计。索引方面，遵循最左前缀原则，避免在索引列上做计算；SQL 方面，少用 SELECT *，用 EXPLAIN 分析执行计划；架构方面，读写分离、分库分表（Sharding）是应对高并发的终极手段。', '2025-08-22 14:30:00'),
(12, 'Vue3 组件化开发实践', 'Vue3 引入 Composition API，解决了 Options API 在大型组件中逻辑分散的问题。setup 语法糖让代码更精简。响应式系统基于 Proxy 重构，性能更好。开发中应充分利用 Provide/Inject 进行跨级通信，使用 Teleport 处理模态框，配合 Vue Router 和 Pinia 构建大型应用。', '2025-08-20 10:45:00'),
(13, '设计模式在实际项目中的应用', '设计模式不是死板的教条。策略模式（Strategy）可消除复杂的 if-else 逻辑；观察者模式（Observer）用于构建事件驱动系统；装饰器模式（Decorator）在不修改原有代码基础上扩展功能；单例模式（Singleton）常用于配置类或连接池管理。理解设计原则（SOLID）比死记模式更重要。', '2025-08-18 16:20:00'),
(14, 'Nginx 高性能Web服务器配置', 'Nginx 优化关键点：worker_processes 设置为 CPU 核心数；worker_connections 调大以支持更多并发；开启 gzip 压缩减少传输带宽；配置 upstream 实现负载均衡；设置 proxy_cache 缓存静态资源。安全方面，配置 SSL/TLS 证书，限制 IP 访问频率防 CC 攻击。', '2025-08-15 09:50:00'),
(15, 'TypeScript 类型系统深度解析', 'TypeScript 的强大在于类型系统。泛型（Generics）提供了灵活的代码复用能力；接口（Interface）与类型别名（Type Alias）用于定义数据结构；高级类型如 Pick, Omit, Partial 能基于现有类型转换出新类型。尽量避免使用 any，善用类型推断和联合类型，能有效减少运行时错误。', '2025-08-12 11:30:00');
