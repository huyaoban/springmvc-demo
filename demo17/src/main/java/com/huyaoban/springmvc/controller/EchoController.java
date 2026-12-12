package com.huyaoban.springmvc.controller;

import java.nio.charset.Charset;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * echo接口示例：接收查询参数message，拼接固定文案"Hello LoopForge"后以纯文本输出。
 *
 * 说明：
 * 1. 使用@RequestParam(required = false)而不是默认的required = true，
 * 参数缺失时由方法内部判空返回400与约定文案，避免Spring抛出
 * MissingServletRequestParameterException后返回框架默认错误页。
 * 2. 通过ResponseEntity显式设置Content-Type: text/plain;charset=UTF-8，
 * 保证响应头声明的字符集与响应体实际编码一致，中文原样回显。
 */
@Controller
public class EchoController {

	/** 固定后缀，拼接在用户输入之后。 */
	static final String GREETING = "Hello LoopForge";

	/** 输入缺失或为空白时的错误文案。 */
	static final String BLANK_MESSAGE_ERROR = "message must not be blank";

	private static final MediaType TEXT_PLAIN_UTF8 = new MediaType("text", "plain", Charset.forName("UTF-8"));

	@RequestMapping(value = "/echo", method = RequestMethod.GET)
	public ResponseEntity<String> echo(@RequestParam(value = "message", required = false) String message) {
		String normalized = (message == null) ? "" : message.trim();
		if (normalized.isEmpty()) {
			return text(BLANK_MESSAGE_ERROR, HttpStatus.BAD_REQUEST);
		}
		return text(normalized + " " + GREETING, HttpStatus.OK);
	}

	private ResponseEntity<String> text(String body, HttpStatus status) {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(TEXT_PLAIN_UTF8);
		return new ResponseEntity<String>(body, headers, status);
	}
}
