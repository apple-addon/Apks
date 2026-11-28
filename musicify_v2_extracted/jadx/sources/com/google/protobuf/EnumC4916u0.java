package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.protobuf.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4916u0 {
    private static final /* synthetic */ EnumC4916u0[] $VALUES;
    public static final EnumC4916u0 PROTO2;
    public static final EnumC4916u0 PROTO3;

    static {
        EnumC4916u0 enumC4916u0 = new EnumC4916u0("PROTO2", 0);
        PROTO2 = enumC4916u0;
        EnumC4916u0 enumC4916u1 = new EnumC4916u0("PROTO3", 1);
        PROTO3 = enumC4916u1;
        $VALUES = new EnumC4916u0[]{enumC4916u0, enumC4916u1};
    }

    public EnumC4916u0() {
        throw null;
    }

    public static EnumC4916u0 valueOf(String str) {
        return (EnumC4916u0) Enum.valueOf(EnumC4916u0.class, str);
    }

    public static EnumC4916u0[] values() {
        return (EnumC4916u0[]) $VALUES.clone();
    }
}
