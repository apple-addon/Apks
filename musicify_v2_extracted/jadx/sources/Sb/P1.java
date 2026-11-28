package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P1 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ P1[] $VALUES;
    public static final P1 Pause;
    public static final P1 Start;

    static {
        P1 p8 = new P1("Start", 0);
        Start = p8;
        P1 p10 = new P1("Pause", 1);
        Pause = p10;
        P1[] p1Arr = {p8, p10};
        $VALUES = p1Arr;
        $ENTRIES = C4609h0.e(p1Arr);
    }

    public P1() {
        throw null;
    }

    public static P1 valueOf(String str) {
        return (P1) Enum.valueOf(P1.class, str);
    }

    public static P1[] values() {
        return (P1[]) $VALUES.clone();
    }
}
