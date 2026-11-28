package p446w0;

import Ba.J;
import F9.f;
import I.C1231c;
import I.C1235e;
import I.C1253n;
import I.E;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2076l;
import V0.L;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p055c9.b;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p447w1.C6546a;
import p447w1.C6561p;
import p447w1.H;
import p447w1.v;
import p486y0.A;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R4 implements q<p<? super InterfaceC6988n, ? super Integer, ? extends Unit>, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N4 f78556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N4 f78557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F1<N4> f78558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f78559d;

    public R4(N4 n10, N4 n11, F1<N4> f10, String str) {
        this.f78556a = n10;
        this.f78557b = n11;
        this.f78558c = f10;
        this.f78559d = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar, InterfaceC6988n interfaceC6988n, Integer num) {
        p<? super InterfaceC6988n, ? super Integer, ? extends Unit> pVar2 = pVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.C(pVar2) ? 4 : 2;
        }
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 19) != 18)) {
            N4 n10 = this.f78557b;
            final N4 n11 = this.f78556a;
            final boolean zC = l.c(n11, n10);
            E eB = U2.b(A.FastEffects, interfaceC6988n2);
            boolean zO = interfaceC6988n2.O(n11);
            F1<N4> f10 = this.f78558c;
            boolean zC2 = zO | interfaceC6988n2.C(f10);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC2 || objA == c0912a) {
                objA = new b(n11, 4, f10);
                interfaceC6988n2.t(objA);
            }
            a aVar = (a) objA;
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = C1235e.a(!zC ? 1.0f : 0.0f);
                interfaceC6988n2.t(objA2);
            }
            C1231c c1231c = (C1231c) objA2;
            Boolean boolValueOf = Boolean.valueOf(zC);
            boolean zC3 = interfaceC6988n2.C(c1231c) | interfaceC6988n2.c(zC) | interfaceC6988n2.C(eB) | interfaceC6988n2.O(aVar);
            Object objA3 = interfaceC6988n2.A();
            if (zC3 || objA3 == c0912a) {
                U4 u9 = new U4(c1231c, zC, eB, aVar, null);
                interfaceC6988n2.t(u9);
                objA3 = u9;
            }
            V.g(boolValueOf, (p) objA3, interfaceC6988n2);
            C1253n<T, V> c1253n = c1231c.f6717c;
            E eB2 = U2.b(A.FastSpatial, interfaceC6988n2);
            Object objA4 = interfaceC6988n2.A();
            if (objA4 == c0912a) {
                objA4 = C1235e.a(zC ? 0.8f : 1.0f);
                interfaceC6988n2.t(objA4);
            }
            C1231c c1231c2 = (C1231c) objA4;
            Boolean boolValueOf2 = Boolean.valueOf(zC);
            boolean zC4 = interfaceC6988n2.C(c1231c2) | interfaceC6988n2.c(zC) | interfaceC6988n2.C(eB2);
            Object objA5 = interfaceC6988n2.A();
            if (zC4 || objA5 == c0912a) {
                objA5 = new V4(c1231c2, zC, eB2, null);
                interfaceC6988n2.t(objA5);
            }
            V.g(boolValueOf2, (p) objA5, interfaceC6988n2);
            C1253n<T, V> c1253n2 = c1231c2.f6717c;
            i iVarB = L.b(i.a.f14365a, ((Number) c1253n2.f6803b.getValue()).floatValue(), ((Number) c1253n2.f6803b.getValue()).floatValue(), ((Number) c1253n.f6803b.getValue()).floatValue(), 0.0f, null, 131064);
            boolean zC5 = interfaceC6988n2.c(zC) | interfaceC6988n2.O(n11);
            final String str = this.f78559d;
            boolean zO2 = zC5 | interfaceC6988n2.O(str);
            Object objA6 = interfaceC6988n2.A();
            if (zO2 || objA6 == c0912a) {
                objA6 = new p308oi.l() { // from class: w0.Q4
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p447w1.L l = (p447w1.L) obj;
                        if (zC) {
                            H.k(l, 0);
                        }
                        J j10 = new J(n11, 12);
                        p445vi.l<Object>[] lVarArr = H.f80111a;
                        l.d(C6561p.f80173v, new C6546a(null, j10));
                        H.l(str, l);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA6);
            }
            i iVarB2 = v.b(iVarB, false, (p308oi.l) objA6);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarB2, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            pVar2.invoke(interfaceC6988n2, Integer.valueOf(iIntValue & 14));
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
