package O1;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    public static final n Ltr;
    public static final n Rtl;

    static {
        n nVar = new n("Ltr", 0);
        Ltr = nVar;
        n nVar2 = new n("Rtl", 1);
        Rtl = nVar2;
        n[] nVarArr = {nVar, nVar2};
        $VALUES = nVarArr;
        $ENTRIES = C4609h0.e(nVarArr);
    }

    public n() {
        throw null;
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }
}
