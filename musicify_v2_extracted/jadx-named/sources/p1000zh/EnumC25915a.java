package p1000zh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: zh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC25915a {
    private static final /* synthetic */ EnumC25915a[] $VALUES;
    public static final EnumC25915a BUFFER;
    public static final EnumC25915a DROP;
    public static final EnumC25915a ERROR;
    public static final EnumC25915a LATEST;
    public static final EnumC25915a MISSING;

    static {
        EnumC25915a enumC25915a = new EnumC25915a("MISSING", 0);
        MISSING = enumC25915a;
        EnumC25915a enumC25915a2 = new EnumC25915a("ERROR", 1);
        ERROR = enumC25915a2;
        EnumC25915a enumC25915a3 = new EnumC25915a("BUFFER", 2);
        BUFFER = enumC25915a3;
        EnumC25915a enumC25915a4 = new EnumC25915a("DROP", 3);
        DROP = enumC25915a4;
        EnumC25915a enumC25915a5 = new EnumC25915a("LATEST", 4);
        LATEST = enumC25915a5;
        $VALUES = new EnumC25915a[]{enumC25915a, enumC25915a2, enumC25915a3, enumC25915a4, enumC25915a5};
    }

    public EnumC25915a() {
        throw null;
    }

    public static EnumC25915a valueOf(String str) {
        return (EnumC25915a) Enum.valueOf(EnumC25915a.class, str);
    }

    public static EnumC25915a[] values() {
        return (EnumC25915a[]) $VALUES.clone();
    }
}
