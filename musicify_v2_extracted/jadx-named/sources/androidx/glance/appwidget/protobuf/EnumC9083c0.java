package androidx.glance.appwidget.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9083c0 {
    private static final /* synthetic */ EnumC9083c0[] $VALUES;
    public static final EnumC9083c0 EDITIONS;
    public static final EnumC9083c0 PROTO2;
    public static final EnumC9083c0 PROTO3;

    static {
        EnumC9083c0 enumC9083c0 = new EnumC9083c0("PROTO2", 0);
        PROTO2 = enumC9083c0;
        EnumC9083c0 enumC9083c1 = new EnumC9083c0("PROTO3", 1);
        PROTO3 = enumC9083c1;
        EnumC9083c0 enumC9083c2 = new EnumC9083c0("EDITIONS", 2);
        EDITIONS = enumC9083c2;
        $VALUES = new EnumC9083c0[]{enumC9083c0, enumC9083c1, enumC9083c2};
    }

    public EnumC9083c0() {
        throw null;
    }

    public static EnumC9083c0 valueOf(String str) {
        return (EnumC9083c0) Enum.valueOf(EnumC9083c0.class, str);
    }

    public static EnumC9083c0[] values() {
        return (EnumC9083c0[]) $VALUES.clone();
    }
}
