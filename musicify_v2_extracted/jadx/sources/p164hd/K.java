package p164hd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K {
    private static final /* synthetic */ K[] $VALUES;
    public static final K ALL;
    public static final K CREATOR;
    public static final K FIELD;
    public static final K GETTER;
    public static final K IS_GETTER;
    public static final K NONE;
    public static final K SETTER;

    static {
        K k10 = new K("GETTER", 0);
        GETTER = k10;
        K k11 = new K("SETTER", 1);
        SETTER = k11;
        K k12 = new K("CREATOR", 2);
        CREATOR = k12;
        K k13 = new K("FIELD", 3);
        FIELD = k13;
        K k14 = new K("IS_GETTER", 4);
        IS_GETTER = k14;
        K k15 = new K("NONE", 5);
        NONE = k15;
        K k16 = new K("ALL", 6);
        ALL = k16;
        $VALUES = new K[]{k10, k11, k12, k13, k14, k15, k16};
    }

    public K() {
        throw null;
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) $VALUES.clone();
    }
}
