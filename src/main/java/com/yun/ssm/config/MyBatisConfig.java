package com.yun.ssm.config;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

/**
 * MyBatis 配置文件
 * - SqlSessionFactory 配置
 * - 全局 MyBatis 设置
 * - Mapper 扫描
 */
@Configuration
@MapperScan("com.yun.ssm.mapper")
public class MyBatisConfig {

    @Bean
    public SqlSessionFactory sqlSessionFactory(DataSource dataSource) throws Exception {
        SqlSessionFactoryBean factoryBean = new SqlSessionFactoryBean();
        factoryBean.setDataSource(dataSource);

        // 自动扫描 domain 包下的所有类作为别名
        factoryBean.setTypeAliasesPackage("com.yun.ssm.domain");

        // 全局 MyBatis 配置（等价 <settings>）
        org.apache.ibatis.session.Configuration configuration = new org.apache.ibatis.session.Configuration();
        configuration.setMapUnderscoreToCamelCase(true);  // 下划线转驼峰
        factoryBean.setConfiguration(configuration);

        return factoryBean.getObject();
    }

}
