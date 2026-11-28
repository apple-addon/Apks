package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class L5 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ L5[] $VALUES;
    public static final L5 Divider;
    public static final L5 Leading;
    public static final L5 Main;
    public static final L5 Trailing;

    static {
        L5 l10 = new L5("Leading", 0);
        Leading = l10;
        L5 l11 = new L5("Main", 1);
        Main = l11;
        L5 l12 = new L5("Trailing", 2);
        Trailing = l12;
        L5 l13 = new L5("Divider", 3);
        Divider = l13;
        L5[] l5Arr = {l10, l11, l12, l13};
        $VALUES = l5Arr;
        $ENTRIES = C4609h0.e(l5Arr);
    }

    public L5() {
        throw null;
    }

    public static L5 valueOf(String str) {
        return (L5) Enum.valueOf(L5.class, str);
    }

    public static L5[] values() {
        return (L5[]) $VALUES.clone();
    }
}
