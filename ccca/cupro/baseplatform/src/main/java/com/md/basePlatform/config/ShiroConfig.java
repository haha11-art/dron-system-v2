package com.md.basePlatform.config;

/**
 * Shiro安全配置类
 */
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.servlet.Filter;
import java.util.LinkedHashMap;
import java.util.Map;

@Configuration
public class ShiroConfig {

    @Bean(name = "shiroFilterFactoryBean")
    public ShiroFilterFactoryBean shiroFilterFactoryBean(SecurityManager securityManager) {
        ShiroFilterFactoryBean shiroFilter = new ShiroFilterFactoryBean();
        shiroFilter.setSecurityManager(securityManager);
        
        // 设置登录URL
        shiroFilter.setLoginUrl("/api/v1/auth/login");
        
        // 过滤器链定义
        Map<String, String> filterChainDefinitionMap = new LinkedHashMap<>();
        
        // 认证接口允许匿名访问
        filterChainDefinitionMap.put("/api/v1/auth/**", "anon");
        // 其他 API 需要认证（开发阶段暂时全部放开）
        filterChainDefinitionMap.put("/api/**", "anon");
        filterChainDefinitionMap.put("/static/**", "anon");
        
        shiroFilter.setFilterChainDefinitionMap(filterChainDefinitionMap);
        
        return shiroFilter;
    }
}
