package p446w0;

import F3.m;
import F9.f;
import H4.b;
import K.C1565w;
import K.D;
import K.M;
import Nj.K;
import O0.h;
import O0.i;
import O1.c;
import Q.k;
import S.C2076l;
import V0.C2558y;
import V0.L;
import V0.a0;
import V0.f0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import p057cb.F;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p447w1.v;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.P0;
import p506z0.T;

/* JADX INFO: renamed from: w0.m5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6455m5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f79408a = new T(new F(2));

    /* JADX INFO: renamed from: w0.m5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ i f79409a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f0 f79410b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f79411c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f79412d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ M f79413e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f79414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f79415g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(i iVar, f0 f0Var, long j10, float f10, M m10, float f11, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            this.f79409a = iVar;
            this.f79410b = f0Var;
            this.f79411c = j10;
            this.f79412d = f10;
            this.f79413e = m10;
            this.f79414f = f11;
            this.f79415g = pVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                i iVarD = C6455m5.d(this.f79409a, this.f79410b, C6455m5.e(this.f79411c, this.f79412d, interfaceC6988n2), this.f79413e, ((c) interfaceC6988n2.y(C5675o0.f67966h)).A1(this.f79414f));
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new D(8);
                    interfaceC6988n2.t(objA);
                }
                i iVarB = v.b(iVarD, false, (l) objA);
                Unit unit = Unit.f62964a;
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    objA2 = C6448l5.f79354a;
                    interfaceC6988n2.t(objA2);
                }
                i iVarB2 = p173i1.M.b(iVarB, unit, (PointerInputEventHandler) objA2);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, true);
                int iK = interfaceC6988n2.K();
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarB2, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                    f.d(iK, interfaceC6988n2, iK, bVar);
                }
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                this.f79415g.invoke(interfaceC6988n2, 0);
                interfaceC6988n2.u();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(i iVar, f0 f0Var, long j10, long j11, float f10, float f11, M m10, p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        if ((i11 & 1) != 0) {
            iVar = i.a.f14365a;
        }
        if ((i11 & 2) != 0) {
            f0Var = a0.f23213a;
        }
        if ((i11 & 4) != 0) {
            j10 = ((C6464o0) interfaceC6988n.y(C6478q0.f79637a)).f79537p;
        }
        if ((i11 & 8) != 0) {
            j11 = C6478q0.b(j10, interfaceC6988n);
        }
        if ((i11 & 16) != 0) {
            f10 = 0;
        }
        if ((i11 & 32) != 0) {
            f11 = 0;
        }
        if ((i11 & 64) != 0) {
            m10 = null;
        }
        T t9 = f79408a;
        float f12 = f10 + ((O1.f) interfaceC6988n.y(t9)).f14397a;
        p506z0.F.b(new P0[]{C6519w0.f79895a.b(new C2558y(j11)), t9.b(new O1.f(f12))}, H0.i.c(421772006, true, new a(iVar, f0Var, j10, f12, m10, f11, pVar), interfaceC6988n), interfaceC6988n, 56);
    }

    public static final void b(boolean z10, p308oi.a aVar, i iVar, boolean z11, f0 f0Var, long j10, float f10, M m10, k kVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        long jB = C6478q0.b(j10, interfaceC6988n);
        float f11 = 0;
        float f12 = (i11 & 256) != 0 ? 0 : f10;
        k kVar2 = (i11 & 1024) != 0 ? null : kVar;
        if (kVar2 == null) {
            interfaceC6988n.P(1528143336);
            Object objA = interfaceC6988n.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = b.b(interfaceC6988n);
            }
            kVar2 = (k) objA;
        } else {
            interfaceC6988n.P(-227800369);
        }
        interfaceC6988n.J();
        k kVar3 = kVar2;
        T t9 = f79408a;
        float f13 = ((O1.f) interfaceC6988n.y(t9)).f14397a + f11;
        p506z0.F.b(new P0[]{C6519w0.f79895a.b(new C2558y(jB)), t9.b(new O1.f(f13))}, H0.i.c(1508735219, true, new C6469o5(iVar, f0Var, j10, f13, m10, z10, kVar3, z11, aVar, f12, hVar), interfaceC6988n), interfaceC6988n, 56);
    }

    public static final void c(p308oi.a aVar, i iVar, boolean z10, f0 f0Var, long j10, long j11, float f10, M m10, k kVar, H0.h hVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        k kVar2;
        float f11 = 0;
        float f12 = (i11 & 128) != 0 ? 0 : f10;
        if (kVar == null) {
            interfaceC6988n.P(-1701037204);
            Object objA = interfaceC6988n.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = b.b(interfaceC6988n);
            }
            interfaceC6988n.J();
            kVar2 = (k) objA;
        } else {
            interfaceC6988n.P(2023337163);
            interfaceC6988n.J();
            kVar2 = kVar;
        }
        T t9 = f79408a;
        float f13 = ((O1.f) interfaceC6988n.y(t9)).f14397a + f11;
        p506z0.F.b(new P0[]{C6519w0.f79895a.b(new C2558y(j11)), t9.b(new O1.f(f13))}, H0.i.c(849208527, true, new C6462n5(iVar, f0Var, j10, f13, m10, kVar2, z10, aVar, f12, hVar), interfaceC6988n), interfaceC6988n, 56);
    }

    public static final i d(i iVar, f0 f0Var, long j10, M m10, float f10) {
        f0 f0Var2;
        i iVarB;
        i l = i.a.f14365a;
        if (f10 > 0.0f) {
            f0Var2 = f0Var;
            iVarB = L.b(l, 0.0f, 0.0f, 0.0f, f10, f0Var2, 124895);
        } else {
            f0Var2 = f0Var;
            iVarB = l;
        }
        i iVarD1 = iVar.d1(iVarB);
        if (m10 != null) {
            l = new K.L(m10.f9484a, m10.f9485b, f0Var2);
        }
        return Kf.f.f(C1565w.b(iVarD1.d1(l), j10, f0Var2), f0Var2);
    }

    public static final long e(long j10, float f10, InterfaceC6988n interfaceC6988n) {
        C6464o0 c6464o0 = (C6464o0) interfaceC6988n.y(C6478q0.f79637a);
        boolean zBooleanValue = ((Boolean) interfaceC6988n.y(C6478q0.f79638b)).booleanValue();
        if (!C2558y.c(j10, c6464o0.f79537p) || !zBooleanValue) {
            return j10;
        }
        boolean zE = O1.f.e(f10, 0);
        long j11 = c6464o0.f79537p;
        if (zE) {
            return j11;
        }
        return m.A(C2558y.b(c6464o0.f79541t, ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f), j11);
    }
}
