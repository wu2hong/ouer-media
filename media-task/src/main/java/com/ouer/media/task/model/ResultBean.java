package com.ouer.media.task.model;

import java.io.Serializable;

public class ResultBean<T> implements Serializable {
    public static final int SUCCESS = 0;
    public static final int FAIL = 1;
    public static final int FAIL_VALID = 2;

    public static final String msgSuccess = "success";

    private String msg;
    private T data;
    private int code = SUCCESS;

    private ResultBean(String msg, int code, T data) {
        this.msg = msg;
        this.code = code;
        this.data = data;
    }

    public static <T> ResultBean<T> success() {
        return new ResultBean<>(msgSuccess, SUCCESS, null);
    }

    public static <T> ResultBean<T> success(T data) {
        return new ResultBean<>(msgSuccess, SUCCESS, data);
    }

    public static <T> ResultBean<T> failed(String msg) {
        return new ResultBean<>(msg, FAIL, null);
    }

    public static <T> ResultBean<T> failed(String msg, int code) {
        return new ResultBean<>(msg, code, null);
    }

    public void setCode(int code) {
        this.code = code;
    }

    public int getCode() {
        return this.code;
    }

    public void setData(T data) {
        this.data = data;
    }

    public T getData() {
        return this.data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return this.msg;
    }

}
