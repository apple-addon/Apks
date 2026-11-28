package p920w0;

import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p112F3.C1255m;
import p118F9.C1356b;
import p118F9.C1360f;
import p150H.C1780W0;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2047D;
import p170I.C2060J0;
import p212K.C2983V0;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5580c1;
import p377S.C5584e;
import p377S.C5591g0;
import p377S.C5605l;
import p377S.C5646y1;
import p378S0.C5662l;
import p438V0.C7017y;
import p520Z2.C8109d;
import p683i1.C19051M;
import p683i1.InterfaceC19043E;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p921w1.C24281v;
import p941x0.InterfaceC24800a0;
import p963y0.EnumC25222A;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24202u1 implements InterfaceC24170p4 {

    /* JADX INFO: renamed from: a */
    public static final C24202u1 f81609a = new C24202u1();

    /* JADX INFO: renamed from: w0.u1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a */
        public static final a f81610a = new a();

        @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
        public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w0.u1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C24177q4 f81611a;

        public b(C24177q4 c24177q4) {
            this.f81611a = c24177q4;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                C5584e.d dVar = C5584e.f18973b;
                C4276e.b bVar = InterfaceC4274c.a.f14530k;
                C24177q4 c24177q4 = this.f81611a;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(dVar, bVar, interfaceC25604n2, 54);
                int iM31805K = interfaceC25604n2.m31805K();
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
                if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                    C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar2);
                }
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                c24177q4.f81475g.invoke(C5580c1.f18968a, interfaceC25604n2, 6);
                interfaceC25604n2.mo31831u();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: w0.u1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21222a<C7017y> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C24177q4 f81612a;

        public c(C24177q4 c24177q4) {
            this.f81612a = c24177q4;
        }

        @Override // p803oi.InterfaceC21222a
        public final C7017y invoke() {
            C24124j6 c24124j6 = this.f81612a.f81478j;
            c24124j6.getClass();
            return new C7017y(C1255m.m2178C(c24124j6.f81089a, c24124j6.f81090b, C2047D.f6661c.mo3390a(0.0f)));
        }
    }

    @Override // p920w0.InterfaceC24170p4
    /* JADX INFO: renamed from: a */
    public final void mo30421a(final C24177q4 c24177q4, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        int i11 = 8;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2137486921);
        int i12 = (c25613qMo31819i.mo31809O(c24177q4) ? 4 : 2) | i10;
        if (c25613qMo31819i.mo31829s(i12 & 1, (i12 & 3) != 2)) {
            float f10 = c24177q4.f81476h;
            if (Float.isNaN(f10) || (Float.floatToRawIntBits(f10) & Log.LOG_LEVEL_OFF) >= 2139095040) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            C24124j6 c24124j6 = c24177q4.f81478j;
            boolean zMo31809O = c25613qMo31819i.mo31809O(c24124j6) | c25613qMo31819i.mo31809O(null);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1091f(new c(c24177q4));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25516D1 interfaceC25516D1M3012a = C1780W0.m3012a(((C7017y) ((InterfaceC25516D1) objMo31795A).getValue()).f23614a, C24006U2.m30346b(EnumC25222A.DefaultEffects, c25613qMo31819i), c25613qMo31819i);
            C1852h c1852hM3073c = C1853i.m3073c(-1658896622, true, new b(c24177q4), c25613qMo31819i);
            c25613qMo31819i.mo31810P(690108113);
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iMo6436d1 = c24177q4.f81469a.mo6436d1(aVar);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC25516D1M3012a);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C5591g0(interfaceC25516D1M3012a, i11);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC4280i interfaceC4280iM8256a = C5662l.m8256a(interfaceC4280iMo6436d1, (InterfaceC21233l) objMo31795A2);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C2060J0(10);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8256a, false, (InterfaceC21233l) objMo31795A3);
            Unit unit = Unit.f64582a;
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = a.f81610a;
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC4280i interfaceC4280iM25265b = C19051M.m25265b(interfaceC4280iM30493b, unit, (PointerInputEventHandler) objMo31795A4);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iM31805K = c25613qMo31819i.m31805K();
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM25265b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            if (c25613qMo31819i.f88052S || !C19981l.m26521c(c25613qMo31819i.mo31795A(), Integer.valueOf(iM31805K))) {
                C1356b.m2281b(iM31805K, c25613qMo31819i, iM31805K, bVar);
            }
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM5180g = C3300f.m5180g(C5646y1.m8249c(aVar, c24177q4.f81477i));
            C25551T c25551t = C24207v.f81678a;
            boolean z10 = (i12 & 14) == 4;
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A5 == c26305a) {
                objMo31795A5 = new InterfaceC24800a0() { // from class: w0.t1
                    @Override // p941x0.InterfaceC24800a0
                    public final float invoke() {
                        c24177q4.getClass();
                        return 0.0f;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            InterfaceC24800a0 interfaceC24800a0 = (InterfaceC24800a0) objMo31795A5;
            long j10 = c24124j6.f81091c;
            C5584e.c cVar = C5584e.f18976e;
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (objMo31795A6 == c26305a) {
                objMo31795A6 = new C2983V0(8);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            C24207v.m30441c(interfaceC4280iM5180g, interfaceC24800a0, j10, c24124j6.f81092d, c24124j6.f81094f, c24124j6.f81093e, c24177q4.f81470b, c24177q4.f81471c, c24177q4.f81472d, (InterfaceC21222a) objMo31795A6, cVar, c24177q4.f81473e, c24177q4.f81474f, c1852hM3073c, c24177q4.f81476h, c25613qMo31819i, 0);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8109d(i10, 1, this, c24177q4);
        }
    }
}
