package p183Ic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ic.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC2358c {
    private static final /* synthetic */ EnumC2358c[] $VALUES;
    public static final EnumC2358c NONE;
    public static final EnumC2358c SOURCE;
    public static final EnumC2358c TRANSFORMED;

    static {
        EnumC2358c enumC2358c = new EnumC2358c("SOURCE", 0);
        SOURCE = enumC2358c;
        EnumC2358c enumC2358c2 = new EnumC2358c("TRANSFORMED", 1);
        TRANSFORMED = enumC2358c2;
        EnumC2358c enumC2358c3 = new EnumC2358c("NONE", 2);
        NONE = enumC2358c3;
        $VALUES = new EnumC2358c[]{enumC2358c, enumC2358c2, enumC2358c3};
    }

    public EnumC2358c() {
        throw null;
    }

    public static EnumC2358c valueOf(String str) {
        return (EnumC2358c) Enum.valueOf(EnumC2358c.class, str);
    }

    public static EnumC2358c[] values() {
        return (EnumC2358c[]) $VALUES.clone();
    }
}
