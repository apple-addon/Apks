package p101Ed;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Ed.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC1063e {
    private static final /* synthetic */ EnumC1063e[] $VALUES;
    public static final EnumC1063e DEFAULT;
    public static final EnumC1063e HIGHEST;
    public static final EnumC1063e VERY_LOW;

    static {
        EnumC1063e enumC1063e = new EnumC1063e("DEFAULT", 0);
        DEFAULT = enumC1063e;
        EnumC1063e enumC1063e2 = new EnumC1063e("VERY_LOW", 1);
        VERY_LOW = enumC1063e2;
        EnumC1063e enumC1063e3 = new EnumC1063e("HIGHEST", 2);
        HIGHEST = enumC1063e3;
        $VALUES = new EnumC1063e[]{enumC1063e, enumC1063e2, enumC1063e3};
    }

    public EnumC1063e() {
        throw null;
    }

    public static EnumC1063e valueOf(String str) {
        return (EnumC1063e) Enum.valueOf(EnumC1063e.class, str);
    }

    public static EnumC1063e[] values() {
        return (EnumC1063e[]) $VALUES.clone();
    }
}
