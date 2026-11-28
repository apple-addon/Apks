package p838qj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC22847c {
    private static final /* synthetic */ EnumC22847c[] $VALUES;
    public static final EnumC22847c FUNCTION;
    public static final EnumC22847c PROPERTY;
    public static final EnumC22847c PROPERTY_GETTER;
    public static final EnumC22847c PROPERTY_SETTER;

    static {
        EnumC22847c enumC22847c = new EnumC22847c("FUNCTION", 0);
        FUNCTION = enumC22847c;
        EnumC22847c enumC22847c2 = new EnumC22847c("PROPERTY", 1);
        PROPERTY = enumC22847c2;
        EnumC22847c enumC22847c3 = new EnumC22847c("PROPERTY_GETTER", 2);
        PROPERTY_GETTER = enumC22847c3;
        EnumC22847c enumC22847c4 = new EnumC22847c("PROPERTY_SETTER", 3);
        PROPERTY_SETTER = enumC22847c4;
        $VALUES = new EnumC22847c[]{enumC22847c, enumC22847c2, enumC22847c3, enumC22847c4};
    }

    public EnumC22847c() {
        throw null;
    }

    public static EnumC22847c valueOf(String str) {
        return (EnumC22847c) Enum.valueOf(EnumC22847c.class, str);
    }

    public static EnumC22847c[] values() {
        return (EnumC22847c[]) $VALUES.clone();
    }
}
