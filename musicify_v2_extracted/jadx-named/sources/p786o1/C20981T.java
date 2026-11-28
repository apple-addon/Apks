package p786o1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C17183j2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4296j;
import p295O1.C4298l;
import p438V0.InterfaceC6967M;
import p498Y0.C7880e;
import p741l1.C20115a;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p942x1.C24854d;

/* JADX INFO: renamed from: o1.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20981T extends AbstractC20556y0 implements InterfaceC20506Z, InterfaceC20990b, InterfaceC20987Z {

    /* JADX INFO: renamed from: L */
    public InterfaceC21233l<? super InterfaceC6967M, Unit> f68295L;

    /* JADX INFO: renamed from: M */
    public C7880e f68296M;

    /* JADX INFO: renamed from: Q */
    public float f68297Q;

    /* JADX INFO: renamed from: U */
    public Object f68299U;

    /* JADX INFO: renamed from: V */
    public boolean f68300V;

    /* JADX INFO: renamed from: W */
    public boolean f68301W;

    /* JADX INFO: renamed from: X */
    public boolean f68302X;

    /* JADX INFO: renamed from: Y */
    public boolean f68303Y;

    /* JADX INFO: renamed from: Z */
    public boolean f68304Z;

    /* JADX INFO: renamed from: d0 */
    public boolean f68308d0;

    /* JADX INFO: renamed from: f */
    public final C20966J f68310f;

    /* JADX INFO: renamed from: g */
    public boolean f68312g;

    /* JADX INFO: renamed from: h0 */
    public float f68315h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f68316i0;

    /* JADX INFO: renamed from: j0 */
    public InterfaceC21233l<? super InterfaceC6967M, Unit> f68318j0;

    /* JADX INFO: renamed from: k */
    public boolean f68319k;

    /* JADX INFO: renamed from: k0 */
    public C7880e f68320k0;

    /* JADX INFO: renamed from: l */
    public boolean f68321l;

    /* JADX INFO: renamed from: m0 */
    public float f68323m0;

    /* JADX INFO: renamed from: o0 */
    public boolean f68325o0;

    /* JADX INFO: renamed from: y */
    public boolean f68327y;

    /* JADX INFO: renamed from: h */
    public int f68314h = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: j */
    public int f68317j = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: x */
    public C20956E.f f68326x = C20956E.f.NotUsed;

    /* JADX INFO: renamed from: H */
    public long f68294H = 0;

    /* JADX INFO: renamed from: T */
    public boolean f68298T = true;

    /* JADX INFO: renamed from: a0 */
    public final C20960G f68305a0 = new C20960G(this);

    /* JADX INFO: renamed from: b0 */
    public final C0212c<C20981T> f68306b0 = new C0212c<>(0, new C20981T[16]);

    /* JADX INFO: renamed from: c0 */
    public boolean f68307c0 = true;

    /* JADX INFO: renamed from: e0 */
    public long f68309e0 = C4288b.m6460b(0, 0, 15);

    /* JADX INFO: renamed from: f0 */
    public final c f68311f0 = new c();

    /* JADX INFO: renamed from: g0 */
    public final b f68313g0 = new b();

    /* JADX INFO: renamed from: l0 */
    public long f68322l0 = 0;

    /* JADX INFO: renamed from: n0 */
    public final d f68324n0 = new d();

    /* JADX INFO: renamed from: o1.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f68328a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f68329b;

        static {
            int[] iArr = new int[C20956E.d.values().length];
            try {
                iArr[C20956E.d.Measuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C20956E.d.LayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f68328a = iArr;
            int[] iArr2 = new int[C20956E.f.values().length];
            try {
                iArr2[C20956E.f.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[C20956E.f.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f68329b = iArr2;
        }
    }

    /* JADX INFO: renamed from: o1.T$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public b() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C20981T c20981t = C20981T.this;
            C20966J c20966j = c20981t.f68310f;
            c20966j.f68207i = 0;
            C0212c<C20956E> c0212cM27566K = c20966j.f68199a.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20981T c20981t2 = c20956eArr[i11].f68165j0.f68214p;
                c20981t2.f68314h = c20981t2.f68317j;
                c20981t2.f68317j = Log.LOG_LEVEL_OFF;
                c20981t2.f68301W = false;
                if (c20981t2.f68326x == C20956E.f.InLayoutBlock) {
                    c20981t2.f68326x = C20956E.f.NotUsed;
                }
            }
            c20981t.mo27663n(C20982U.f68334a);
            boolean z10 = c20981t.mo27666s().f68225l;
            C20966J c20966j2 = c20981t.f68310f;
            if (z10) {
                List<C20956E> listM27556A = c20966j2.f68199a.m27556A();
                int size = listM27556A.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((C20956E) ((C0212c.a) listM27556A).get(i12)).f68163i0.f68352d.f68225l = true;
                }
            }
            c20981t.mo27666s().mo27646w0().mo8766n();
            if (c20981t.mo27666s().f68225l) {
                List<C20956E> listM27556A2 = c20966j2.f68199a.m27556A();
                int size2 = listM27556A2.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    ((C20956E) ((C0212c.a) listM27556A2).get(i13)).f68163i0.f68352d.f68225l = false;
                }
            }
            C20956E c20956e = c20966j2.f68199a;
            C0212c<C20956E> c0212cM27566K2 = c20956e.m27566K();
            C20956E[] c20956eArr2 = c0212cM27566K2.f732a;
            int i14 = c0212cM27566K2.f734c;
            for (int i15 = 0; i15 < i14; i15++) {
                C20956E c20956e2 = c20956eArr2[i15];
                if (c20956e2.f68165j0.f68214p.f68314h != c20956e2.m27564I()) {
                    c20956e.m27579X();
                    c20956e.m27569N();
                    if (c20956e2.m27564I() == Integer.MAX_VALUE) {
                        C20966J c20966j3 = c20956e2.f68165j0;
                        if (c20966j3.f68201c || C17183j2.m21554e(c20956e2)) {
                            C20976O c20976o = c20966j3.f68215q;
                            C19981l.m26522d(c20976o);
                            c20976o.m27658e0(false);
                        }
                        c20966j3.f68214p.m27691l0();
                    }
                }
            }
            c20981t.mo27663n(C20983V.f68335a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.T$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C20981T c20981t = C20981T.this;
            c20981t.f68310f.m27620a().mo27057z(c20981t.f68309e0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.T$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            AbstractC20556y0.a placementScope;
            C20981T c20981t = C20981T.this;
            AbstractC20995d0 abstractC20995d0 = c20981t.f68310f.m27620a().f68386V;
            C20966J c20966j = c20981t.f68310f;
            if (abstractC20995d0 == null || (placementScope = abstractC20995d0.f68226x) == null) {
                placementScope = C20964I.m27619a(c20966j.f68199a).getPlacementScope();
            }
            InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l = c20981t.f68318j0;
            C7880e c7880e = c20981t.f68320k0;
            if (c7880e != null) {
                AbstractC20995d0 abstractC20995d0M27620a = c20966j.m27620a();
                long j10 = c20981t.f68322l0;
                float f10 = c20981t.f68323m0;
                placementScope.getClass();
                AbstractC20556y0.a.m27085b(placementScope, abstractC20995d0M27620a);
                abstractC20995d0M27620a.mo27082W(C4296j.m6484d(j10, abstractC20995d0M27620a.f66674e), f10, c7880e);
            } else if (interfaceC21233l == null) {
                AbstractC20995d0 abstractC20995d0M27620a2 = c20966j.m27620a();
                long j11 = c20981t.f68322l0;
                float f11 = c20981t.f68323m0;
                placementScope.getClass();
                AbstractC20556y0.a.m27085b(placementScope, abstractC20995d0M27620a2);
                abstractC20995d0M27620a2.mo27070X(C4296j.m6484d(j11, abstractC20995d0M27620a2.f66674e), f11, null);
            } else {
                AbstractC20995d0 abstractC20995d0M27620a3 = c20966j.m27620a();
                long j12 = c20981t.f68322l0;
                float f12 = c20981t.f68323m0;
                placementScope.getClass();
                AbstractC20556y0.a.m27085b(placementScope, abstractC20995d0M27620a3);
                abstractC20995d0M27620a3.mo27070X(C4296j.m6484d(j12, abstractC20995d0M27620a3.f66674e), f12, interfaceC21233l);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.T$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21233l<InterfaceC20990b, Unit> {

        /* JADX INFO: renamed from: a */
        public static final e f68333a = new e(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC20990b interfaceC20990b) {
            interfaceC20990b.mo27660j().f68339c = false;
            return Unit.f64582a;
        }
    }

    public C20981T(C20966J c20966j) {
        this.f68310f = c20966j;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m27687A0(long j10, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l, C7880e c7880e) {
        AbstractC20556y0.a placementScope;
        C20966J c20966j = this.f68310f;
        C20956E c20956e = c20966j.f68199a;
        try {
            this.f68301W = true;
            if (!C4296j.m6482b(j10, this.f68294H) || this.f68325o0) {
                if (c20966j.f68209k || c20966j.f68208j || this.f68325o0) {
                    this.f68303Y = true;
                    this.f68325o0 = false;
                }
                m27692n0();
            }
            C20976O c20976o = c20966j.f68215q;
            if (c20976o != null && c20976o.f68253T == C20976O.a.IsNotPlaced) {
                C20966J c20966j2 = c20976o.f68265f;
                if (!C17183j2.m21554e(c20966j2.f68199a)) {
                    c20966j2.f68201c = true;
                }
            }
            C20976O c20976o2 = c20966j.f68215q;
            if (c20976o2 != null && c20976o2.m27657c0()) {
                AbstractC20995d0 abstractC20995d0 = c20966j.m27620a().f68386V;
                C20956E c20956e2 = c20966j.f68199a;
                if (abstractC20995d0 == null || (placementScope = abstractC20995d0.f68226x) == null) {
                    placementScope = C20964I.m27619a(c20956e2).getPlacementScope();
                }
                C20976O c20976o3 = c20966j.f68215q;
                C19981l.m26522d(c20976o3);
                C20956E c20956eM27563H = c20956e2.m27563H();
                if (c20956eM27563H != null) {
                    c20956eM27563H.f68165j0.f68206h = 0;
                }
                c20976o3.f68268j = Log.LOG_LEVEL_OFF;
                placementScope.m27094h(c20976o3, (int) (j10 >> 32), (int) (4294967295L & j10), 0.0f);
            }
            C20976O c20976o4 = c20966j.f68215q;
            if (c20976o4 != null && !c20976o4.f68271x) {
                C20115a.m26657b("Error: Placement happened before lookahead.");
            }
            m27695w0(j10, f10, interfaceC21233l, c7880e);
            Unit unit = Unit.f64582a;
        } catch (Throwable th2) {
            c20956e.m27590j0(th2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m27688B0(long j10) {
        C20966J c20966j = this.f68310f;
        C20956E c20956e = c20966j.f68199a;
        C20956E c20956e2 = c20966j.f68199a;
        try {
            if (c20956e.f68177t0) {
                C20115a.m26656a("measure is called on a deactivated node");
            }
            InterfaceC21021q0 interfaceC21021q0M27619a = C20964I.m27619a(c20956e2);
            C20956E c20956eM27563H = c20956e2.m27563H();
            boolean z10 = true;
            c20956e2.f68162h0 = c20956e2.f68162h0 || (c20956eM27563H != null && c20956eM27563H.f68162h0);
            if (!c20956e2.m27559D() && C4287a.m6447b(this.f66673d, j10)) {
                ((ViewTreeObserverOnGlobalLayoutListenerC8824a) interfaceC21021q0M27619a).m11479o(c20956e2, false);
                c20956e2.m27588i0();
                return false;
            }
            this.f68305a0.f68342f = false;
            mo27663n(e.f68333a);
            this.f68319k = true;
            long j11 = c20966j.m27620a().f66672c;
            m27084Z(j10);
            C20956E.d dVar = c20966j.f68202d;
            C20956E.d dVar2 = C20956E.d.Idle;
            if (dVar != dVar2) {
                C20115a.m26657b("layout state is not idle before measure starts");
            }
            this.f68309e0 = j10;
            C20956E.d dVar3 = C20956E.d.Measuring;
            c20966j.f68202d = dVar3;
            this.f68302X = false;
            C20949A0 snapshotObserver = C20964I.m27619a(c20956e2).getSnapshotObserver();
            snapshotObserver.f68113a.m5563c(c20956e2, snapshotObserver.f68115c, this.f68311f0);
            if (c20966j.f68202d == dVar3) {
                this.f68303Y = true;
                this.f68304Z = true;
                c20966j.f68202d = dVar2;
            }
            if (C4298l.m6491b(c20966j.m27620a().f66672c, j11) && c20966j.m27620a().f66670a == this.f66670a && c20966j.m27620a().f66671b == this.f66671b) {
                z10 = false;
            }
            m27083Y((((long) c20966j.m27620a().f66671b) & 4294967295L) | (((long) c20966j.m27620a().f66670a) << 32));
            return z10;
        } catch (Throwable th2) {
            c20956e.m27590j0(th2);
            throw null;
        }
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: O */
    public final void mo27656O() {
        C20956E.m27553g0(this.f68310f.f68199a, false, 7);
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: Q */
    public final int mo27079Q() {
        return this.f68310f.m27620a().mo27079Q();
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: T */
    public final int mo27080T() {
        return this.f68310f.m27620a().mo27080T();
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: W */
    public final void mo27082W(long j10, float f10, C7880e c7880e) {
        m27687A0(j10, f10, null, c7880e);
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: X */
    public final void mo27070X(long j10, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
        m27687A0(j10, f10, interfaceC21233l, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final List<C20981T> m27689c0() {
        C20966J c20966j = this.f68310f;
        c20966j.f68199a.m27599o0();
        boolean z10 = this.f68307c0;
        C0212c<C20981T> c0212c = this.f68306b0;
        if (!z10) {
            return c0212c.m407n();
        }
        C20956E c20956e = c20966j.f68199a;
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            if (c0212c.f734c <= i11) {
                c0212c.m403e(c20956e2.f68165j0.f68214p);
            } else {
                C20981T c20981t = c20956e2.f68165j0.f68214p;
                C20981T[] c20981tArr = c0212c.f732a;
                C20981T c20981t2 = c20981tArr[i11];
                c20981tArr[i11] = c20981t;
            }
        }
        c0212c.m413u(((C0212c.a) c20956e.m27556A()).f735a.f734c, c0212c.f734c);
        this.f68307c0 = false;
        return c0212c.m407n();
    }

    @Override // p757m1.InterfaceC20516e0, p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: d */
    public final Object mo27064d() {
        return this.f68299U;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m27690e0() {
        boolean z10 = this.f68300V;
        this.f68300V = true;
        C20966J c20966j = this.f68310f;
        C20956E c20956e = c20966j.f68199a;
        if (!z10) {
            c20956e.f68163i0.f68351c.m27721I1();
            C20964I.m27619a(c20956e).getRectManager().m30907e(c20966j.f68199a, true);
            if (c20956e.m27559D()) {
                C20956E.m27553g0(c20956e, true, 6);
            } else if (c20956e.f68165j0.f68203e) {
                C20956E.m27552e0(c20956e, true, 6);
            }
        }
        C20991b0 c20991b0 = c20956e.f68163i0;
        AbstractC20995d0 abstractC20995d0 = c20991b0.f68351c.f68385U;
        for (AbstractC20995d0 abstractC20995d1 = c20991b0.f68352d; !C19981l.m26521c(abstractC20995d1, abstractC20995d0) && abstractC20995d1 != null; abstractC20995d1 = abstractC20995d1.f68385U) {
            if (abstractC20995d1.f68406p0) {
                abstractC20995d1.m27717C1();
            }
        }
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            if (c20956e2.m27564I() != Integer.MAX_VALUE) {
                c20956e2.f68165j0.f68214p.m27690e0();
                C20956E.m27554h0(c20956e2);
            }
        }
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: f */
    public final int mo27066f(int i10) {
        C20966J c20966j = this.f68310f;
        if (!C17183j2.m21554e(c20966j.f68199a)) {
            m27693p0();
            return c20966j.m27620a().mo27066f(i10);
        }
        C20976O c20976o = c20966j.f68215q;
        C19981l.m26522d(c20976o);
        return c20976o.mo27066f(i10);
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: g */
    public final InterfaceC20990b mo27659g() {
        C20966J c20966j;
        C20956E c20956eM27563H = this.f68310f.f68199a.m27563H();
        if (c20956eM27563H == null || (c20966j = c20956eM27563H.f68165j0) == null) {
            return null;
        }
        return c20966j.f68214p;
    }

    @Override // p757m1.InterfaceC20516e0
    /* JADX INFO: renamed from: h */
    public final int mo27065h(AbstractC20507a abstractC20507a) {
        C20966J c20966j = this.f68310f;
        C20956E c20956eM27563H = c20966j.f68199a.m27563H();
        C20956E.d dVar = c20956eM27563H != null ? c20956eM27563H.f68165j0.f68202d : null;
        C20956E.d dVar2 = C20956E.d.Measuring;
        C20960G c20960g = this.f68305a0;
        if (dVar == dVar2) {
            c20960g.f68339c = true;
        } else {
            C20956E c20956eM27563H2 = c20966j.f68199a.m27563H();
            if ((c20956eM27563H2 != null ? c20956eM27563H2.f68165j0.f68202d : null) == C20956E.d.LayingOut) {
                c20960g.f68340d = true;
            }
        }
        this.f68327y = true;
        int iMo27065h = c20966j.m27620a().mo27065h(abstractC20507a);
        this.f68327y = false;
        return iMo27065h;
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: j */
    public final AbstractC20988a mo27660j() {
        return this.f68305a0;
    }

    @Override // p786o1.InterfaceC20987Z
    /* JADX INFO: renamed from: k */
    public final void mo27641k(boolean z10) {
        C20966J c20966j = this.f68310f;
        if (z10 != c20966j.m27620a().f68223j) {
            c20966j.m27620a().f68223j = z10;
            this.f68325o0 = true;
        }
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: l */
    public final void mo27661l() {
        this.f68308d0 = true;
        C20960G c20960g = this.f68305a0;
        c20960g.m27703i();
        boolean z10 = this.f68303Y;
        C20966J c20966j = this.f68310f;
        if (z10) {
            C0212c<C20956E> c0212cM27566K = c20966j.f68199a.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20956E c20956e = c20956eArr[i11];
                if (c20956e.m27559D() && c20956e.m27560E() == C20956E.f.InMeasureBlock && C20956E.m27551Z(c20956e)) {
                    C20956E.m27553g0(c20966j.f68199a, false, 7);
                }
            }
        }
        if (this.f68304Z || (!this.f68327y && !mo27666s().f68225l && this.f68303Y)) {
            this.f68303Y = false;
            C20956E.d dVar = c20966j.f68202d;
            c20966j.f68202d = C20956E.d.LayingOut;
            c20966j.m27626g(false);
            C20956E c20956e2 = c20966j.f68199a;
            C20949A0 snapshotObserver = C20964I.m27619a(c20956e2).getSnapshotObserver();
            snapshotObserver.f68113a.m5563c(c20956e2, snapshotObserver.f68117e, this.f68313g0);
            c20966j.f68202d = dVar;
            this.f68304Z = false;
        }
        if (c20960g.f68340d) {
            c20960g.f68341e = true;
        }
        if (c20960g.f68338b && c20960g.m27700f()) {
            c20960g.m27702h();
        }
        this.f68308d0 = false;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m27691l0() {
        if (this.f68300V) {
            this.f68300V = false;
            C20966J c20966j = this.f68310f;
            C24854d rectManager = C20964I.m27619a(c20966j.f68199a).getRectManager();
            C20956E c20956e = c20966j.f68199a;
            rectManager.m30908g(c20956e);
            C20991b0 c20991b0 = c20956e.f68163i0;
            AbstractC20995d0 abstractC20995d0 = c20991b0.f68351c.f68385U;
            for (AbstractC20995d0 abstractC20995d1 = c20991b0.f68352d; !C19981l.m26521c(abstractC20995d1, abstractC20995d0) && abstractC20995d1 != null; abstractC20995d1 = abstractC20995d1.f68385U) {
                abstractC20995d1.m27723N1();
                abstractC20995d1.m27730W1();
            }
            C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                c20956eArr[i11].f68165j0.f68214p.m27691l0();
            }
        }
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: n */
    public final void mo27663n(InterfaceC21233l<? super InterfaceC20990b, Unit> interfaceC21233l) {
        C0212c<C20956E> c0212cM27566K = this.f68310f.f68199a.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            interfaceC21233l.invoke(c20956eArr[i11].f68165j0.f68214p);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m27692n0() {
        C20966J c20966j = this.f68310f;
        if (c20966j.f68210l > 0) {
            C0212c<C20956E> c0212cM27566K = c20966j.f68199a.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20956E c20956e = c20956eArr[i11];
                C20966J c20966j2 = c20956e.f68165j0;
                boolean z10 = c20966j2.f68208j;
                C20981T c20981t = c20966j2.f68214p;
                if ((z10 || c20966j2.f68209k) && !c20981t.f68303Y) {
                    c20956e.m27586f0(false);
                }
                c20981t.m27692n0();
            }
        }
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: o */
    public final int mo27067o(int i10) {
        C20966J c20966j = this.f68310f;
        if (!C17183j2.m21554e(c20966j.f68199a)) {
            m27693p0();
            return c20966j.m27620a().mo27067o(i10);
        }
        C20976O c20976o = c20966j.f68215q;
        C19981l.m26522d(c20976o);
        return c20976o.mo27067o(i10);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m27693p0() {
        C20956E.f fVar;
        C20966J c20966j = this.f68310f;
        C20956E.m27553g0(c20966j.f68199a, false, 7);
        C20956E c20956e = c20966j.f68199a;
        C20956E c20956eM27563H = c20956e.m27563H();
        if (c20956eM27563H == null || c20956e.f68158f0 != C20956E.f.NotUsed) {
            return;
        }
        int i10 = a.f68328a[c20956eM27563H.f68165j0.f68202d.ordinal()];
        if (i10 != 1) {
            fVar = i10 != 2 ? c20956eM27563H.f68158f0 : C20956E.f.InLayoutBlock;
        } else {
            fVar = C20956E.f.InMeasureBlock;
        }
        c20956e.f68158f0 = fVar;
    }

    @Override // p786o1.InterfaceC20990b
    public final void requestLayout() {
        C20956E c20956e = this.f68310f.f68199a;
        C20956E.c cVar = C20956E.f68132u0;
        c20956e.m27586f0(false);
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: s */
    public final C21030v mo27666s() {
        return this.f68310f.f68199a.f68163i0.f68351c;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m27694u0() {
        this.f68316i0 = true;
        C20966J c20966j = this.f68310f;
        C20956E c20956eM27563H = c20966j.f68199a.m27563H();
        float f10 = mo27666s().f68396f0;
        C20956E c20956e = c20966j.f68199a;
        C20991b0 c20991b0 = c20956e.f68163i0;
        AbstractC20995d0 abstractC20995d0 = c20991b0.f68352d;
        while (abstractC20995d0 != c20991b0.f68351c) {
            C19981l.m26523e(abstractC20995d0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C20952C c20952c = (C20952C) abstractC20995d0;
            f10 += c20952c.f68396f0;
            abstractC20995d0 = c20952c.f68385U;
        }
        if (f10 != this.f68315h0) {
            this.f68315h0 = f10;
            if (c20956eM27563H != null) {
                c20956eM27563H.m27579X();
            }
            if (c20956eM27563H != null) {
                c20956eM27563H.m27569N();
            }
        }
        if (!mo27666s().f68225l) {
            boolean z10 = this.f68300V;
            if (!z10 || this.f68305a0.m27699e()) {
                m27690e0();
            }
            if (z10) {
                c20956e.f68163i0.f68351c.m27721I1();
            } else {
                if (c20956eM27563H != null) {
                    c20956eM27563H.m27569N();
                }
                if (this.f68312g && c20956eM27563H != null) {
                    c20956eM27563H.m27586f0(false);
                }
            }
        }
        if (c20956eM27563H == null) {
            this.f68317j = 0;
        } else if (!this.f68312g) {
            C20966J c20966j2 = c20956eM27563H.f68165j0;
            if (c20966j2.f68202d == C20956E.d.LayingOut) {
                if (this.f68317j != Integer.MAX_VALUE) {
                    C20115a.m26657b("Place was called on a node which was placed already");
                }
                int i10 = c20966j2.f68207i;
                this.f68317j = i10;
                c20966j2.f68207i = i10 + 1;
            }
        }
        mo27661l();
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: v */
    public final int mo27068v(int i10) {
        C20966J c20966j = this.f68310f;
        if (!C17183j2.m21554e(c20966j.f68199a)) {
            m27693p0();
            return c20966j.m27620a().mo27068v(i10);
        }
        C20976O c20976o = c20966j.f68215q;
        C19981l.m26522d(c20976o);
        return c20976o.mo27068v(i10);
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: w */
    public final int mo27668w() {
        return this.f68317j;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m27695w0(long j10, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l, C7880e c7880e) {
        C20966J c20966j = this.f68310f;
        if (c20966j.f68199a.f68177t0) {
            C20115a.m26656a("place is called on a deactivated node");
        }
        c20966j.f68202d = C20956E.d.LayingOut;
        this.f68294H = j10;
        this.f68297Q = f10;
        this.f68295L = interfaceC21233l;
        this.f68296M = c7880e;
        this.f68316i0 = false;
        C20956E c20956e = c20966j.f68199a;
        InterfaceC21021q0 interfaceC21021q0M27619a = C20964I.m27619a(c20956e);
        if (this.f68303Y || !this.f68300V) {
            this.f68305a0.f68343g = false;
            c20966j.m27625f(false);
            this.f68318j0 = interfaceC21233l;
            this.f68322l0 = j10;
            this.f68323m0 = f10;
            this.f68320k0 = c7880e;
            C20949A0 snapshotObserver = interfaceC21021q0M27619a.getSnapshotObserver();
            snapshotObserver.f68113a.m5563c(c20956e, snapshotObserver.f68118f, this.f68324n0);
        } else {
            AbstractC20995d0 abstractC20995d0M27620a = c20966j.m27620a();
            abstractC20995d0M27620a.m27725R1(C4296j.m6484d(j10, abstractC20995d0M27620a.f66674e), f10, interfaceC21233l, c7880e);
            m27694u0();
        }
        c20966j.f68202d = C20956E.d.Idle;
        if (c20966j.m27620a().f68225l && (c20966j.f68209k || c20966j.f68208j)) {
            requestLayout();
        }
        this.f68321l = true;
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: x */
    public final int mo27069x(int i10) {
        C20966J c20966j = this.f68310f;
        if (!C17183j2.m21554e(c20966j.f68199a)) {
            m27693p0();
            return c20966j.m27620a().mo27069x(i10);
        }
        C20976O c20976o = c20966j.f68215q;
        C19981l.m26522d(c20976o);
        return c20976o.mo27069x(i10);
    }

    @Override // p757m1.InterfaceC20506Z
    /* JADX INFO: renamed from: z */
    public final AbstractC20556y0 mo27057z(long j10) {
        C20956E.f fVar;
        C20966J c20966j = this.f68310f;
        C20956E c20956e = c20966j.f68199a;
        C20956E.f fVar2 = c20956e.f68158f0;
        C20956E.f fVar3 = C20956E.f.NotUsed;
        if (fVar2 == fVar3) {
            c20956e.m27598o();
        }
        if (C17183j2.m21554e(c20966j.f68199a)) {
            C20976O c20976o = c20966j.f68215q;
            C19981l.m26522d(c20976o);
            c20976o.f68269k = fVar3;
            c20976o.mo27057z(j10);
        }
        C20956E c20956e2 = c20966j.f68199a;
        C20956E c20956eM27563H = c20956e2.m27563H();
        if (c20956eM27563H != null) {
            if (this.f68326x != fVar3 && !c20956e2.f68162h0) {
                C20115a.m26657b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            C20966J c20966j2 = c20956eM27563H.f68165j0;
            int i10 = a.f68328a[c20966j2.f68202d.ordinal()];
            if (i10 == 1) {
                fVar = C20956E.f.InMeasureBlock;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + c20966j2.f68202d);
                }
                fVar = C20956E.f.InLayoutBlock;
            }
            this.f68326x = fVar;
        } else {
            this.f68326x = fVar3;
        }
        m27688B0(j10);
        return this;
    }
}
