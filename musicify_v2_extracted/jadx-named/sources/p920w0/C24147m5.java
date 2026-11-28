package p920w0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p118F9.C1360f;
import p151H0.C1852h;
import p151H0.C1853i;
import p155H4.C1894b;
import p212K.C2947D;
import p212K.C2963L;
import p212K.C2965M;
import p212K.C3058w;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p335Q.InterfaceC4709k;
import p377S.C5605l;
import p438V0.C6966L;
import p438V0.C6981a0;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p581cb.C10177F;
import p683i1.C19051M;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21471o0;
import p921w1.C24281v;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25545P0;
import p984z0.C25551T;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.m5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24147m5 {

    /* JADX INFO: renamed from: a */
    public static final C25551T f81212a = new C25551T(new C10177F(2));

    /* JADX INFO: renamed from: w0.m5$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4280i f81213a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC6991f0 f81214b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f81215c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ float f81216d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C2965M f81217e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ float f81218f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f81219g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0, long j10, float f10, C2965M c2965m, float f11, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            this.f81213a = interfaceC4280i;
            this.f81214b = interfaceC6991f0;
            this.f81215c = j10;
            this.f81216d = f10;
            this.f81217e = c2965m;
            this.f81218f = f11;
            this.f81219g = interfaceC21237p;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                InterfaceC4280i interfaceC4280iM30404d = C24147m5.m30404d(this.f81213a, this.f81214b, C24147m5.m30405e(this.f81215c, this.f81216d, interfaceC25604n2), this.f81217e, ((InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h)).mo6312A1(this.f81218f));
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C2947D(8);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM30404d, false, (InterfaceC21233l) objMo31795A);
                Unit unit = Unit.f64582a;
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = C24139l5.f81157a;
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM30493b, unit, (PointerInputEventHandler) objMo31795A2);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, true);
                int iM31805K = interfaceC25604n2.m31805K();
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25265b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                    C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                }
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                this.f81219g.invoke(interfaceC25604n2, 0);
                interfaceC25604n2.mo31831u();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m30401a(InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, float f10, float f11, C2965M c2965m, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        if ((i11 & 1) != 0) {
            interfaceC4280i = InterfaceC4280i.a.f14547a;
        }
        if ((i11 & 2) != 0) {
            interfaceC6991f0 = C6981a0.f23513a;
        }
        if ((i11 & 4) != 0) {
            j10 = ((C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a)).f81345p;
        }
        if ((i11 & 8) != 0) {
            j11 = C24173q0.m30423b(j10, interfaceC25604n);
        }
        if ((i11 & 16) != 0) {
            f10 = 0;
        }
        if ((i11 & 32) != 0) {
            f11 = 0;
        }
        if ((i11 & 64) != 0) {
            c2965m = null;
        }
        C25551T c25551t = f81212a;
        float f12 = f10 + ((C4292f) interfaceC25604n.mo31835y(c25551t)).f14580a;
        C25520F.m31682b(new C25545P0[]{C24215w0.f81714a.mo31680b(new C7017y(j11)), c25551t.mo31680b(new C4292f(f12))}, C1853i.m3073c(421772006, true, new a(interfaceC4280i, interfaceC6991f0, j10, f12, c2965m, f11, interfaceC21237p), interfaceC25604n), interfaceC25604n, 56);
    }

    /* JADX INFO: renamed from: b */
    public static final void m30402b(boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, boolean z11, InterfaceC6991f0 interfaceC6991f0, long j10, float f10, C2965M c2965m, InterfaceC4709k interfaceC4709k, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        long jM30423b = C24173q0.m30423b(j10, interfaceC25604n);
        float f11 = 0;
        float f12 = (i11 & 256) != 0 ? 0 : f10;
        InterfaceC4709k interfaceC4709k2 = (i11 & 1024) != 0 ? null : interfaceC4709k;
        if (interfaceC4709k2 == null) {
            interfaceC25604n.mo31810P(1528143336);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C1894b.m3197b(interfaceC25604n);
            }
            interfaceC4709k2 = (InterfaceC4709k) objMo31795A;
        } else {
            interfaceC25604n.mo31810P(-227800369);
        }
        interfaceC25604n.mo31804J();
        InterfaceC4709k interfaceC4709k3 = interfaceC4709k2;
        C25551T c25551t = f81212a;
        float f13 = ((C4292f) interfaceC25604n.mo31835y(c25551t)).f14580a + f11;
        C25520F.m31682b(new C25545P0[]{C24215w0.f81714a.mo31680b(new C7017y(jM30423b)), c25551t.mo31680b(new C4292f(f13))}, C1853i.m3073c(1508735219, true, new C24163o5(interfaceC4280i, interfaceC6991f0, j10, f13, c2965m, z10, interfaceC4709k3, z11, interfaceC21222a, f12, c1852h), interfaceC25604n), interfaceC25604n, 56);
    }

    /* JADX INFO: renamed from: c */
    public static final void m30403c(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, boolean z10, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, float f10, C2965M c2965m, InterfaceC4709k interfaceC4709k, C1852h c1852h, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        InterfaceC4709k interfaceC4709k2;
        float f11 = 0;
        float f12 = (i11 & 128) != 0 ? 0 : f10;
        if (interfaceC4709k == null) {
            interfaceC25604n.mo31810P(-1701037204);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = C1894b.m3197b(interfaceC25604n);
            }
            interfaceC25604n.mo31804J();
            interfaceC4709k2 = (InterfaceC4709k) objMo31795A;
        } else {
            interfaceC25604n.mo31810P(2023337163);
            interfaceC25604n.mo31804J();
            interfaceC4709k2 = interfaceC4709k;
        }
        C25551T c25551t = f81212a;
        float f13 = ((C4292f) interfaceC25604n.mo31835y(c25551t)).f14580a + f11;
        C25520F.m31682b(new C25545P0[]{C24215w0.f81714a.mo31680b(new C7017y(j11)), c25551t.mo31680b(new C4292f(f13))}, C1853i.m3073c(849208527, true, new C24155n5(interfaceC4280i, interfaceC6991f0, j10, f13, c2965m, interfaceC4709k2, z10, interfaceC21222a, f12, c1852h), interfaceC25604n), interfaceC25604n, 56);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4280i m30404d(InterfaceC4280i interfaceC4280i, InterfaceC6991f0 interfaceC6991f0, long j10, C2965M c2965m, float f10) {
        InterfaceC6991f0 interfaceC6991f1;
        InterfaceC4280i interfaceC4280iM9337b;
        InterfaceC4280i c2963l = InterfaceC4280i.a.f14547a;
        if (f10 > 0.0f) {
            interfaceC6991f1 = interfaceC6991f0;
            interfaceC4280iM9337b = C6966L.m9337b(c2963l, 0.0f, 0.0f, 0.0f, f10, interfaceC6991f1, 124895);
        } else {
            interfaceC6991f1 = interfaceC6991f0;
            interfaceC4280iM9337b = c2963l;
        }
        InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280i.mo6436d1(interfaceC4280iM9337b);
        if (c2965m != null) {
            c2963l = new C2963L(c2965m.f9596a, c2965m.f9597b, interfaceC6991f1);
        }
        return C3300f.m5179f(C3058w.m4886b(interfaceC4280iMo6436d1.mo6436d1(c2963l), j10, interfaceC6991f1), interfaceC6991f1);
    }

    /* JADX INFO: renamed from: e */
    public static final long m30405e(long j10, float f10, InterfaceC25604n interfaceC25604n) {
        C24158o0 c24158o0 = (C24158o0) interfaceC25604n.mo31835y(C24173q0.f81449a);
        boolean zBooleanValue = ((Boolean) interfaceC25604n.mo31835y(C24173q0.f81450b)).booleanValue();
        if (!C7017y.m9470c(j10, c24158o0.f81345p) || !zBooleanValue) {
            return j10;
        }
        boolean zM6472e = C4292f.m6472e(f10, 0);
        long j11 = c24158o0.f81345p;
        if (zM6472e) {
            return j11;
        }
        return C1255m.m2176A(C7017y.m9469b(c24158o0.f81349t, ((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f), j11);
    }
}
