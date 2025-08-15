package com.perry.macro.search.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @description MyBatis相关配置
 */
@Configuration
@EnableTransactionManagement
@MapperScan({"com.perry.macro.mapper","com.perry.macro.search.dao"})
public class MyBatisConfig {
}
