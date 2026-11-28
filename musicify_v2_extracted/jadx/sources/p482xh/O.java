package p482xh;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ O[] $VALUES;
    public static final O Body;
    public static final O Sheet;
    public static final O Snackbar;
    public static final O TopBar;

    static {
        O o10 = new O("TopBar", 0);
        TopBar = o10;
        O o11 = new O("Body", 1);
        Body = o11;
        O o12 = new O("Sheet", 2);
        Sheet = o12;
        O o13 = new O("Snackbar", 3);
        Snackbar = o13;
        O[] oArr = {o10, o11, o12, o13};
        $VALUES = oArr;
        $ENTRIES = C4609h0.e(oArr);
    }

    public O() {
        throw null;
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) $VALUES.clone();
    }
}
