package com.maple.admin.common.constant;

public enum StatusCode {

    SUCCESS(200, "成功"),
    SYSTEM_ERROR(500, "系统繁忙");

    private final int code;

    private final String msg;

    StatusCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
