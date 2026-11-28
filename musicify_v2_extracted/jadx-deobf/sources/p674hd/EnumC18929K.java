package p674hd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: hd.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC18929K {
    private static final /* synthetic */ EnumC18929K[] $VALUES;
    public static final EnumC18929K ALL;
    public static final EnumC18929K CREATOR;
    public static final EnumC18929K FIELD;
    public static final EnumC18929K GETTER;
    public static final EnumC18929K IS_GETTER;
    public static final EnumC18929K NONE;
    public static final EnumC18929K SETTER;

    static {
        EnumC18929K enumC18929K = new EnumC18929K("GETTER", 0);
        GETTER = enumC18929K;
        EnumC18929K enumC18929K2 = new EnumC18929K("SETTER", 1);
        SETTER = enumC18929K2;
        EnumC18929K enumC18929K3 = new EnumC18929K("CREATOR", 2);
        CREATOR = enumC18929K3;
        EnumC18929K enumC18929K4 = new EnumC18929K("FIELD", 3);
        FIELD = enumC18929K4;
        EnumC18929K enumC18929K5 = new EnumC18929K("IS_GETTER", 4);
        IS_GETTER = enumC18929K5;
        EnumC18929K enumC18929K6 = new EnumC18929K("NONE", 5);
        NONE = enumC18929K6;
        EnumC18929K enumC18929K7 = new EnumC18929K("ALL", 6);
        ALL = enumC18929K7;
        $VALUES = new EnumC18929K[]{enumC18929K, enumC18929K2, enumC18929K3, enumC18929K4, enumC18929K5, enumC18929K6, enumC18929K7};
    }

    public EnumC18929K() {
        throw null;
    }

    public static EnumC18929K valueOf(String str) {
        return (EnumC18929K) Enum.valueOf(EnumC18929K.class, str);
    }

    public static EnumC18929K[] values() {
        return (EnumC18929K[]) $VALUES.clone();
    }
}
