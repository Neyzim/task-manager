package com.task.taskmanager;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "jwt.secret=chave-usada-apenas-nos-testes-automatizados")
class TaskManagerApplicationTests {

	@Test
	void contextLoads() {
	}

}
