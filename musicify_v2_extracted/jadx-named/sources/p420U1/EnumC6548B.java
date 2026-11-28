package p420U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: U1.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC6548B {
    private static final /* synthetic */ EnumC6548B[] $VALUES;
    public static final EnumC6548B BOUNDS;
    public static final EnumC6548B NONE;

    static {
        EnumC6548B enumC6548B = new EnumC6548B("NONE", 0);
        NONE = enumC6548B;
        EnumC6548B enumC6548B2 = new EnumC6548B("BOUNDS", 1);
        BOUNDS = enumC6548B2;
        $VALUES = new EnumC6548B[]{enumC6548B, enumC6548B2};
    }

    public EnumC6548B() {
        throw null;
    }

    public static EnumC6548B valueOf(String str) {
        return (EnumC6548B) Enum.valueOf(EnumC6548B.class, str);
    }

    public static EnumC6548B[] values() {
        return (EnumC6548B[]) $VALUES.clone();
    }
}
