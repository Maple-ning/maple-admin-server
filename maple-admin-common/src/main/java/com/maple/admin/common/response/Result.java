package com.maple.admin.common.response;

public class Result<T> {

    private int code;

    private String msg;

    private T data;

    private Result() {
    }

    public static <T> Result<T> success(T data) {
        return new Result<>();
    }

    public static <T> Result<T> error(int code, String msg) {
        return new Result<>();
    }
}
