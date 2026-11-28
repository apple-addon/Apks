package K1;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g Ltr;
    public static final g Rtl;

    static {
        g gVar = new g("Ltr", 0);
        Ltr = gVar;
        g gVar2 = new g("Rtl", 1);
        Rtl = gVar2;
        g[] gVarArr = {gVar, gVar2};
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
