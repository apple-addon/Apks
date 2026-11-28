package W0;

import F.B;
import F.C1104l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B<g> f24692a;

    static {
        o oVar = e.f24666e;
        int i10 = oVar.f24661c;
        f fVar = new f(oVar, oVar, 1);
        l lVar = e.f24683x;
        int i11 = lVar.f24661c << 6;
        int i12 = oVar.f24661c;
        int i13 = i11 | i12;
        g gVar = new g(oVar, lVar, 0);
        int i14 = (i12 << 6) | lVar.f24661c;
        g gVar2 = new g(lVar, oVar, 0);
        B b10 = C1104l.f3644a;
        B<g> b11 = new B<>();
        b11.i(i10 | (i10 << 6), fVar);
        b11.i(i13, gVar);
        b11.i(i14, gVar2);
        f24692a = b11;
    }
}
