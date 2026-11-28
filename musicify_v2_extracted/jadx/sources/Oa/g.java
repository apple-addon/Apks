package Oa;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g CELLULAR;
    public static final g UNKNOWN;
    public static final g WIFI;
    public static final g WIRED;

    static {
        g gVar = new g("UNKNOWN", 0);
        UNKNOWN = gVar;
        g gVar2 = new g("WIFI", 1);
        WIFI = gVar2;
        g gVar3 = new g("CELLULAR", 2);
        CELLULAR = gVar3;
        g gVar4 = new g("WIRED", 3);
        WIRED = gVar4;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4};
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
