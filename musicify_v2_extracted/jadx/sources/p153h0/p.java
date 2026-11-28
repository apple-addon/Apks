package p153h0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ p[] $VALUES;
    public static final p Attached;
    public static final p Detached;
    public static final p Uninitialized;

    static {
        p pVar = new p("Uninitialized", 0);
        Uninitialized = pVar;
        p pVar2 = new p("Detached", 1);
        Detached = pVar2;
        p pVar3 = new p("Attached", 2);
        Attached = pVar3;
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
