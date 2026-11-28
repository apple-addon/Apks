package p388sj;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ n[] $VALUES;
    public static final n STABLE;
    public static final n UNSTABLE;

    static {
        n nVar = new n("STABLE", 0);
        STABLE = nVar;
        n nVar2 = new n("UNSTABLE", 1);
        UNSTABLE = nVar2;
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
