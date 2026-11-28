package Ri;

import Ei.InterfaceC1072e;
import Hi.C1203b;
import Hi.C1226z;

/* JADX INFO: renamed from: Ri.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2037p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2042v f18425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.i f18426b;

    public C2037p(Qi.i iVar, C2042v c2042v) {
        this.f18425a = c2042v;
        this.f18426b = iVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p087dj.f name = (p087dj.f) obj;
        kotlin.jvm.internal.l.g(name, "name");
        C2042v c2042v = this.f18425a;
        boolean zContains = c2042v.f18437r.invoke().contains(name);
        InterfaceC1072e interfaceC1072e = c2042v.f18433n;
        Qi.i iVar = this.f18426b;
        if (zContains) {
            Qi.c cVar = iVar.f15907a;
            p087dj.b bVarF = p232kj.d.f(interfaceC1072e);
            kotlin.jvm.internal.l.d(bVarF);
            p087dj.b bVarD = bVarF.d(name);
            Ji.d dVar = cVar.f15875b;
            dVar.getClass();
            String strC = Gj.w.C(bVarD.f56894b.f56897a.f56900a, '.', '$');
            p087dj.c cVar2 = bVarD.f56893a;
            if (!cVar2.f56897a.c()) {
                strC = cVar2.f56897a.f56900a + '.' + strC;
            }
            Class clsI = Ji.e.i((ClassLoader) dVar.f9410a, strC);
            Ki.t tVar = clsI != null ? new Ki.t(clsI) : null;
            if (tVar != null) {
                C2035n c2035n = new C2035n(iVar, interfaceC1072e, tVar, null);
                iVar.f15907a.f15891s.getClass();
                return c2035n;
            }
        } else if (c2042v.f18438s.invoke().contains(name)) {
            p064ci.b bVarI = Bd.c.i();
            iVar.f15907a.f15895x.d(interfaceC1072e, name, bVarI, iVar);
            p064ci.b bVarD2 = Bd.c.d(bVarI);
            int iD = bVarD2.d();
            if (iD != 0) {
                if (iD == 1) {
                    return (InterfaceC1072e) p042bi.v.z0(bVarD2);
                }
                throw new IllegalStateException(("Multiple classes with same name are generated: " + bVarD2).toString());
            }
        } else {
            Ui.n nVar = c2042v.f18439t.invoke().get(name);
            if (nVar != null) {
                p408tj.c cVar3 = iVar.f15907a.f15874a;
                C1203b c1203b = new C1203b(c2042v, 1);
                cVar3.getClass();
                tj.c.h hVar = new tj.c.h(cVar3, c1203b);
                Qi.c cVar4 = iVar.f15907a;
                return C1226z.U(cVar4.f15874a, c2042v.f18433n, name, hVar, D1.v.i(iVar, nVar), cVar4.f15883j.a(nVar));
            }
        }
        return null;
    }
}
