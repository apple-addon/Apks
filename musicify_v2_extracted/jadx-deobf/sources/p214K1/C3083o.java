package p214K1;

import ni.InterfaceC20884b;

/* JADX INFO: renamed from: K1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C3083o {
    /* JADX INFO: renamed from: a */
    public static String m4899a(int i10) {
        if (i10 == 1) {
            return "Clip";
        }
        if (i10 == 2) {
            return "Ellipsis";
        }
        if (i10 == 5) {
            return "MiddleEllipsis";
        }
        if (i10 == 3) {
            return "Visible";
        }
        return i10 == 4 ? "StartEllipsis" : "Invalid";
    }
}
