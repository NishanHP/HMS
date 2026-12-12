package com.example.HMS;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class HmsApplicationTests {

	@Autowired
	JdbcTemplate jdbc;

	@Test
	void flywayCreatedUsersTable() {
		Integer count = jdbc.queryForObject("select count(*) from users", Integer.class);
		assertThat(count).isZero();
	}

}
