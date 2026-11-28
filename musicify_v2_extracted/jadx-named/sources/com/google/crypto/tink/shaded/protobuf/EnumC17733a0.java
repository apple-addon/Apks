package com.google.crypto.tink.shaded.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC17733a0 {
    private static final /* synthetic */ EnumC17733a0[] $VALUES;
    public static final EnumC17733a0 PROTO2;
    public static final EnumC17733a0 PROTO3;

    static {
        EnumC17733a0 enumC17733a0 = new EnumC17733a0("PROTO2", 0);
        PROTO2 = enumC17733a0;
        EnumC17733a0 enumC17733a1 = new EnumC17733a0("PROTO3", 1);
        PROTO3 = enumC17733a1;
        $VALUES = new EnumC17733a0[]{enumC17733a0, enumC17733a1};
    }

    public EnumC17733a0() {
        throw null;
    }

    public static EnumC17733a0 valueOf(String str) {
        return (EnumC17733a0) Enum.valueOf(EnumC17733a0.class, str);
    }

    public static EnumC17733a0[] values() {
        return (EnumC17733a0[]) $VALUES.clone();
    }
}
