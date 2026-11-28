package p024b0;

import D1.f;
import D1.o;
import D1.p;
import O0.i;
import O1.a;
import O1.c;
import O1.n;
import U5.H;
import kotlin.jvm.internal.l;
import p042bi.y;
import p252m1.InterfaceC5440d0;
import p252m1.O;
import p252m1.Z;
import p252m1.y0;
import p308oi.q;
import p312p1.C5675o0;
import p425ui.j;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p507z1.L;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L1 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f34306a;

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
        ((Integer) obj3).getClass();
        interfaceC6988n.P(1582736677);
        c cVar = (c) interfaceC6988n.y(C5675o0.f67966h);
        f.a aVar = (f.a) interfaceC6988n.y(C5675o0.f67969k);
        n nVar = (n) interfaceC6988n.y(C5675o0.f67971n);
        X x10 = this.f34306a;
        boolean zO = interfaceC6988n.O(x10) | interfaceC6988n.e(nVar.ordinal());
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zO || objA == c0912a) {
            objA = Y.a(x10, nVar);
            interfaceC6988n.t(objA);
        }
        X x11 = (X) objA;
        boolean zO2 = interfaceC6988n.O(aVar) | interfaceC6988n.O(x11);
        Object objA2 = interfaceC6988n.A();
        if (zO2 || objA2 == c0912a) {
            L l = x11.f86331a;
            f fVar = l.f86286f;
            p pVar = l.f86283c;
            if (pVar == null) {
                pVar = p.f2517d;
            }
            D1.n nVar2 = l.f86284d;
            int i10 = nVar2 != null ? nVar2.f2513a : 0;
            o oVar = l.f86285e;
            objA2 = aVar.a(fVar, pVar, i10, oVar != null ? oVar.f2514a : 65535);
            interfaceC6988n.t(objA2);
        }
        D1 d10 = (D1) objA2;
        Object objA3 = interfaceC6988n.A();
        Object obj4 = objA3;
        if (objA3 == c0912a) {
            Object value = d10.getValue();
            K1 k10 = new K1();
            k10.f34284a = nVar;
            k10.f34285b = cVar;
            k10.f34286c = aVar;
            k10.f34287d = x10;
            k10.f34288e = value;
            k10.f34289f = C3047u1.a(x10, cVar, aVar, C3047u1.f34695a, 1);
            interfaceC6988n.t(k10);
            obj4 = k10;
        }
        final K1 k11 = (K1) obj4;
        Object value2 = d10.getValue();
        if (nVar != k11.f34284a || !l.c(cVar, k11.f34285b) || !l.c(aVar, k11.f34286c) || !l.c(x11, k11.f34287d) || !l.c(value2, k11.f34288e)) {
            k11.f34284a = nVar;
            k11.f34285b = cVar;
            k11.f34286c = aVar;
            k11.f34287d = x11;
            k11.f34288e = value2;
            k11.f34289f = C3047u1.a(x11, cVar, aVar, C3047u1.f34695a, 1);
        }
        i.a aVar2 = i.a.f14365a;
        boolean zC = interfaceC6988n.C(k11);
        Object objA4 = interfaceC6988n.A();
        if (zC || objA4 == c0912a) {
            objA4 = new q() { // from class: b0.M1
                @Override // p308oi.q
                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                    a aVar3 = (a) obj7;
                    long j10 = k11.f34289f;
                    long j11 = aVar3.f14391a;
                    int iJ = a.j(j11);
                    long j12 = aVar3.f14391a;
                    y0 y0VarZ = ((Z) obj6).z(a.a(j11, j.h((int) (j10 >> 32), iJ, a.h(j12)), 0, j.h((int) (j10 & 4294967295L), a.i(j12), a.g(j12)), 0, 10));
                    return ((InterfaceC5440d0) obj5).G0(y0VarZ.f65019a, y0VarZ.f65020b, y.f36259a, new H(y0VarZ, 2));
                }
            };
            interfaceC6988n.t(objA4);
        }
        i iVarA = O.a(aVar2, (q) objA4);
        interfaceC6988n.J();
        return iVarA;
    }
}
