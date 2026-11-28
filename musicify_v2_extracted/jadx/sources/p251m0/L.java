package p251m0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ L[] $VALUES;
    public static final L Cursor;
    public static final L None;
    public static final L Selection;

    static {
        L l = new L("None", 0);
        None = l;
        L l10 = new L("Cursor", 1);
        Cursor = l10;
        L l11 = new L("Selection", 2);
        Selection = l11;
        L[] lArr = {l, l10, l11};
        $VALUES = lArr;
        $ENTRIES = C4609h0.e(lArr);
    }

    public L() {
        throw null;
    }

    public static L valueOf(String str) {
        return (L) Enum.valueOf(L.class, str);
    }

    public static L[] values() {
        return (L[]) $VALUES.clone();
    }
}
