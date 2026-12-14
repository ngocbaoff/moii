package com.example.stackmod;

public final class StackConfig {
    /** Giới hạn stack tối đa. Đổi số này nếu muốn (tối đa nên <= 9000). */
    public static final int MAX_STACK = 9000;

    /** Dùng nội bộ cho mixin đọc số lượng item qua mạng. */
    public static final ThreadLocal<Integer> NET_COUNT = new ThreadLocal<>();

    private StackConfig() {}
}
