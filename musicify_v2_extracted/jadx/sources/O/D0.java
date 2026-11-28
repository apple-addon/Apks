package O;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D0 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ D0[] $VALUES;
    public static final D0 Horizontal;
    public static final D0 Vertical;

    static {
        D0 d10 = new D0("Vertical", 0);
        Vertical = d10;
        D0 d11 = new D0("Horizontal", 1);
        Horizontal = d11;
        D0[] d0Arr = {d10, d11};
        $VALUES = d0Arr;
        $ENTRIES = C4609h0.e(d0Arr);
    }

    public D0() {
        throw null;
    }

    public static D0 valueOf(String str) {
        return (D0) Enum.valueOf(D0.class, str);
    }

    public static D0[] values() {
        return (D0[]) $VALUES.clone();
    }
}
