package p291o1;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ K0[] $VALUES;
    public static final K0 CancelTraversal;
    public static final K0 ContinueTraversal;
    public static final K0 SkipSubtreeAndContinueTraversal;

    static {
        K0 k10 = new K0("ContinueTraversal", 0);
        ContinueTraversal = k10;
        K0 k11 = new K0("SkipSubtreeAndContinueTraversal", 1);
        SkipSubtreeAndContinueTraversal = k11;
        K0 k12 = new K0("CancelTraversal", 2);
        CancelTraversal = k12;
        K0[] k0Arr = {k10, k11, k12};
        $VALUES = k0Arr;
        $ENTRIES = C4609h0.e(k0Arr);
    }

    public K0() {
        throw null;
    }

    public static K0 valueOf(String str) {
        return (K0) Enum.valueOf(K0.class, str);
    }

    public static K0[] values() {
        return (K0[]) $VALUES.clone();
    }
}
