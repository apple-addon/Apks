package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC8919b0 {
    private static final /* synthetic */ EnumC8919b0[] $VALUES;
    public static final EnumC8919b0 EDITIONS;
    public static final EnumC8919b0 PROTO2;
    public static final EnumC8919b0 PROTO3;

    static {
        EnumC8919b0 enumC8919b0 = new EnumC8919b0("PROTO2", 0);
        PROTO2 = enumC8919b0;
        EnumC8919b0 enumC8919b1 = new EnumC8919b0("PROTO3", 1);
        PROTO3 = enumC8919b1;
        EnumC8919b0 enumC8919b2 = new EnumC8919b0("EDITIONS", 2);
        EDITIONS = enumC8919b2;
        $VALUES = new EnumC8919b0[]{enumC8919b0, enumC8919b1, enumC8919b2};
    }

    public EnumC8919b0() {
        throw null;
    }

    public static EnumC8919b0 valueOf(String str) {
        return (EnumC8919b0) Enum.valueOf(EnumC8919b0.class, str);
    }

    public static EnumC8919b0[] values() {
        return (EnumC8919b0[]) $VALUES.clone();
    }
}
