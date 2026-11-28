package J4;

import M5.EnumC1648h;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N2 implements C1373a3.g, T1.c.InterfaceC0208c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8202c;

    public /* synthetic */ N2(C1373a3 c1373a3, r4 r4Var, Bundle bundle) {
        this.f8200a = c1373a3;
        this.f8201b = r4Var;
        this.f8202c = bundle;
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f8200a).f8389f.t(eVar, (r4) this.f8201b, (Bundle) this.f8202c);
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [gi.i, oi.p] */
    @Override // T1.c.InterfaceC0208c
    public Object g(T1.c.a aVar) {
        InterfaceC1721r0.a aVar2 = InterfaceC1721r0.a.f13653a;
        p108ei.e eVar = (p108ei.e) this.f8200a;
        M5.n nVar = new M5.n((InterfaceC1721r0) eVar.get(aVar2), 0);
        EnumC1648h enumC1648h = EnumC1648h.INSTANCE;
        T1.f<Void> fVar = aVar.f20783c;
        if (fVar != null) {
            fVar.o(nVar, enumC1648h);
        }
        return C1699g.c(Nj.H.a(eVar), null, (Nj.I) this.f8201b, new M5.p((p150gi.i) this.f8202c, aVar, null), 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ N2(p108ei.e eVar, Nj.I i10, p308oi.p pVar) {
        this.f8200a = eVar;
        this.f8201b = i10;
        this.f8202c = (p150gi.i) pVar;
    }
}
