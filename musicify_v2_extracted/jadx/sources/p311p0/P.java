package p311p0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ P[] $VALUES;
    public static final P Left;
    public static final P Middle;
    public static final P Right;

    static {
        P p8 = new P("Left", 0);
        Left = p8;
        P p10 = new P("Middle", 1);
        Middle = p10;
        P p11 = new P("Right", 2);
        Right = p11;
        P[] pArr = {p8, p10, p11};
        $VALUES = pArr;
        $ENTRIES = C4609h0.e(pArr);
    }

    public P() {
        throw null;
    }

    public static P valueOf(String str) {
        return (P) Enum.valueOf(P.class, str);
    }

    public static P[] values() {
        return (P[]) $VALUES.clone();
    }
}
