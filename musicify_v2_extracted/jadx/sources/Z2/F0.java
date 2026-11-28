package Z2;

import K2.C1578f;
import K2.C1585m;
import Uj.C2505d;
import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F0 implements p216k3.g<p049c3.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F0 f27644a = new F0();

    @Override // p216k3.g
    public final File a(Context context, String str) {
        return J2.a.d(context, str);
    }

    @Override // p216k3.g
    public final Object b(Context context, String str) {
        p049c3.l lVar = p049c3.l.f36559a;
        Gj.m mVar = new Gj.m(context, 2, str);
        p042bi.x xVar = p042bi.x.f36258a;
        Xj.c cVar = Nj.Y.f13596a;
        C2505d c2505dA = Nj.H.a(Xj.b.f26480b.plus(Gj.p.c()));
        return new C1585m(new K2.P(lVar, mVar), Bd.c.l(new C1578f(xVar, null)), new L2.a(), c2505dA);
    }
}
