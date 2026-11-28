package Dg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e IGNORE_CACHE_EXPIRATION;
    public static final e SKIP_CACHE_LOOKUP;
    public static final e USE_CACHE;

    static {
        e eVar = new e("USE_CACHE", 0);
        USE_CACHE = eVar;
        e eVar2 = new e("SKIP_CACHE_LOOKUP", 1);
        SKIP_CACHE_LOOKUP = eVar2;
        e eVar3 = new e("IGNORE_CACHE_EXPIRATION", 2);
        IGNORE_CACHE_EXPIRATION = eVar3;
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
