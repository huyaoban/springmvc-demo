package com.huyaoban.springmvc.test;

import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.CoreMatchers.containsString;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.io.UnsupportedEncodingException;

import org.junit.Before;
import org.junit.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.huyaoban.springmvc.controller.EchoController;

/**
 * EchoController 的 MockMvc standalone 单元测试（不启动 Servlet 容器）。
 * 覆盖验收标准 AC-2 ~ AC-6。
 */
public class EchoControllerTest {

	private static final String SUFFIX = "Hello LoopForge";

	private MockMvc mockMvc;

	@Before
	public void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(new EchoController()).build();
	}

	// ---------- GET ----------

	@Test
	public void getShouldEchoAndAppendSuffix() throws Exception {
		mockMvc.perform(get("/echo").param("input", "Hi"))
				.andExpect(status().isOk())
				.andExpect(header().string("Content-Type", allOf(containsString("text/plain"), containsString("UTF-8"))))
				.andExpect(content().string(equalTo("Hi" + SUFFIX)));
	}

	@Test
	public void getShouldEchoChineseInUtf8() throws Exception {
		mockMvc.perform(get("/echo").param("input", "你好"))
				.andExpect(status().isOk())
				.andExpect(header().string("Content-Type", allOf(containsString("text/plain"), containsString("UTF-8"))))
				.andExpect(content().string(equalTo("你好" + SUFFIX)));
	}

	@Test
	public void getShouldAcceptEmptyString() throws Exception {
		mockMvc.perform(get("/echo").param("input", ""))
				.andExpect(status().isOk())
				.andExpect(content().string(equalTo(SUFFIX)));
	}

	@Test
	public void getShouldReturn400WhenInputMissing() throws Exception {
		mockMvc.perform(get("/echo"))
				.andExpect(status().isBadRequest())
				.andExpect(header().string("Content-Type", allOf(containsString("text/plain"), containsString("UTF-8"))))
				.andExpect(content().string(containsString("input")));
	}

	// ---------- POST ----------

	@Test
	public void postShouldEchoAndAppendSuffix() throws Exception {
		mockMvc.perform(post("/echo").contentType(MediaType.APPLICATION_JSON).content(json("{\"input\":\"Hi\"}")))
				.andExpect(status().isOk())
				.andExpect(header().string("Content-Type", allOf(containsString("text/plain"), containsString("UTF-8"))))
				.andExpect(content().string(equalTo("Hi" + SUFFIX)));
	}

	@Test
	public void postShouldEchoChineseInUtf8() throws Exception {
		mockMvc.perform(post("/echo").contentType(MediaType.APPLICATION_JSON).content(json("{\"input\":\"你好\"}")))
				.andExpect(status().isOk())
				.andExpect(header().string("Content-Type", allOf(containsString("text/plain"), containsString("UTF-8"))))
				.andExpect(content().string(equalTo("你好" + SUFFIX)));
	}

	@Test
	public void postShouldAcceptEmptyString() throws Exception {
		mockMvc.perform(post("/echo").contentType(MediaType.APPLICATION_JSON).content(json("{\"input\":\"\"}")))
				.andExpect(status().isOk())
				.andExpect(content().string(equalTo(SUFFIX)));
	}

	@Test
	public void postShouldReturn400WhenInputFieldAbsent() throws Exception {
		mockMvc.perform(post("/echo").contentType(MediaType.APPLICATION_JSON).content(json("{}")))
				.andExpect(status().isBadRequest())
				.andExpect(content().string(containsString("input")));
	}

	@Test
	public void postShouldReturn400WhenInputIsNull() throws Exception {
		mockMvc.perform(post("/echo").contentType(MediaType.APPLICATION_JSON).content(json("{\"input\":null}")))
				.andExpect(status().isBadRequest())
				.andExpect(content().string(containsString("input")));
	}

	@Test
	public void postShouldReturn400WhenJsonIsMalformed() throws Exception {
		mockMvc.perform(post("/echo").contentType(MediaType.APPLICATION_JSON).content(json("{\"input\":")))
				.andExpect(status().isBadRequest())
				.andExpect(content().string(containsString("JSON")));
	}

	@Test
	public void postShouldReturn400WhenBodyIsEmpty() throws Exception {
		mockMvc.perform(post("/echo").contentType(MediaType.APPLICATION_JSON).content(new byte[0]))
				.andExpect(status().isBadRequest())
				.andExpect(content().string(containsString("input")));
	}

	private static byte[] json(String text) throws UnsupportedEncodingException {
		return text.getBytes("UTF-8");
	}

}
