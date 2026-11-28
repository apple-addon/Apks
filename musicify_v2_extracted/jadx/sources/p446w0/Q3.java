package p446w0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q3 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ Q3[] $VALUES;
    public static final Q3 BottomBar;
    public static final Q3 Fab;
    public static final Q3 MainContent;
    public static final Q3 Snackbar;
    public static final Q3 TopBar;

    static {
        Q3 q10 = new Q3("TopBar", 0);
        TopBar = q10;
        Q3 q11 = new Q3("MainContent", 1);
        MainContent = q11;
        Q3 q12 = new Q3("Snackbar", 2);
        Snackbar = q12;
        Q3 q13 = new Q3("Fab", 3);
        Fab = q13;
        Q3 q14 = new Q3("BottomBar", 4);
        BottomBar = q14;
        Q3[] q3Arr = {q10, q11, q12, q13, q14};
        $VALUES = q3Arr;
        $ENTRIES = C4609h0.e(q3Arr);
    }

    public Q3() {
        throw null;
    }

    public static Q3 valueOf(String str) {
        return (Q3) Enum.valueOf(Q3.class, str);
    }

    public static Q3[] values() {
        return (Q3[]) $VALUES.clone();
    }
}
