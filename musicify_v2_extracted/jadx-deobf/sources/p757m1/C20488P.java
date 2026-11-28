package p757m1;

import ai.C8531h;
import android.view.ViewGroup;
import androidx.compose.p555ui.platform.C8833j;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import bi.C10083v;
import bi.C10085x;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p022B0.C0212c;
import p048C4.C0558f;
import p108F.C1176C;
import p108F.C1184K;
import p108F.C1185L;
import p108F.C1195W;
import p108F.C1219n;
import p151H0.C1852h;
import p195J3.C2495e;
import p253M0.AbstractC3574g;
import p253M0.C3581n;
import p253M0.InterfaceC3590w;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p361R4.C5017n;
import p363R6.C5033b;
import p741l1.C20115a;
import p786o1.C20956E;
import p786o1.C20964I;
import p786o1.C20966J;
import p786o1.C20973M0;
import p786o1.C20976O;
import p786o1.C20981T;
import p786o1.C20991b0;
import p786o1.InterfaceC21017o0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.AbstractC25634x;
import p984z0.C25505A;
import p984z0.C25512C0;
import p984z0.InterfaceC25515D0;
import p984z0.InterfaceC25521F0;
import p984z0.InterfaceC25582f1;
import p984z0.InterfaceC25592j;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20488P implements InterfaceC25592j {

    /* JADX INFO: renamed from: H */
    public int f66513H;

    /* JADX INFO: renamed from: L */
    public int f66514L;

    /* JADX INFO: renamed from: a */
    public final C20956E f66516a;

    /* JADX INFO: renamed from: b */
    public AbstractC25634x f66517b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20487O0 f66518c;

    /* JADX INFO: renamed from: d */
    public int f66519d;

    /* JADX INFO: renamed from: e */
    public int f66520e;

    /* JADX INFO: renamed from: f */
    public final C1184K<C20956E, b> f66521f = C1195W.m2076b();

    /* JADX INFO: renamed from: g */
    public final C1184K<Object, C20956E> f66522g = C1195W.m2076b();

    /* JADX INFO: renamed from: h */
    public final c f66523h = new c();

    /* JADX INFO: renamed from: j */
    public final a f66524j = new a();

    /* JADX INFO: renamed from: k */
    public final C1184K<Object, C20956E> f66525k = C1195W.m2076b();

    /* JADX INFO: renamed from: l */
    public final InterfaceC20487O0.a f66526l = new InterfaceC20487O0.a(0);

    /* JADX INFO: renamed from: x */
    public final C1184K<Object, C20483M0.b> f66527x = C1195W.m2076b();

    /* JADX INFO: renamed from: y */
    public final C0212c<Object> f66528y = new C0212c<>(0, new Object[16]);

    /* JADX INFO: renamed from: M */
    public final String f66515M = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: renamed from: m1.P$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC20485N0, InterfaceC20514d0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ c f66529a;

        public a() {
            this.f66529a = C20488P.this.f66523h;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: A1 */
        public final float mo6312A1(float f10) {
            return this.f66529a.getDensity() * f10;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: B */
        public final long mo6313B(float f10) {
            return this.f66529a.mo6313B(f10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: C */
        public final long mo6314C(long j10) {
            return this.f66529a.mo6314C(j10);
        }

        @Override // p757m1.InterfaceC20514d0
        /* JADX INFO: renamed from: G0 */
        public final InterfaceC20510b0 mo9770G0(int i10, int i11, Map<AbstractC20507a, Integer> map, InterfaceC21233l<? super AbstractC20556y0.a, Unit> interfaceC21233l) {
            return this.f66529a.mo9772e2(i10, i11, map, null, interfaceC21233l);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: H0 */
        public final float mo6315H0(long j10) {
            return this.f66529a.mo6315H0(j10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: K */
        public final float mo6316K(long j10) {
            return this.f66529a.mo6316K(j10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p757m1.InterfaceC20485N0
        /* JADX INFO: renamed from: S */
        public final List<InterfaceC20506Z> mo27036S(Object obj, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            C20488P c20488p = C20488P.this;
            C20956E c20956eM2072d = c20488p.f66522g.m2072d(obj);
            C20956E c20956e = c20488p.f66516a;
            if (c20956eM2072d != null && ((C0212c.a) c20956e.m27557B()).f735a.m410r((T) c20956eM2072d) < c20488p.f66519d) {
                return c20956eM2072d.m27609z();
            }
            C0212c<Object> c0212c = c20488p.f66528y;
            if (c0212c.f734c < c20488p.f66520e) {
                C20115a.m26656a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
            }
            C1184K<Object, C20956E> c1184k = c20488p.f66522g;
            C20956E c20956eM2072d2 = c1184k.m2072d(obj);
            int i10 = c0212c.f734c;
            int i11 = c20488p.f66520e;
            if (i10 == i11) {
                c0212c.m403e(obj);
            } else {
                Object[] objArr = c0212c.f732a;
                Object obj2 = objArr[i11];
                objArr[i11] = obj;
            }
            c20488p.f66520e++;
            C1184K<Object, C20956E> c1184k2 = c20488p.f66525k;
            boolean zM2069a = c1184k2.m2069a(obj);
            C1184K<Object, C20483M0.b> c1184k3 = c20488p.f66527x;
            if (zM2069a || c20956eM2072d2 != null) {
                if (!zM2069a && c20956eM2072d2 != null) {
                    c20488p.m27045k(((C0212c.a) c20956e.m27557B()).f735a.m410r((T) c20956eM2072d2), ((C0212c.a) c20956e.m27557B()).f735a.f734c);
                    c20488p.f66514L++;
                    c1184k.m2044k(obj);
                    c1184k2.m2046m(obj, c20956eM2072d2);
                    c1184k3.m2046m(obj, c20488p.m27041f(obj));
                    if (c20956e.mo27013b()) {
                        c20488p.m27043i();
                    }
                }
                C20956E c20956eM2072d3 = c1184k2.m2072d(obj);
                b bVarM2072d = c20956eM2072d3 != null ? c20488p.f66521f.m2072d(c20956eM2072d3) : null;
                if (bVarM2072d != null && bVarM2072d.f66534d) {
                    c20488p.m27048n(c20956eM2072d3, obj, false, interfaceC21237p);
                }
            } else {
                c20488p.m27046l(obj, interfaceC21237p, false);
                c1184k3.m2046m(obj, c20488p.m27041f(obj));
            }
            C20956E c20956eM2072d4 = c1184k2.m2072d(obj);
            if (c20956eM2072d4 == null) {
                return C10085x.f36819a;
            }
            List<C20981T> listM27689c0 = c20956eM2072d4.f68165j0.f68214p.m27689c0();
            int size = listM27689c0.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((C20981T) ((C0212c.a) listM27689c0).get(i12)).f68310f.f68200b = true;
            }
            return listM27689c0;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: U */
        public final long mo6317U(float f10) {
            return this.f66529a.mo6317U(f10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: U1 */
        public final long mo6318U1(long j10) {
            return this.f66529a.mo6318U1(j10);
        }

        @Override // p757m1.InterfaceC20514d0
        /* JADX INFO: renamed from: e2 */
        public final InterfaceC20510b0 mo9772e2(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l) {
            return this.f66529a.mo9772e2(i10, i11, map, cVar, interfaceC21233l);
        }

        @Override // p295O1.InterfaceC4289c
        public final float getDensity() {
            return this.f66529a.f66540b;
        }

        @Override // p757m1.InterfaceC20549v
        public final EnumC4300n getLayoutDirection() {
            return this.f66529a.f66539a;
        }

        @Override // p757m1.InterfaceC20549v
        /* JADX INFO: renamed from: k0 */
        public final boolean mo9773k0() {
            return this.f66529a.mo9773k0();
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: q1 */
        public final float mo6322q1(int i10) {
            return this.f66529a.mo6322q1(i10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: r1 */
        public final float mo6323r1(float f10) {
            return f10 / this.f66529a.getDensity();
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: x0 */
        public final int mo6324x0(float f10) {
            return this.f66529a.mo6324x0(f10);
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: y1 */
        public final float mo6325y1() {
            return this.f66529a.f66541c;
        }
    }

    /* JADX INFO: renamed from: m1.P$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Object f66531a;

        /* JADX INFO: renamed from: b */
        public InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> f66532b;

        /* JADX INFO: renamed from: c */
        public InterfaceC25582f1 f66533c;

        /* JADX INFO: renamed from: d */
        public boolean f66534d;

        /* JADX INFO: renamed from: e */
        public boolean f66535e;

        /* JADX INFO: renamed from: f */
        public InterfaceC25521F0 f66536f;

        /* JADX INFO: renamed from: g */
        public C25512C0 f66537g;

        /* JADX INFO: renamed from: h */
        public boolean f66538h;

        public b() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: m1.P$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c implements InterfaceC20485N0 {

        /* JADX INFO: renamed from: a */
        public EnumC4300n f66539a = EnumC4300n.Rtl;

        /* JADX INFO: renamed from: b */
        public float f66540b;

        /* JADX INFO: renamed from: c */
        public float f66541c;

        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p757m1.InterfaceC20485N0
        /* JADX INFO: renamed from: S */
        public final List<InterfaceC20506Z> mo27036S(Object obj, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            C20488P c20488p = C20488P.this;
            c20488p.m27043i();
            C20956E c20956e = c20488p.f66516a;
            C20956E.d dVar = c20956e.f68165j0.f68202d;
            C20956E.d dVar2 = C20956E.d.Measuring;
            if (dVar != dVar2 && dVar != C20956E.d.LayingOut && dVar != C20956E.d.LookaheadMeasuring && dVar != C20956E.d.LookaheadLayingOut) {
                C20115a.m26657b("subcompose can only be used inside the measure or layout blocks");
            }
            C1184K<Object, C20956E> c1184k = c20488p.f66522g;
            C20956E c20956eM2072d = c1184k.m2072d(obj);
            if (c20956eM2072d == null) {
                c20956eM2072d = c20488p.f66525k.m2044k(obj);
                if (c20956eM2072d != null) {
                    c20488p.f66521f.m2072d(c20956eM2072d);
                    if (c20488p.f66514L <= 0) {
                        C20115a.m26657b("Check failed.");
                    }
                    c20488p.f66514L--;
                } else {
                    c20956eM2072d = c20488p.m27049o(obj);
                    if (c20956eM2072d == null) {
                        int i10 = c20488p.f66519d;
                        C20956E c20956e2 = new C20956E(2);
                        c20956e.f68140T = true;
                        c20956e.m27568M(i10, c20956e2);
                        Unit unit = Unit.f64582a;
                        c20956e.f68140T = false;
                        c20956eM2072d = c20956e2;
                    }
                }
                c1184k.m2046m(obj, c20956eM2072d);
            }
            C20956E c20956e3 = c20956eM2072d;
            if (C10083v.m14449e0(c20488p.f66519d, c20956e.m27557B()) != c20956e3) {
                int iM410r = ((C0212c.a) c20956e.m27557B()).f735a.m410r((T) c20956e3);
                if (iM410r < c20488p.f66519d) {
                    C20115a.m26656a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
                }
                int i11 = c20488p.f66519d;
                if (i11 != iM410r) {
                    c20488p.m27045k(iM410r, i11);
                }
            }
            c20488p.f66519d++;
            c20488p.m27048n(c20956e3, obj, false, interfaceC21237p);
            return (dVar == dVar2 || dVar == C20956E.d.LayingOut) ? c20956e3.m27609z() : c20956e3.m27608y();
        }

        @Override // p757m1.InterfaceC20514d0
        /* JADX INFO: renamed from: e2 */
        public final InterfaceC20510b0 mo9772e2(int i10, int i11, Map map, ViewTreeObserverOnGlobalLayoutListenerC8824a.a.c cVar, InterfaceC21233l interfaceC21233l) {
            if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
                C20115a.m26657b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new C20490Q(i10, i11, map, cVar, this, C20488P.this, interfaceC21233l);
        }

        @Override // p295O1.InterfaceC4289c
        public final float getDensity() {
            return this.f66540b;
        }

        @Override // p757m1.InterfaceC20549v
        public final EnumC4300n getLayoutDirection() {
            return this.f66539a;
        }

        @Override // p757m1.InterfaceC20549v
        /* JADX INFO: renamed from: k0 */
        public final boolean mo9773k0() {
            C20956E.d dVar = C20488P.this.f66516a.f68165j0.f68202d;
            return dVar == C20956E.d.LookaheadLayingOut || dVar == C20956E.d.LookaheadMeasuring;
        }

        @Override // p295O1.InterfaceC4289c
        /* JADX INFO: renamed from: y1 */
        public final float mo6325y1() {
            return this.f66541c;
        }
    }

    /* JADX INFO: renamed from: m1.P$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements C20483M0.b {

        /* JADX INFO: renamed from: a */
        public final C1176C f66543a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f66545c;

        public e(Object obj) {
            this.f66545c = obj;
            int[] iArr = C1219n.f3659a;
            this.f66543a = new C1176C((Object) null);
        }

        @Override // p757m1.C20483M0.b
        /* JADX INFO: renamed from: a */
        public final long mo27032a(int i10) {
            C20956E c20956eM2072d = C20488P.this.f66525k.m2072d(this.f66545c);
            if (c20956eM2072d == null || !c20956eM2072d.mo27013b()) {
                return 0L;
            }
            int i11 = ((C0212c.a) c20956eM2072d.m27556A()).f735a.f734c;
            if (i10 < 0 || i10 >= i11) {
                C20115a.m26659d("Index (" + i10 + ") is out of bound of [0, " + i11 + ')');
            }
            if (!this.f66543a.m2120a(i10)) {
                return 0L;
            }
            int i12 = ((C20956E) ((C0212c.a) c20956eM2072d.m27556A()).get(i10)).f68165j0.f68214p.f66670a;
            return (((long) ((C20956E) ((C0212c.a) c20956eM2072d.m27556A()).get(i10)).f68165j0.f68214p.f66671b) & 4294967295L) | (((long) i12) << 32);
        }

        @Override // p757m1.C20483M0.b
        /* JADX INFO: renamed from: b */
        public final int mo27033b() {
            C20956E c20956eM2072d = C20488P.this.f66525k.m2072d(this.f66545c);
            if (c20956eM2072d != null) {
                return ((C0212c.a) c20956eM2072d.m27556A()).f735a.f734c;
            }
            return 0;
        }

        @Override // p757m1.C20483M0.b
        /* JADX INFO: renamed from: c */
        public final void mo27034c(C5017n c5017n) {
            C20991b0 c20991b0;
            InterfaceC4280i.c cVar;
            C20956E c20956eM2072d = C20488P.this.f66525k.m2072d(this.f66545c);
            if (c20956eM2072d == null || (c20991b0 = c20956eM2072d.f68163i0) == null || (cVar = c20991b0.f68354f) == null) {
                return;
            }
            C5033b.m7335k(cVar, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", c5017n);
        }

        @Override // p757m1.C20483M0.b
        /* JADX INFO: renamed from: d */
        public final void mo27035d(int i10, long j10) {
            C20488P c20488p = C20488P.this;
            C20956E c20956eM2072d = c20488p.f66525k.m2072d(this.f66545c);
            if (c20956eM2072d == null || !c20956eM2072d.mo27013b()) {
                return;
            }
            int i11 = ((C0212c.a) c20956eM2072d.m27556A()).f735a.f734c;
            if (i10 < 0 || i10 >= i11) {
                C20115a.m26659d("Index (" + i10 + ") is out of bound of [0, " + i11 + ')');
            }
            if (c20956eM2072d.mo27015h()) {
                C20115a.m26656a("Pre-measure called on node that is not placed");
            }
            C20956E c20956e = c20488p.f66516a;
            c20956e.f68140T = true;
            ((ViewTreeObserverOnGlobalLayoutListenerC8824a) C20964I.m27619a(c20956eM2072d)).m11486y((C20956E) ((C0212c.a) c20956eM2072d.m27556A()).get(i10), j10);
            Unit unit = Unit.f64582a;
            c20956e.f68140T = false;
            this.f66543a.m2003b(i10);
        }

        @Override // p757m1.C20483M0.b
        public final void dispose() {
            C20488P.m27038b(C20488P.this, this.f66545c);
        }
    }

    public C20488P(C20956E c20956e, InterfaceC20487O0 interfaceC20487O0) {
        this.f66516a = c20956e;
        this.f66518c = interfaceC20487O0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: b */
    public static final void m27038b(C20488P c20488p, Object obj) {
        c20488p.m27043i();
        C20956E c20956eM2044k = c20488p.f66525k.m2044k(obj);
        C20956E c20956e = c20488p.f66516a;
        if (c20956eM2044k != null) {
            if (c20488p.f66514L <= 0) {
                C20115a.m26657b("No pre-composed items to dispose");
            }
            int iM410r = ((C0212c.a) c20956e.m27557B()).f735a.m410r((T) c20956eM2044k);
            if (iM410r < ((C0212c.a) c20956e.m27557B()).f735a.f734c - c20488p.f66514L) {
                C20115a.m26657b("Item is not in pre-composed item range");
            }
            c20488p.f66513H++;
            c20488p.f66514L--;
            b bVarM2072d = c20488p.f66521f.m2072d(c20956eM2044k);
            if (bVarM2072d != null) {
                m27039d(bVarM2072d);
            }
            int i10 = (((C0212c.a) c20956e.m27557B()).f735a.f734c - c20488p.f66514L) - c20488p.f66513H;
            c20488p.m27045k(iM410r, i10);
            c20488p.m27042h(i10);
        }
        if (c20488p.f66528y.m409q(obj)) {
            C20956E.m27553g0(c20956e, true, 6);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m27039d(b bVar) {
        InterfaceC25521F0 interfaceC25521F0 = bVar.f66536f;
        if (interfaceC25521F0 != null) {
            interfaceC25521F0.cancel();
            bVar.f66536f = null;
            InterfaceC25582f1 interfaceC25582f1 = bVar.f66533c;
            if (interfaceC25582f1 != null) {
                interfaceC25582f1.dispose();
            }
            bVar.f66533c = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e A[LOOP:0: B:5:0x0014->B:17:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[EDGE_INSN: B:21:0x0050->B:18:0x0050 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004e], SYNTHETIC] */
    @Override // p984z0.InterfaceC25592j
    /* JADX INFO: renamed from: a */
    public final void mo7157a() {
        InterfaceC25582f1 interfaceC25582f1;
        C20956E c20956e = this.f66516a;
        c20956e.f68140T = true;
        C1184K<C20956E, b> c1184k = this.f66521f;
        Object[] objArr = c1184k.f3559c;
        long[] jArr = c1184k.f3557a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && (interfaceC25582f1 = ((b) objArr[(i10 << 3) + i12]).f66533c) != null) {
                            interfaceC25582f1.dispose();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        c20956e.m27581a0();
        Unit unit = Unit.f64582a;
        c20956e.f68140T = false;
        c1184k.m2040g();
        this.f66522g.m2040g();
        this.f66514L = 0;
        this.f66513H = 0;
        this.f66525k.m2040g();
        m27043i();
    }

    /* JADX INFO: renamed from: c */
    public final void m27040c(b bVar, boolean z10) {
        InterfaceC25521F0 interfaceC25521F0 = bVar.f66536f;
        if (interfaceC25521F0 != null) {
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                C20956E c20956e = this.f66516a;
                c20956e.f68140T = true;
                if (z10) {
                    while (!interfaceC25521F0.mo31683a()) {
                        try {
                            interfaceC25521F0.mo31684b(new C0004e(7));
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                interfaceC25521F0.apply();
                bVar.f66536f = null;
                Unit unit = Unit.f64582a;
                c20956e.f68140T = false;
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            } catch (Throwable th3) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th3;
            }
        }
    }

    @Override // p984z0.InterfaceC25592j
    /* JADX INFO: renamed from: e */
    public final void mo7158e() {
        m27044j(true);
    }

    /* JADX INFO: renamed from: f */
    public final C20483M0.b m27041f(Object obj) {
        return !this.f66516a.mo27013b() ? new d() : new e(obj);
    }

    @Override // p984z0.InterfaceC25592j
    /* JADX INFO: renamed from: g */
    public final void mo7159g() {
        m27044j(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public final void m27042h(int i10) {
        boolean z10;
        boolean z11;
        this.f66513H = 0;
        List<C20956E> listM27557B = this.f66516a.m27557B();
        C0212c.a aVar = (C0212c.a) listM27557B;
        int i11 = (aVar.f735a.f734c - this.f66514L) - 1;
        if (i10 <= i11) {
            this.f66526l.clear();
            if (i10 <= i11) {
                int i12 = i10;
                while (true) {
                    b bVarM2072d = this.f66521f.m2072d((C20956E) aVar.get(i12));
                    C19981l.m26522d(bVarM2072d);
                    this.f66526l.f66512a.m2032b(bVarM2072d.f66531a);
                    if (i12 == i11) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f66518c.mo9766a(this.f66526l);
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            z10 = false;
            while (i11 >= i10) {
                try {
                    C20956E c20956e = (C20956E) ((C0212c.a) listM27557B).get(i11);
                    b bVarM2072d2 = this.f66521f.m2072d(c20956e);
                    C19981l.m26522d(bVarM2072d2);
                    b bVar = bVarM2072d2;
                    Object obj = bVar.f66531a;
                    if (this.f66526l.f66512a.m2068a(obj)) {
                        this.f66513H++;
                        if (((Boolean) bVar.f66537g.getValue()).booleanValue()) {
                            C20966J c20966j = c20956e.f68165j0;
                            C20981T c20981t = c20966j.f68214p;
                            C20956E.f fVar = C20956E.f.NotUsed;
                            c20981t.f68326x = fVar;
                            C20976O c20976o = c20966j.f68215q;
                            if (c20976o != null) {
                                c20976o.f68269k = fVar;
                            }
                            m27047m(bVar, false);
                            if (bVar.f66538h) {
                                z10 = true;
                            }
                        }
                    } else {
                        C20956E c20956e2 = this.f66516a;
                        c20956e2.f68140T = true;
                        this.f66521f.m2044k(c20956e);
                        InterfaceC25582f1 interfaceC25582f1 = bVar.f66533c;
                        if (interfaceC25582f1 != null) {
                            interfaceC25582f1.dispose();
                        }
                        this.f66516a.m27582b0(i11, 1);
                        Unit unit = Unit.f64582a;
                        c20956e2.f68140T = false;
                    }
                    this.f66522g.m2044k(obj);
                    i11--;
                } catch (Throwable th2) {
                    AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                    throw th2;
                }
            }
            Unit unit2 = Unit.f64582a;
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
        } else {
            z10 = false;
        }
        if (z10) {
            synchronized (C3581n.f12048c) {
                C1185L<InterfaceC3590w> c1185l = C3581n.f12055j.f12008h;
                z11 = c1185l != null && c1185l.m2082c();
            }
            if (z11) {
                C3581n.m5528a();
            }
        }
        m27043i();
    }

    /* JADX INFO: renamed from: i */
    public final void m27043i() {
        int i10 = ((C0212c.a) this.f66516a.m27557B()).f735a.f734c;
        C1184K<C20956E, b> c1184k = this.f66521f;
        if (c1184k.f3561e != i10) {
            C20115a.m26656a("Inconsistency between the count of nodes tracked by the state (" + c1184k.f3561e + ") and the children count on the SubcomposeLayout (" + i10 + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i10 - this.f66513H) - this.f66514L < 0) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Incorrect state. Total children ", ". Reusable children ");
            sbM3981c.append(this.f66513H);
            sbM3981c.append(". Precomposed children ");
            sbM3981c.append(this.f66514L);
            C20115a.m26656a(sbM3981c.toString());
        }
        C1184K<Object, C20956E> c1184k2 = this.f66525k;
        if (c1184k2.f3561e == this.f66514L) {
            return;
        }
        C20115a.m26656a("Incorrect state. Precomposed children " + this.f66514L + ". Map size " + c1184k2.f3561e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final void m27044j(boolean z10) {
        this.f66514L = 0;
        this.f66525k.m2040g();
        List<C20956E> listM27557B = this.f66516a.m27557B();
        int i10 = ((C0212c.a) listM27557B).f735a.f734c;
        if (this.f66513H != i10) {
            this.f66513H = i10;
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            for (int i11 = 0; i11 < i10; i11++) {
                try {
                    C20956E c20956e = (C20956E) ((C0212c.a) listM27557B).get(i11);
                    b bVarM2072d = this.f66521f.m2072d(c20956e);
                    if (bVarM2072d != null && ((Boolean) bVarM2072d.f66537g.getValue()).booleanValue()) {
                        C20966J c20966j = c20956e.f68165j0;
                        C20981T c20981t = c20966j.f68214p;
                        C20956E.f fVar = C20956E.f.NotUsed;
                        c20981t.f68326x = fVar;
                        C20976O c20976o = c20966j.f68215q;
                        if (c20976o != null) {
                            c20976o.f68269k = fVar;
                        }
                        m27047m(bVarM2072d, z10);
                        bVarM2072d.f66531a = C20479K0.f66493a;
                    }
                } catch (Throwable th2) {
                    AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                    throw th2;
                }
            }
            Unit unit = Unit.f64582a;
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            this.f66522g.m2040g();
        }
        m27043i();
    }

    /* JADX INFO: renamed from: k */
    public final void m27045k(int i10, int i11) {
        C20956E c20956e = this.f66516a;
        c20956e.f68140T = true;
        c20956e.m27576U(i10, i11, 1);
        Unit unit = Unit.f64582a;
        c20956e.f68140T = false;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: l */
    public final void m27046l(Object obj, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, boolean z10) {
        C20956E c20956e = this.f66516a;
        if (c20956e.mo27013b()) {
            m27043i();
            if (this.f66522g.m2070b(obj)) {
                return;
            }
            this.f66527x.m2044k(obj);
            C1184K<Object, C20956E> c1184k = this.f66525k;
            Object objM2072d = c1184k.m2072d(obj);
            if (objM2072d == null) {
                objM2072d = m27049o(obj);
                if (objM2072d != null) {
                    m27045k(((C0212c.a) c20956e.m27557B()).f735a.m410r((T) objM2072d), ((C0212c.a) c20956e.m27557B()).f735a.f734c);
                    this.f66514L++;
                } else {
                    int i10 = ((C0212c.a) c20956e.m27557B()).f735a.f734c;
                    C20956E c20956e2 = new C20956E(2);
                    c20956e.f68140T = true;
                    c20956e.m27568M(i10, c20956e2);
                    Unit unit = Unit.f64582a;
                    c20956e.f68140T = false;
                    this.f66514L++;
                    objM2072d = c20956e2;
                }
                c1184k.m2046m(obj, objM2072d);
            }
            m27048n((C20956E) objM2072d, obj, z10, interfaceC21237p);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m27047m(b bVar, boolean z10) {
        InterfaceC25582f1 interfaceC25582f1;
        if (z10 || !bVar.f66538h) {
            bVar.f66537g = C0558f.m1093h(Boolean.FALSE);
        } else {
            bVar.f66537g.setValue(Boolean.FALSE);
        }
        if (bVar.f66536f != null) {
            m27039d(bVar);
            return;
        }
        if (z10) {
            InterfaceC25582f1 interfaceC25582f2 = bVar.f66533c;
            if (interfaceC25582f2 != null) {
                interfaceC25582f2.mo31673w();
                return;
            }
            return;
        }
        InterfaceC21017o0 outOfFrameExecutor = C20964I.m27619a(this.f66516a).getOutOfFrameExecutor();
        if (outOfFrameExecutor != null) {
            outOfFrameExecutor.mo11476d(new C20495T(bVar));
        } else {
            if (bVar.f66538h || (interfaceC25582f1 = bVar.f66533c) == null) {
                return;
            }
            interfaceC25582f1.mo31673w();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m27048n(C20956E c20956e, Object obj, boolean z10, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        C25505A c25505a;
        C20956E c20956e2 = this.f66516a;
        C1184K<C20956E, b> c1184k = this.f66521f;
        b bVarM2072d = c1184k.m2072d(c20956e);
        if (bVarM2072d == null) {
            C1852h c1852h = C20525j.f66627a;
            bVarM2072d = new b();
            bVarM2072d.f66531a = obj;
            bVarM2072d.f66532b = c1852h;
            bVarM2072d.f66533c = null;
            bVarM2072d.f66537g = C0558f.m1093h(Boolean.TRUE);
            c1184k.m2046m(c20956e, bVarM2072d);
        }
        b bVar = bVarM2072d;
        boolean z11 = bVar.f66532b != interfaceC21237p;
        if (bVar.f66536f != null) {
            if (z11) {
                m27039d(bVar);
            } else if (z10) {
                return;
            } else {
                m27040c(bVar, true);
            }
        }
        InterfaceC25582f1 interfaceC25582f1 = bVar.f66533c;
        boolean zMo31674x = interfaceC25582f1 != null ? interfaceC25582f1.mo31674x() : true;
        if (z11 || zMo31674x || bVar.f66534d) {
            bVar.f66532b = interfaceC21237p;
            if (bVar.f66536f != null) {
                C20115a.m26656a("new subcompose call while paused composition is still active");
            }
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                c20956e2.f68140T = true;
                InterfaceC25582f1 interfaceC25582f2 = bVar.f66533c;
                AbstractC25634x abstractC25634x = this.f66517b;
                if (abstractC25634x == null) {
                    C20115a.m26658c("parent composition reference not set");
                    throw new C8531h();
                }
                if (interfaceC25582f2 == null || interfaceC25582f2.mo31655e()) {
                    if (z10) {
                        ViewGroup.LayoutParams layoutParams = C8833j.f30614a;
                        c25505a = new C25505A(abstractC25634x, new C20973M0(c20956e));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = C8833j.f30614a;
                        c25505a = new C25505A(abstractC25634x, new C20973M0(c20956e));
                    }
                    interfaceC25582f2 = c25505a;
                }
                bVar.f66533c = interfaceC25582f2;
                InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> c1852h2 = bVar.f66532b;
                if (C20964I.m27619a(c20956e2).getOutOfFrameExecutor() != null) {
                    bVar.f66538h = false;
                } else {
                    bVar.f66538h = true;
                    c1852h2 = new C1852h(1524156494, new C20501W(bVar, c1852h2), true);
                }
                if (z10) {
                    if (bVar.f66535e) {
                        bVar.f66536f = ((InterfaceC25515D0) interfaceC25582f2).mo31661k(c1852h2);
                    } else {
                        bVar.f66536f = ((InterfaceC25515D0) interfaceC25582f2).mo31666p(c1852h2);
                    }
                } else if (bVar.f66535e) {
                    interfaceC25582f2.mo31653b(c1852h2);
                } else {
                    interfaceC25582f2.mo11528c(c1852h2);
                }
                bVar.f66535e = false;
                Unit unit = Unit.f64582a;
                c20956e2.f68140T = false;
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                bVar.f66534d = false;
            } catch (Throwable th2) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final C20956E m27049o(Object obj) {
        C1184K<C20956E, b> c1184k;
        int i10;
        if (this.f66513H == 0) {
            return null;
        }
        C0212c.a aVar = (C0212c.a) this.f66516a.m27557B();
        int i11 = aVar.f735a.f734c - this.f66514L;
        int i12 = i11 - this.f66513H;
        int i13 = i11 - 1;
        int i14 = i13;
        while (true) {
            c1184k = this.f66521f;
            if (i14 < i12) {
                i10 = -1;
                break;
            }
            b bVarM2072d = c1184k.m2072d((C20956E) aVar.get(i14));
            C19981l.m26522d(bVarM2072d);
            if (C19981l.m26521c(bVarM2072d.f66531a, obj)) {
                i10 = i14;
                break;
            }
            i14--;
        }
        if (i10 == -1) {
            while (true) {
                if (i13 < i12) {
                    i14 = i13;
                    break;
                }
                b bVarM2072d2 = c1184k.m2072d((C20956E) aVar.get(i13));
                C19981l.m26522d(bVarM2072d2);
                b bVar = bVarM2072d2;
                Object obj2 = bVar.f66531a;
                if (obj2 == C20479K0.f66493a || this.f66518c.mo9767b(obj, obj2)) {
                    bVar.f66531a = obj;
                    i14 = i13;
                    i10 = i14;
                    break;
                }
                i13--;
            }
        }
        if (i10 == -1) {
            return null;
        }
        if (i14 != i12) {
            m27045k(i14, i12);
        }
        this.f66513H--;
        C20956E c20956e = (C20956E) aVar.get(i12);
        b bVarM2072d3 = c1184k.m2072d(c20956e);
        C19981l.m26522d(bVarM2072d3);
        b bVar2 = bVarM2072d3;
        bVar2.f66537g = C0558f.m1093h(Boolean.TRUE);
        bVar2.f66535e = true;
        bVar2.f66534d = true;
        return c20956e;
    }

    /* JADX INFO: renamed from: m1.P$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements C20483M0.b {
        @Override // p757m1.C20483M0.b
        public final void dispose() {
        }
    }
}
