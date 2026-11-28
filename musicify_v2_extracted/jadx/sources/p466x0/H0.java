package p466x0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ H0[] $VALUES;
    public static final H0 Filled;
    public static final H0 Outlined;

    static {
        H0 h3 = new H0("Filled", 0);
        Filled = h3;
        H0 h10 = new H0("Outlined", 1);
        Outlined = h10;
        H0[] h0Arr = {h3, h10};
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
