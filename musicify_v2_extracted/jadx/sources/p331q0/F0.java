package p331q0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ F0[] $VALUES;
    public static final F0 Indefinite;
    public static final F0 Long;
    public static final F0 Short;

    static {
        F0 f10 = new F0("Short", 0);
        Short = f10;
        F0 f11 = new F0("Long", 1);
        Long = f11;
        F0 f12 = new F0("Indefinite", 2);
        Indefinite = f12;
        F0[] f0Arr = {f10, f11, f12};
        $VALUES = f0Arr;
        $ENTRIES = C4609h0.e(f0Arr);
    }

    public F0() {
        throw null;
    }

    public static F0 valueOf(String str) {
        return (F0) Enum.valueOf(F0.class, str);
    }

    public static F0[] values() {
        return (F0[]) $VALUES.clone();
    }
}
