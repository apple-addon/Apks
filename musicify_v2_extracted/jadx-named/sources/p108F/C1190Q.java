package p108F;

import java.util.List;
import p087E.C0911a;

/* JADX INFO: renamed from: F.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1190Q {

    /* JADX INFO: renamed from: a */
    public static final Object[] f3539a = new Object[0];

    /* JADX INFO: renamed from: b */
    public static final C1181H f3540b = new C1181H(0);

    /* JADX INFO: renamed from: a */
    public static final void m2066a(int i10, List list) {
        int size = list.size();
        if (i10 < 0 || i10 >= size) {
            C0911a.m1580m("Index " + i10 + " is out of bounds. The list has " + size + " elements.");
            throw null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m2067b(int i10, int i11, List list) {
        int size = list.size();
        if (i10 > i11) {
            C0911a.m1579l("Indices are out of order. fromIndex (" + i10 + ") is greater than toIndex (" + i11 + ").");
            throw null;
        }
        if (i10 < 0) {
            C0911a.m1580m("fromIndex (" + i10 + ") is less than 0.");
            throw null;
        }
        if (i11 <= size) {
            return;
        }
        C0911a.m1580m("toIndex (" + i11 + ") is more than than the list size (" + size + ')');
        throw null;
    }
}
