package com.huyaoban.springmvc.model;

import java.io.Serializable;

/**
 * echo 接口（POST）请求体对象，对应 JSON：{"input":"文本"}
 */
public class EchoRequest implements Serializable {

	private static final long serialVersionUID = 1L;

	private String input;

	public EchoRequest() {

	}

	public String getInput() {
		return input;
	}

	public void setInput(String input) {
		this.input = input;
	}

	@Override
	public String toString() {
		return "[input=" + input + "]";
	}

}
