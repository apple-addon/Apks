package p024b0;

import D1.f;
import D1.o;
import D1.p;
import O0.i;
import O1.c;
import O1.n;
import S.C2062f1;
import p308oi.q;
import p312p1.C5675o0;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p507z1.L;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ X f34251c;

    public /* synthetic */ H0(int i10, int i11, X x10) {
        this.f34249a = i10;
        this.f34250b = i11;
        this.f34251c = x10;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
        ((Integer) obj3).getClass();
        interfaceC6988n.P(408240218);
        int i10 = this.f34249a;
        int i11 = this.f34250b;
        I0.a(i10, i11);
        i.a aVar = i.a.f14365a;
        if (i10 == 1 && i11 == Integer.MAX_VALUE) {
            interfaceC6988n.J();
            return aVar;
        }
        c cVar = (c) interfaceC6988n.y(C5675o0.f67966h);
        f.a aVar2 = (f.a) interfaceC6988n.y(C5675o0.f67969k);
        n nVar = (n) interfaceC6988n.y(C5675o0.f67971n);
        X x10 = this.f34251c;
        boolean zO = interfaceC6988n.O(x10) | interfaceC6988n.e(nVar.ordinal());
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zO || objA == c0912a) {
            objA = Y.a(x10, nVar);
            interfaceC6988n.t(objA);
        }
        X x11 = (X) objA;
        boolean zO2 = interfaceC6988n.O(aVar2) | interfaceC6988n.O(x11);
        Object objA2 = interfaceC6988n.A();
        if (zO2 || objA2 == c0912a) {
            L l = x11.f86331a;
            f fVar = l.f86286f;
            p pVar = l.f86283c;
            if (pVar == null) {
                pVar = p.f2517d;
            }
            D1.n nVar2 = l.f86284d;
            int i12 = nVar2 != null ? nVar2.f2513a : 0;
            o oVar = l.f86285e;
            objA2 = aVar2.a(fVar, pVar, i12, oVar != null ? oVar.f2514a : 65535);
            interfaceC6988n.t(objA2);
        }
        D1 d10 = (D1) objA2;
        boolean zO3 = interfaceC6988n.O(d10.getValue()) | interfaceC6988n.O(cVar) | interfaceC6988n.O(aVar2) | interfaceC6988n.O(x10) | interfaceC6988n.e(nVar.ordinal());
        Object objA3 = interfaceC6988n.A();
        if (zO3 || objA3 == c0912a) {
            objA3 = Integer.valueOf((int) (C3047u1.a(x11, cVar, aVar2, C3047u1.f34695a, 1) & 4294967295L));
            interfaceC6988n.t(objA3);
        }
        int iIntValue = ((Number) objA3).intValue();
        boolean zO4 = interfaceC6988n.O(x10) | interfaceC6988n.O(cVar) | interfaceC6988n.O(aVar2) | interfaceC6988n.e(nVar.ordinal()) | interfaceC6988n.O(d10.getValue());
        Object objA4 = interfaceC6988n.A();
        if (zO4 || objA4 == c0912a) {
            StringBuilder sb2 = new StringBuilder();
            String str = C3047u1.f34695a;
            sb2.append(str);
            sb2.append('\n');
            sb2.append(str);
            objA4 = Integer.valueOf((int) (C3047u1.a(x11, cVar, aVar2, sb2.toString(), 2) & 4294967295L));
            interfaceC6988n.t(objA4);
        }
        int iIntValue2 = ((Number) objA4).intValue() - iIntValue;
        Integer numValueOf = i10 == 1 ? null : Integer.valueOf(((i10 - 1) * iIntValue2) + iIntValue);
        Integer numValueOf2 = i11 != Integer.MAX_VALUE ? Integer.valueOf(((i11 - 1) * iIntValue2) + iIntValue) : null;
        i iVarG = C2062f1.g(aVar, numValueOf != null ? cVar.q1(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? cVar.q1(numValueOf2.intValue()) : Float.NaN);
        interfaceC6988n.J();
        return iVarG;
    }
}
