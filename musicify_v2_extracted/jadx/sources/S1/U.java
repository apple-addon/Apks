package S1;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ U[] $VALUES;
    public static final U Inherit;
    public static final U SecureOff;
    public static final U SecureOn;

    static {
        U u9 = new U("Inherit", 0);
        Inherit = u9;
        U u10 = new U("SecureOn", 1);
        SecureOn = u10;
        U u11 = new U("SecureOff", 2);
        SecureOff = u11;
        U[] uArr = {u9, u10, u11};
        $VALUES = uArr;
        $ENTRIES = C4609h0.e(uArr);
    }

    public U() {
        throw null;
    }

    public static U valueOf(String str) {
        return (U) Enum.valueOf(U.class, str);
    }

    public static U[] values() {
        return (U[]) $VALUES.clone();
    }
}
