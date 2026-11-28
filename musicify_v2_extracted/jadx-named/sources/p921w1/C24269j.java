package p921w1;

import java.util.Comparator;
import p419U0.C6544d;

/* JADX INFO: renamed from: w1.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24269j implements Comparator<C24284y> {

    /* JADX INFO: renamed from: a */
    public static final C24269j f81965a = new C24269j();

    @Override // java.util.Comparator
    public final int compare(C24284y c24284y, C24284y c24284y2) {
        C6544d c6544dM30502h = c24284y.m30502h();
        C6544d c6544dM30502h2 = c24284y2.m30502h();
        int iCompare = Float.compare(c6544dM30502h.f22021a, c6544dM30502h2.f22021a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Float.compare(c6544dM30502h.f22022b, c6544dM30502h2.f22022b);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Float.compare(c6544dM30502h.f22024d, c6544dM30502h2.f22024d);
        return iCompare3 != 0 ? iCompare3 : Float.compare(c6544dM30502h.f22023c, c6544dM30502h2.f22023c);
    }
}
