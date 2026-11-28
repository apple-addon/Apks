package p348qj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC6240c {
    private static final /* synthetic */ EnumC6240c[] $VALUES;
    public static final EnumC6240c FUNCTION;
    public static final EnumC6240c PROPERTY;
    public static final EnumC6240c PROPERTY_GETTER;
    public static final EnumC6240c PROPERTY_SETTER;

    static {
        EnumC6240c enumC6240c = new EnumC6240c("FUNCTION", 0);
        FUNCTION = enumC6240c;
        EnumC6240c enumC6240c2 = new EnumC6240c("PROPERTY", 1);
        PROPERTY = enumC6240c2;
        EnumC6240c enumC6240c3 = new EnumC6240c("PROPERTY_GETTER", 2);
        PROPERTY_GETTER = enumC6240c3;
        EnumC6240c enumC6240c4 = new EnumC6240c("PROPERTY_SETTER", 3);
        PROPERTY_SETTER = enumC6240c4;
        $VALUES = new EnumC6240c[]{enumC6240c, enumC6240c2, enumC6240c3, enumC6240c4};
    }

    public EnumC6240c() {
        throw null;
    }

    public static EnumC6240c valueOf(String str) {
        return (EnumC6240c) Enum.valueOf(EnumC6240c.class, str);
    }

    public static EnumC6240c[] values() {
        return (EnumC6240c[]) $VALUES.clone();
    }
}
