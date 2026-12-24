package com.huyaoban.springmvc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.huyaoban.springmvc.model.EchoRequest;

/**
 * echo 接口：接收用户输入文本，拼接固定字符串 "Hello LoopForge" 后以纯文本返回。
 *
 * GET  /echo?input=<文本>                       -> <input>Hello LoopForge
 * POST /echo   {"input":"<文本>"}（JSON 请求体）  -> <input>Hello LoopForge
 *
 * 响应统一为 text/plain;charset=UTF-8；缺少 input 或请求体非法时返回 400 及明文说明。
 */
@Controller
public class EchoController {

	/** 固定拼接串，与用户输入之间不额外插入空格/分隔符 */
	static final String SUFFIX = "Hello LoopForge";

	/**
	 * Spring 4.2 的 StringHttpMessageConverter 默认字符集为 ISO-8859-1，
	 * 因此必须在 produces 与 ResponseEntity 的 contentType 两处显式声明 UTF-8，否则中文会乱码。
	 */
	private static final MediaType TEXT_UTF8 = MediaType.parseMediaType("text/plain;charset=UTF-8");

	@ResponseBody
	@RequestMapping(value = "/echo", method = RequestMethod.GET, produces = "text/plain;charset=UTF-8")
	public ResponseEntity<String> echoByGet(
			@RequestParam(value = "input", required = false) String input) {
		if (input == null) {
			return badRequest("参数错误：缺少必填的 query 参数 input");
		}
		return ok(input + SUFFIX);
	}

	@ResponseBody
	@RequestMapping(value = "/echo", method = RequestMethod.POST, produces = "text/plain;charset=UTF-8")
	public ResponseEntity<String> echoByPost(
			@RequestBody(required = false) EchoRequest request) {
		if (request == null || request.getInput() == null) {
			return badRequest("参数错误：请求体须为 JSON，且必须包含非 null 的 input 字段");
		}
		return ok(request.getInput() + SUFFIX);
	}

	/**
	 * 非法 JSON / 字段类型不匹配时，Spring 默认只返回 400 空体，这里补充明文说明。
	 */
	@ResponseBody
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<String> handleUnreadable(HttpMessageNotReadableException e) {
		return badRequest("参数错误：请求体不是合法的 JSON 或字段类型不匹配");
	}

	private ResponseEntity<String> ok(String body) {
		return ResponseEntity.ok().contentType(TEXT_UTF8).body(body);
	}

	private ResponseEntity<String> badRequest(String message) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).contentType(TEXT_UTF8).body(message);
	}

}
