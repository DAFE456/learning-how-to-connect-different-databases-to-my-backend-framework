package come.dafe.database;

import lombok.extern.java.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import javax.sql.DataSource;

@SpringBootApplication
@Log
public class DatabaseApplication implements CommandLineRunner {

    private final DataSource dataSource;

    DatabaseApplication(final DataSource dataSource) {
        this.dataSource = dataSource;
    }

	public static void main(String[] args) {
		SpringApplication.run(DatabaseApplication.class, args);
	}

    public void run(String... args) {
        log.info("Datasource:"+dataSource.toString());
        final JdbcTemplate restTemplate = new JdbcTemplate(dataSource);
        restTemplate.execute("Select 1");
    }
}
