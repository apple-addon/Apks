package Z5;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ l[] $VALUES;
    public static final l IGNORE;
    public static final l RESPECT_ALL;
    public static final l RESPECT_PERFORMANCE;

    static {
        l lVar = new l("IGNORE", 0);
        IGNORE = lVar;
        l lVar2 = new l("RESPECT_PERFORMANCE", 1);
        RESPECT_PERFORMANCE = lVar2;
        l lVar3 = new l("RESPECT_ALL", 2);
        RESPECT_ALL = lVar3;
        l[] lVarArr = {lVar, lVar2, lVar3};
        $VALUES = lVarArr;
        $ENTRIES = C4609h0.e(lVarArr);
    }

    public l() {
        throw null;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
