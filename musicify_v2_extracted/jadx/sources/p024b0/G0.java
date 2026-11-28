package p024b0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ G0[] $VALUES;
    public static final G0 Cursor;
    public static final G0 None;
    public static final G0 Selection;

    static {
        G0 g10 = new G0("None", 0);
        None = g10;
        G0 g11 = new G0("Selection", 1);
        Selection = g11;
        G0 g12 = new G0("Cursor", 2);
        Cursor = g12;
        G0[] g0Arr = {g10, g11, g12};
        $VALUES = g0Arr;
        $ENTRIES = C4609h0.e(g0Arr);
    }

    public G0() {
        throw null;
    }

    public static G0 valueOf(String str) {
        return (G0) Enum.valueOf(G0.class, str);
    }

    public static G0[] values() {
        return (G0[]) $VALUES.clone();
    }
}
