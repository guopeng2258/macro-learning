package com.perry.monolith.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @description MyBatis相关配置
 */
@Configuration
@EnableTransactionManagement
@MapperScan({"com.perry.monolith.mbg.mapper","com.perry.monolith.dao"})
public class MyBatisConfig {
}
