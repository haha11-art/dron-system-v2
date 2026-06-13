package com.md.basePlatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 无人机信息管理系统 - 应用启动类
 * 
 * 这是Spring Boot应用的入口点，负责启动整个应用程序
 * Spring Boot会自动配置Tomcat服务器、加载配置文件、初始化Bean等
 */
@SpringBootApplication  // 组合注解：@Configuration + @EnableAutoConfiguration + @ComponentScan
public class BasePlatformApplication {

	/**
	 * 主方法 - 程序入口
	 * SpringApplication.run() 会：
	 * 1. 创建Spring应用上下文
	 * 2. 扫描并注册所有Bean（Controller、Service、Mapper等）
	 * 3. 启动内嵌的Tomcat服务器
	 * 4. 监听8080端口，等待HTTP请求
	 */
	public static void main(String[] args) {
		SpringApplication.run(BasePlatformApplication.class, args);
		System.out.println("====================================");
		System.out.println("无人机信息管理系统启动成功！");
		System.out.println("访问地址: http://localhost:8080");
		System.out.println("====================================");
	}

}
