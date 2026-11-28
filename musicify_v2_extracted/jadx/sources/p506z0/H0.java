package p506z0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ H0[] $VALUES;
    public static final H0 Applied;
    public static final H0 ApplyPending;
    public static final H0 Cancelled;
    public static final H0 InitialPending;
    public static final H0 Invalid;
    public static final H0 RecomposePending;
    public static final H0 Recomposing;

    static {
        H0 h3 = new H0("Invalid", 0);
        Invalid = h3;
        H0 h10 = new H0("Cancelled", 1);
        Cancelled = h10;
        H0 h11 = new H0("InitialPending", 2);
        InitialPending = h11;
        H0 h12 = new H0("RecomposePending", 3);
        RecomposePending = h12;
        H0 h13 = new H0("Recomposing", 4);
        Recomposing = h13;
        H0 h14 = new H0("ApplyPending", 5);
        ApplyPending = h14;
        H0 h15 = new H0("Applied", 6);
        Applied = h15;
        H0[] h0Arr = {h3, h10, h11, h12, h13, h14, h15};
        $VALUES = h0Arr;
        $ENTRIES = C4609h0.e(h0Arr);
    }

    public H0() {
        throw null;
    }

    public static H0 valueOf(String str) {
        return (H0) Enum.valueOf(H0.class, str);
    }

    public static H0[] values() {
        return (H0[]) $VALUES.clone();
    }
}
