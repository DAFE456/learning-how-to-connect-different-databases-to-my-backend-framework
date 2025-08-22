package com.example.pdatabase;

import lombok.extern.java.Log;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@SpringBootApplication
@Log

public class PdatabaseApplication {
    private final DataSource dataSource;
    PdatabaseApplication(final DataSource dataSource) {
        this.dataSource = dataSource;
    }


	public static void main(String[] args) {
		SpringApplication.run(PdatabaseApplication.class, args);
	}
    public void run(final String ... args) {
        log.info("Datasource ="+dataSource.toString());
        final JdbcTemplate x = new JdbcTemplate(dataSource);
        x.execute("Select 1");
    }

}
