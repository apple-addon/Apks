package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ C4[] $VALUES;
    public static final C4 End;
    public static final C4 Neutral;
    public static final C4 Start;

    static {
        C4 c10 = new C4("Start", 0);
        Start = c10;
        C4 c11 = new C4("Neutral", 1);
        Neutral = c11;
        C4 c12 = new C4("End", 2);
        End = c12;
        C4[] c4Arr = {c10, c11, c12};
        $VALUES = c4Arr;
        $ENTRIES = C4609h0.e(c4Arr);
    }

    public C4() {
        throw null;
    }

    public static C4 valueOf(String str) {
        return (C4) Enum.valueOf(C4.class, str);
    }

    public static C4[] values() {
        return (C4[]) $VALUES.clone();
    }
}
