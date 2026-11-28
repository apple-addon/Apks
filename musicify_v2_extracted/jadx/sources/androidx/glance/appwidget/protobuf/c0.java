package androidx.glance.appwidget.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {
    private static final /* synthetic */ c0[] $VALUES;
    public static final c0 EDITIONS;
    public static final c0 PROTO2;
    public static final c0 PROTO3;

    static {
        c0 c0Var = new c0("PROTO2", 0);
        PROTO2 = c0Var;
        c0 c0Var2 = new c0("PROTO3", 1);
        PROTO3 = c0Var2;
        c0 c0Var3 = new c0("EDITIONS", 2);
        EDITIONS = c0Var3;
        $VALUES = new c0[]{c0Var, c0Var2, c0Var3};
    }

    public c0() {
        throw null;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) $VALUES.clone();
    }
}
