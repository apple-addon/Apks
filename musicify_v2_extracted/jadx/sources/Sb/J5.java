package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J5 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ J5[] $VALUES;
    public static final J5 Highlighted;
    public static final J5 Regular;
    public static final J5 Selected;

    static {
        J5 j10 = new J5("Regular", 0);
        Regular = j10;
        J5 j11 = new J5("Highlighted", 1);
        Highlighted = j11;
        J5 j12 = new J5("Selected", 2);
        Selected = j12;
        J5[] j5Arr = {j10, j11, j12};
        $VALUES = j5Arr;
        $ENTRIES = C4609h0.e(j5Arr);
    }

    public J5() {
        throw null;
    }

    public static J5 valueOf(String str) {
        return (J5) Enum.valueOf(J5.class, str);
    }

    public static J5[] values() {
        return (J5[]) $VALUES.clone();
    }
}
