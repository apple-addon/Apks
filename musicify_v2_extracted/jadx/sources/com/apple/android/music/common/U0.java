package com.apple.android.music.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 {
    private static final /* synthetic */ U0[] $VALUES;
    public static final U0 CACHED;
    public static final U0 CONFIRMATION_REQUIRED;
    public static final U0 FAIL;
    public static final U0 FAIL_RETRY_SUGGESTED;
    public static final U0 LOADING;
    public static final U0 NETWORK_FAIL;
    public static final U0 NONE;
    public static final U0 SUCCESS;

    static {
        U0 u9 = new U0("NONE", 0);
        NONE = u9;
        U0 u10 = new U0("LOADING", 1);
        LOADING = u10;
        U0 u11 = new U0("CACHED", 2);
        CACHED = u11;
        U0 u12 = new U0("SUCCESS", 3);
        SUCCESS = u12;
        U0 u13 = new U0("FAIL", 4);
        FAIL = u13;
        U0 u14 = new U0("NETWORK_FAIL", 5);
        NETWORK_FAIL = u14;
        U0 u15 = new U0("FAIL_RETRY_SUGGESTED", 6);
        FAIL_RETRY_SUGGESTED = u15;
        U0 u16 = new U0("CONFIRMATION_REQUIRED", 7);
        CONFIRMATION_REQUIRED = u16;
        $VALUES = new U0[]{u9, u10, u11, u12, u13, u14, u15, u16};
    }

    public U0() {
        throw null;
    }

    public static U0 valueOf(String str) {
        return (U0) Enum.valueOf(U0.class, str);
    }

    public static U0[] values() {
        return (U0[]) $VALUES.clone();
    }
}
