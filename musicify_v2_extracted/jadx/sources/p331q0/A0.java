package p331q0;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ A0[] $VALUES;
    public static final A0 BottomBar;
    public static final A0 Fab;
    public static final A0 MainContent;
    public static final A0 Snackbar;
    public static final A0 TopBar;

    static {
        A0 a10 = new A0("TopBar", 0);
        TopBar = a10;
        A0 a11 = new A0("MainContent", 1);
        MainContent = a11;
        A0 a12 = new A0("Snackbar", 2);
        Snackbar = a12;
        A0 a13 = new A0("Fab", 3);
        Fab = a13;
        A0 a14 = new A0("BottomBar", 4);
        BottomBar = a14;
        A0[] a0Arr = {a10, a11, a12, a13, a14};
        $VALUES = a0Arr;
        $ENTRIES = C4609h0.e(a0Arr);
    }

    public A0() {
        throw null;
    }

    public static A0 valueOf(String str) {
        return (A0) Enum.valueOf(A0.class, str);
    }

    public static A0[] values() {
        return (A0[]) $VALUES.clone();
    }
}
