package Qb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g CANCELLED;
    public static final g FAILED;
    public static final g SUCCESS;

    static {
        g gVar = new g("SUCCESS", 0);
        SUCCESS = gVar;
        g gVar2 = new g("FAILED", 1);
        FAILED = gVar2;
        g gVar3 = new g("CANCELLED", 2);
        CANCELLED = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        $VALUES = gVarArr;
        $ENTRIES = C4609h0.e(gVarArr);
    }

    public g() {
        throw null;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
