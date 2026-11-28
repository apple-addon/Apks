package p331q0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ N[] $VALUES;
    public static final N Closed;
    public static final N Open;

    static {
        N n10 = new N("Closed", 0);
        Closed = n10;
        N n11 = new N("Open", 1);
        Open = n11;
        N[] nArr = {n10, n11};
        $VALUES = nArr;
        $ENTRIES = C4609h0.e(nArr);
    }

    public N() {
        throw null;
    }

    public static N valueOf(String str) {
        return (N) Enum.valueOf(N.class, str);
    }

    public static N[] values() {
        return (N[]) $VALUES.clone();
    }
}
