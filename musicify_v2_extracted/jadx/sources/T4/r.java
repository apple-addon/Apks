package T4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    private static final /* synthetic */ r[] $VALUES;
    public static final r ITEM_TO_PLACEHOLDER;
    public static final r PLACEHOLDER_POSITION_CHANGE;
    public static final r PLACEHOLDER_TO_ITEM;

    static {
        r rVar = new r("ITEM_TO_PLACEHOLDER", 0);
        ITEM_TO_PLACEHOLDER = rVar;
        r rVar2 = new r("PLACEHOLDER_TO_ITEM", 1);
        PLACEHOLDER_TO_ITEM = rVar2;
        r rVar3 = new r("PLACEHOLDER_POSITION_CHANGE", 2);
        PLACEHOLDER_POSITION_CHANGE = rVar3;
        $VALUES = new r[]{rVar, rVar2, rVar3};
    }

    public r() {
        throw null;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
