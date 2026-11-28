package Fi;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final p BINARY;
    public static final p RUNTIME;
    public static final p SOURCE;

    static {
        p pVar = new p("RUNTIME", 0);
        RUNTIME = pVar;
        p pVar2 = new p("BINARY", 1);
        BINARY = pVar2;
        p pVar3 = new p("SOURCE", 2);
        SOURCE = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        $VALUES = pVarArr;
        $ENTRIES = C4609h0.e(pVarArr);
    }

    public p() {
        throw null;
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) $VALUES.clone();
    }
}
