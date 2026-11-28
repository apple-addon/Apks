package p674hd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hd.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC18928J {
    private static final /* synthetic */ EnumC18928J[] $VALUES;
    public static final EnumC18928J DEFAULT;
    public static final EnumC18928J FALSE;
    public static final EnumC18928J TRUE;

    static {
        EnumC18928J enumC18928J = new EnumC18928J("TRUE", 0);
        TRUE = enumC18928J;
        EnumC18928J enumC18928J2 = new EnumC18928J("FALSE", 1);
        FALSE = enumC18928J2;
        EnumC18928J enumC18928J3 = new EnumC18928J("DEFAULT", 2);
        DEFAULT = enumC18928J3;
        $VALUES = new EnumC18928J[]{enumC18928J, enumC18928J2, enumC18928J3};
    }

    public EnumC18928J() {
        throw null;
    }

    public static EnumC18928J valueOf(String str) {
        return (EnumC18928J) Enum.valueOf(EnumC18928J.class, str);
    }

    public static EnumC18928J[] values() {
        return (EnumC18928J[]) $VALUES.clone();
    }
}
