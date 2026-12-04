package com.huyaoban.springmvc.config;

import java.io.Serializable;

public class Result<T> implements Serializable {
	private static final long serialVersionUID = 1L;

	// 200成功
	private int code;

	// 返回消息，成功为“success”，失败为具体失败信息
	private String desc;

	// 返回数据
	private T data;

	public Result() {
	}

	public Result(int code, String desc) {
		this.code = code;
		this.desc = desc;
	}

	public Result(int code, String desc, T data) {
		this.code = code;
		this.desc = desc;
		this.data = data;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	@Override
	public String toString() {
		return "Result{" + "code=" + code + ", desc='" + desc + '\''
				+ ", data=" + data + '}';
	}

}
