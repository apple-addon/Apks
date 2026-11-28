package Sb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class O1 {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ O1[] $VALUES;
    public static final O1 ExternalSurface;
    public static final O1 PlainTexture;

    static {
        O1 o10 = new O1("ExternalSurface", 0);
        ExternalSurface = o10;
        O1 o11 = new O1("PlainTexture", 1);
        PlainTexture = o11;
        O1[] o1Arr = {o10, o11};
        $VALUES = o1Arr;
        $ENTRIES = C4609h0.e(o1Arr);
    }

    public O1() {
        throw null;
    }

    public static O1 valueOf(String str) {
        return (O1) Enum.valueOf(O1.class, str);
    }

    public static O1[] values() {
        return (O1[]) $VALUES.clone();
    }
}
