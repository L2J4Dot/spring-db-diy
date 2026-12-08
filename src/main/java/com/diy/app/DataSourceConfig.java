package com.diy.app;

import com.diy.framework.context.annotation.Bean;
import com.diy.framework.context.annotation.Component;
import com.diy.framework.jdbc.datasource.DataSource;
import com.diy.framework.jdbc.datasource.DriverManagerDataSource;

import static com.diy.common.ConnectionConst.*;

@Component
public class DataSourceConfig {

    @Bean
    public DataSource dataSource() {
        return new DriverManagerDataSource(JDBC_URL, JDBC_USER_NAME, JDBC_PASSWORD);
    }
}
