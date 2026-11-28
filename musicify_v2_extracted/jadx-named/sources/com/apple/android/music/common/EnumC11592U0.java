package com.apple.android.music.common;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.common.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC11592U0 {
    private static final /* synthetic */ EnumC11592U0[] $VALUES;
    public static final EnumC11592U0 CACHED;
    public static final EnumC11592U0 CONFIRMATION_REQUIRED;
    public static final EnumC11592U0 FAIL;
    public static final EnumC11592U0 FAIL_RETRY_SUGGESTED;
    public static final EnumC11592U0 LOADING;
    public static final EnumC11592U0 NETWORK_FAIL;
    public static final EnumC11592U0 NONE;
    public static final EnumC11592U0 SUCCESS;

    static {
        EnumC11592U0 enumC11592U0 = new EnumC11592U0("NONE", 0);
        NONE = enumC11592U0;
        EnumC11592U0 enumC11592U1 = new EnumC11592U0("LOADING", 1);
        LOADING = enumC11592U1;
        EnumC11592U0 enumC11592U2 = new EnumC11592U0("CACHED", 2);
        CACHED = enumC11592U2;
        EnumC11592U0 enumC11592U3 = new EnumC11592U0("SUCCESS", 3);
        SUCCESS = enumC11592U3;
        EnumC11592U0 enumC11592U4 = new EnumC11592U0("FAIL", 4);
        FAIL = enumC11592U4;
        EnumC11592U0 enumC11592U5 = new EnumC11592U0("NETWORK_FAIL", 5);
        NETWORK_FAIL = enumC11592U5;
        EnumC11592U0 enumC11592U6 = new EnumC11592U0("FAIL_RETRY_SUGGESTED", 6);
        FAIL_RETRY_SUGGESTED = enumC11592U6;
        EnumC11592U0 enumC11592U7 = new EnumC11592U0("CONFIRMATION_REQUIRED", 7);
        CONFIRMATION_REQUIRED = enumC11592U7;
        $VALUES = new EnumC11592U0[]{enumC11592U0, enumC11592U1, enumC11592U2, enumC11592U3, enumC11592U4, enumC11592U5, enumC11592U6, enumC11592U7};
    }

    public EnumC11592U0() {
        throw null;
    }

    public static EnumC11592U0 valueOf(String str) {
        return (EnumC11592U0) Enum.valueOf(EnumC11592U0.class, str);
    }

    public static EnumC11592U0[] values() {
        return (EnumC11592U0[]) $VALUES.clone();
    }
}
