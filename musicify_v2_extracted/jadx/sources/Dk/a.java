package Dk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static final /* synthetic */ a[] $VALUES;
    public static final a Line;
    public static final a None;
    public static final a Word;

    static {
        a aVar = new a("None", 0);
        None = aVar;
        a aVar2 = new a("Line", 1);
        Line = aVar2;
        a aVar3 = new a("Word", 2);
        Word = aVar3;
        $VALUES = new a[]{aVar, aVar2, aVar3};
    }

    public a() {
        throw null;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
