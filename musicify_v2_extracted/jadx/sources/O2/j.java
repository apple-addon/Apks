package O2;

import Bi.m;
import Ei.InterfaceC1076i;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.g0;
import I.C1250l0;
import I.InterfaceC1249l;
import J3.C1330c;
import K2.InterfaceC1581i;
import L0.u;
import O1.n;
import Re.Q;
import S.O0;
import S.R0;
import S.T0;
import com.apple.android.music.ui.modal.EnumC4126u0;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.measurement.C4565a5;
import com.google.android.gms.internal.measurement.InterfaceC4586d5;
import com.google.android.gms.internal.play_billing.m3;
import gk.k;
import gk.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.v;
import p311p0.Y;
import p312p1.C5675o0;
import p426uj.AbstractC6333z;
import p426uj.P;
import p426uj.k0;
import p426uj.p0;
import p446w0.A;
import p482xh.C6858c;
import p482xh.C6864i;
import p482xh.C6865j;
import p482xh.C6870o;
import p482xh.C6872q;
import p482xh.S;
import p482xh.U;
import p482xh.r;
import p506z0.C6967e1;
import p506z0.C7012z0;
import p506z0.I;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Q {
    public static final k b(ek.c cVar) {
        l.g(cVar, "<this>");
        k kVar = cVar instanceof k ? (k) cVar : null;
        if (kVar != null) {
            return kVar;
        }
        throw new IllegalStateException(C1330c.c(G.f62970a, cVar.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ")));
    }

    public static final p c(ek.d dVar) {
        l.g(dVar, "<this>");
        p pVar = dVar instanceof p ? (p) dVar : null;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException(C1330c.c(G.f62970a, dVar.getClass(), new StringBuilder("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ")));
    }

    public static final AbstractC6333z d(ArrayList arrayList, List list, m mVar) {
        AbstractC6333z abstractC6333zJ = k0.e(new P(arrayList)).j((AbstractC6333z) v.b0(list), p0.OUT_VARIANCE);
        return abstractC6333zJ == null ? mVar.n() : abstractC6333zJ;
    }

    public static final float e(long j10, U0.d dVar) {
        if (Y.a(j10, dVar)) {
            return 0.0f;
        }
        float fD = U0.c.d(U0.c.e(dVar.f(), j10));
        if (fD >= Float.MAX_VALUE) {
            fD = Float.MAX_VALUE;
        }
        float f10 = dVar.f21747c;
        float fD2 = U0.c.d(U0.c.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(dVar.f21746b)) & 4294967295L), j10));
        if (fD2 < fD) {
            fD = fD2;
        }
        long jFloatToRawIntBits = Float.floatToRawIntBits(dVar.f21745a);
        float f11 = dVar.f21748d;
        float fD3 = U0.c.d(U0.c.e((jFloatToRawIntBits << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), j10));
        if (fD3 < fD) {
            fD = fD3;
        }
        float fD4 = U0.c.d(U0.c.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), j10));
        return fD4 < fD ? fD4 : fD;
    }

    public static final Object f(InterfaceC1581i interfaceC1581i, p308oi.p pVar, p150gi.c cVar) {
        return interfaceC1581i.a(new i(pVar, null), cVar);
    }

    public static p227ke.b g(Status status) {
        return status.f52829c != null ? new p227ke.j(status) : new p227ke.b(status);
    }

    public static final int h(p088dk.e eVar, p088dk.e[] typeParams) {
        l.g(eVar, "<this>");
        l.g(typeParams, "typeParams");
        int iHashCode = (eVar.h().hashCode() * 31) + Arrays.hashCode(typeParams);
        int iD = eVar.d();
        int i10 = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iD > 0)) {
                break;
            }
            int i11 = iD - 1;
            int i12 = i10 * 31;
            String strH = eVar.g(eVar.d() - iD).h();
            if (strH != null) {
                iHashCode2 = strH.hashCode();
            }
            i10 = i12 + iHashCode2;
            iD = i11;
        }
        int iD2 = eVar.d();
        int iHashCode3 = 1;
        while (true) {
            if (!(iD2 > 0)) {
                return (((iHashCode * 31) + i10) * 31) + iHashCode3;
            }
            int i13 = iD2 - 1;
            int i14 = iHashCode3 * 31;
            p088dk.i kind = eVar.g(eVar.d() - iD2).getKind();
            iHashCode3 = i14 + (kind != null ? kind.hashCode() : 0);
            iD2 = i13;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0011, code lost:
    
        if ((!(r1.length == 0)) == true) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean i(com.apple.android.music.mediaapi.repository.MediaApiResponse r4) {
        /*
            r0 = 0
            if (r4 == 0) goto L44
            com.apple.android.music.mediaapi.models.Error[] r1 = r4.getErrors()
            r2 = 1
            if (r1 == 0) goto L14
            int r1 = r1.length
            if (r1 != 0) goto Lf
            r1 = r2
            goto L10
        Lf:
            r1 = r0
        L10:
            r1 = r1 ^ r2
            if (r1 != r2) goto L14
            goto L44
        L14:
            java.lang.Integer r1 = r4.getHttpStatusCode()
            if (r1 != 0) goto L1b
            goto L23
        L1b:
            int r1 = r1.intValue()
            r3 = 202(0xca, float:2.83E-43)
            if (r1 == r3) goto L43
        L23:
            java.lang.Integer r1 = r4.getHttpStatusCode()
            if (r1 != 0) goto L2a
            goto L32
        L2a:
            int r1 = r1.intValue()
            r3 = 200(0xc8, float:2.8E-43)
            if (r1 == r3) goto L43
        L32:
            java.lang.Integer r4 = r4.getHttpStatusCode()
            if (r4 != 0) goto L39
            goto L42
        L39:
            int r4 = r4.intValue()
            r1 = 204(0xcc, float:2.86E-43)
            if (r4 != r1) goto L42
            goto L43
        L42:
            return r0
        L43:
            return r2
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: O2.j.i(com.apple.android.music.mediaapi.repository.MediaApiResponse):boolean");
    }

    public static final T0 j(T0 t9, R0 r10, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(230370042);
        n nVar = n.Ltr;
        T0 t10 = new T0(O0.d(r10, nVar) + O0.d(t9, nVar), r10.d() + t9.f18671c, O0.c(r10, nVar) + O0.c(t9, nVar), r10.a() + t9.f18673e);
        interfaceC6988n.J();
        return t10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [T, xh.o] */
    /* JADX WARN: Type inference failed for: r5v6, types: [T, xh.Q] */
    public static final p482xh.Q k(EnumC4126u0 initialValue, p308oi.l defineValues, I.R0 r10, p308oi.p pVar, InterfaceC6988n interfaceC6988n, int i10) {
        l.g(initialValue, "initialValue");
        l.g(defineValues, "defineValues");
        interfaceC6988n.z(322889818);
        A a10 = A.f77935a;
        InterfaceC1249l c1250l0 = (i10 & 16) != 0 ? new C1250l0(null, 7) : r10;
        p308oi.p pVar2 = (i10 & 32) != 0 ? S.f83974a : pVar;
        F f10 = new F();
        F f11 = new F();
        interfaceC6988n.z(773894976);
        interfaceC6988n.z(-492369756);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            p506z0.S s10 = V.f85954a;
            objA = new I(new C6967e1(interfaceC6988n.p()));
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.N();
        Nj.G g10 = ((I) objA).f85887a;
        interfaceC6988n.N();
        interfaceC6988n.z(-492369756);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj) {
            objA2 = C4.f.h(null);
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.N();
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA2;
        interfaceC6988n.z(-492369756);
        Object objA3 = interfaceC6988n.A();
        if (objA3 == obj) {
            objA3 = new C7012z0(Float.NaN);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.N();
        InterfaceC6995q0 interfaceC6995q0 = (InterfaceC6995q0) objA3;
        U u9 = new U(f11, g10, pVar2, f10, interfaceC6995q0, interfaceC7000t0);
        interfaceC6988n.z(-532443080);
        C6872q positionalThreshold = C6872q.f84089a;
        l.g(positionalThreshold, "positionalThreshold");
        r velocityThreshold = r.f84090a;
        l.g(velocityThreshold, "velocityThreshold");
        ?? r11 = (C6870o) L0.d.c(new Object[0], new u(C6864i.f84036a, new C6865j(positionalThreshold, velocityThreshold, c1250l0, u9)), new C6858c(initialValue, positionalThreshold, velocityThreshold, c1250l0, u9), interfaceC6988n, 72, 4);
        interfaceC6988n.N();
        f11.f62969a = r11;
        if (r11 == 0) {
            l.m("draggableState");
            throw null;
        }
        V.g(r11.e(), new p482xh.V(f11, interfaceC6995q0, null), interfaceC6988n);
        T t9 = f11.f62969a;
        if (t9 == 0) {
            l.m("draggableState");
            throw null;
        }
        C6870o c6870o = (C6870o) t9;
        interfaceC6988n.z(1931186180);
        O1.c cVar = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        interfaceC6988n.z(1157296644);
        boolean zO = interfaceC6988n.O(c6870o);
        Object objA4 = interfaceC6988n.A();
        if (zO || objA4 == obj) {
            objA4 = new p482xh.Q(c6870o, defineValues, cVar);
            interfaceC6988n.t(objA4);
        }
        interfaceC6988n.N();
        ?? r12 = (p482xh.Q) objA4;
        interfaceC6988n.N();
        f10.f62969a = r12;
        if (r12 != 0) {
            interfaceC6988n.N();
            return r12;
        }
        l.m("state");
        throw null;
    }

    public static final AbstractC6333z l(g0 g0Var) {
        l.g(g0Var, "<this>");
        InterfaceC1078k interfaceC1078kD = g0Var.d();
        l.f(interfaceC1078kD, "getContainingDeclaration(...)");
        if (interfaceC1078kD instanceof InterfaceC1076i) {
            List<g0> parameters = ((InterfaceC1076i) interfaceC1078kD).i().getParameters();
            l.f(parameters, "getParameters(...)");
            List<g0> list = parameters;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                p426uj.Y yI = ((g0) it.next()).i();
                l.f(yI, "getTypeConstructor(...)");
                arrayList.add(yI);
            }
            List<AbstractC6333z> upperBounds = g0Var.getUpperBounds();
            l.f(upperBounds, "getUpperBounds(...)");
            return d(arrayList, upperBounds, p232kj.d.e(g0Var));
        }
        if (!(interfaceC1078kD instanceof InterfaceC1088v)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<g0> typeParameters = ((InterfaceC1088v) interfaceC1078kD).getTypeParameters();
        l.f(typeParameters, "getTypeParameters(...)");
        List<g0> list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            p426uj.Y yI2 = ((g0) it2.next()).i();
            l.f(yI2, "getTypeConstructor(...)");
            arrayList2.add(yI2);
        }
        List<AbstractC6333z> upperBounds2 = g0Var.getUpperBounds();
        l.f(upperBounds2, "getUpperBounds(...)");
        return d(arrayList2, upperBounds2, p232kj.d.e(g0Var));
    }

    public static /* synthetic */ boolean m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, m3 m3Var, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(m3Var, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(m3Var) != obj && atomicReferenceFieldUpdater.get(m3Var) != obj) {
                return false;
            }
        }
        return true;
    }

    @Override // Re.Q
    public Object a() {
        return Boolean.valueOf(((InterfaceC4586d5) C4565a5.f53684b.get()).a());
    }
}
