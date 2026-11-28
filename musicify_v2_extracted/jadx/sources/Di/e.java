package Di;

import Ei.B;
import Ei.D;
import Ei.EnumC1073f;
import Ei.InterfaceC1078k;
import Hi.C1218q;
import Hi.N;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f2917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.c f2918b;

    public e(g gVar, p408tj.c cVar) {
        this.f2917a = gVar;
        this.f2918b = cVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        g gVar = this.f2917a;
        p308oi.l<D, InterfaceC1078k> lVar = gVar.f2926b;
        N n10 = gVar.f2925a;
        InterfaceC1078k interfaceC1078kInvoke = lVar.invoke(n10);
        B b10 = B.ABSTRACT;
        EnumC1073f enumC1073f = EnumC1073f.INTERFACE;
        List listL = Bd.c.l(n10.f6405d.e());
        p087dj.f fVar = g.f2923g;
        p408tj.c cVar = this.f2918b;
        C1218q c1218q = new C1218q(interfaceC1078kInvoke, fVar, b10, enumC1073f, listL, cVar);
        c1218q.U(new a(cVar, c1218q), p042bi.z.f36260a, null);
        return c1218q;
    }
}
