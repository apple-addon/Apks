package Rh;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e BOUNDARY;
    public static final e END;
    public static final e IMMEDIATE;

    static {
        e eVar = new e("IMMEDIATE", 0);
        IMMEDIATE = eVar;
        e eVar2 = new e("BOUNDARY", 1);
        BOUNDARY = eVar2;
        e eVar3 = new e("END", 2);
        END = eVar3;
        $VALUES = new e[]{eVar, eVar2, eVar3};
    }

    public e() {
        throw null;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
