package com.huyaoban.springmvc.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.huyaoban.springmvc.controller.EchoController;

/**
 * EchoController的纯单元测试：直接调用控制器方法，不启动Spring上下文、不依赖Servlet容器。
 */
public class EchoControllerTest {

	private final EchoController controller = new EchoController();

	@Test
	public void echoReturnsInputFollowedByGreeting() {
		ResponseEntity<String> response = controller.echo("world");

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals("world Hello LoopForge", response.getBody());

		String contentType = String.valueOf(response.getHeaders().getContentType());
		assertTrue("Content-Type应以text/plain开头，实际为：" + contentType, contentType.startsWith("text/plain"));
		assertTrue("Content-Type应包含charset=UTF-8，实际为：" + contentType, contentType.contains("charset=UTF-8"));
	}

	@Test
	public void echoTrimsSurroundingWhitespace() {
		ResponseEntity<String> response = controller.echo("  hi  ");

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals("hi Hello LoopForge", response.getBody());
	}

	@Test
	public void echoKeepsUtf8Input() {
		ResponseEntity<String> response = controller.echo("你好");

		assertEquals(HttpStatus.OK, response.getStatusCode());
		assertEquals("你好 Hello LoopForge", response.getBody());
	}

	@Test
	public void missingMessageReturns400() {
		ResponseEntity<String> response = controller.echo(null);

		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
		assertEquals("message must not be blank", response.getBody());
	}

	@Test
	public void blankMessageReturns400() {
		ResponseEntity<String> response = controller.echo("   ");

		assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
		assertEquals("message must not be blank", response.getBody());
	}
}
