package com.md.basePlatform.config;

/**
 * Shiro Realm 配置
 * 提供基本的身份验证支持
 */
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.realm.AuthenticatingRealm;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ShiroRealmConfig {
    
    /**
     * 创建自定义 Realm
     * 这里提供一个简单的实现，实际项目中应该连接数据库
     */
    @Bean
    public AuthenticatingRealm customRealm() {
        CustomRealm realm = new CustomRealm();
        
        // 配置密码加密（可选）
        HashedCredentialsMatcher matcher = new HashedCredentialsMatcher();
        matcher.setHashAlgorithmName("md5");
        matcher.setHashIterations(1);
        realm.setCredentialsMatcher(matcher);
        
        return realm;
    }
    
    /**
     * 自定义 Realm 实现
     */
    static class CustomRealm extends AuthenticatingRealm {
        
        public CustomRealm() {
            setName("CustomRealm");
        }
        
        @Override
        protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
            // 这里应该从数据库查询用户信息
            // 简单示例：假设用户名和密码都是 "admin"
            String username = (String) token.getPrincipal();
            
            // TODO: 实际项目中应该从数据库查询用户
            // if (!"admin".equals(username)) {
            //     throw new AuthenticationException("用户不存在");
            // }
            
            // 返回认证信息（密码应该是加密后的）
            // 这里为了演示，暂时不做严格验证
            return new SimpleAuthenticationInfo(username, "", getName());
        }
    }
}
