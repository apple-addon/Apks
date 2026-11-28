package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class A3 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ A3[] $VALUES;
    public static final A3 FavoriteIcon;
    public static final A3 None;
    public static final A3 PopularityIcon;

    static {
        A3 a10 = new A3("None", 0);
        None = a10;
        A3 a11 = new A3("PopularityIcon", 1);
        PopularityIcon = a11;
        A3 a12 = new A3("FavoriteIcon", 2);
        FavoriteIcon = a12;
        A3[] a3Arr = {a10, a11, a12};
        $VALUES = a3Arr;
        $ENTRIES = C4609h0.e(a3Arr);
    }

    public A3() {
        throw null;
    }

    public static A3 valueOf(String str) {
        return (A3) Enum.valueOf(A3.class, str);
    }

    public static A3[] values() {
        return (A3[]) $VALUES.clone();
    }
}
