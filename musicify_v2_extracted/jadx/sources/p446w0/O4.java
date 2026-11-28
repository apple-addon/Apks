package p446w0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O4 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ O4[] $VALUES;
    public static final O4 Indefinite;
    public static final O4 Long;
    public static final O4 Short;

    static {
        O4 o10 = new O4("Short", 0);
        Short = o10;
        O4 o11 = new O4("Long", 1);
        Long = o11;
        O4 o12 = new O4("Indefinite", 2);
        Indefinite = o12;
        O4[] o4Arr = {o10, o11, o12};
        $VALUES = o4Arr;
        $ENTRIES = C4609h0.e(o4Arr);
    }

    public O4() {
        throw null;
    }

    public static O4 valueOf(String str) {
        return (O4) Enum.valueOf(O4.class, str);
    }

    public static O4[] values() {
        return (O4[]) $VALUES.clone();
    }
}
