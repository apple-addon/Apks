package p270n0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c ClearHistory;
    public static final c MergeIfPossible;
    public static final c NeverMerge;

    static {
        c cVar = new c("MergeIfPossible", 0);
        MergeIfPossible = cVar;
        c cVar2 = new c("ClearHistory", 1);
        ClearHistory = cVar2;
        c cVar3 = new c("NeverMerge", 2);
        NeverMerge = cVar3;
        c[] cVarArr = {cVar, cVar2, cVar3};
        $VALUES = cVarArr;
        $ENTRIES = C4609h0.e(cVarArr);
    }

    public c() {
        throw null;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
