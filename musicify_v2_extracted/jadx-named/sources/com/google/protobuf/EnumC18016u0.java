package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18016u0 {
    private static final /* synthetic */ EnumC18016u0[] $VALUES;
    public static final EnumC18016u0 PROTO2;
    public static final EnumC18016u0 PROTO3;

    static {
        EnumC18016u0 enumC18016u0 = new EnumC18016u0("PROTO2", 0);
        PROTO2 = enumC18016u0;
        EnumC18016u0 enumC18016u1 = new EnumC18016u0("PROTO3", 1);
        PROTO3 = enumC18016u1;
        $VALUES = new EnumC18016u0[]{enumC18016u0, enumC18016u1};
    }

    public EnumC18016u0() {
        throw null;
    }

    public static EnumC18016u0 valueOf(String str) {
        return (EnumC18016u0) Enum.valueOf(EnumC18016u0.class, str);
    }

    public static EnumC18016u0[] values() {
        return (EnumC18016u0[]) $VALUES.clone();
    }
}
