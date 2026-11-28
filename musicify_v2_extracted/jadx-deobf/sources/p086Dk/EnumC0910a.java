package p086Dk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: Dk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0910a {
    private static final /* synthetic */ EnumC0910a[] $VALUES;
    public static final EnumC0910a Line;
    public static final EnumC0910a None;
    public static final EnumC0910a Word;

    static {
        EnumC0910a enumC0910a = new EnumC0910a("None", 0);
        None = enumC0910a;
        EnumC0910a enumC0910a2 = new EnumC0910a("Line", 1);
        Line = enumC0910a2;
        EnumC0910a enumC0910a3 = new EnumC0910a("Word", 2);
        Word = enumC0910a3;
        $VALUES = new EnumC0910a[]{enumC0910a, enumC0910a2, enumC0910a3};
    }

    public EnumC0910a() {
        throw null;
    }

    public static EnumC0910a valueOf(String str) {
        return (EnumC0910a) Enum.valueOf(EnumC0910a.class, str);
    }

    public static EnumC0910a[] values() {
        return (EnumC0910a[]) $VALUES.clone();
    }
}
