package p252m1;

import C4.f;
import F.C;
import F.C1106n;
import F.K;
import F.L;
import F.W;
import H0.h;
import J3.C1334e;
import M0.g;
import M0.w;
import O0.i;
import O1.n;
import android.view.ViewGroup;
import androidx.compose.ui.platform.j;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p042bi.v;
import p042bi.x;
import p291o1.C5554b0;
import p291o1.E;
import p291o1.I;
import p291o1.InterfaceC5580o0;
import p291o1.J;
import p291o1.M0;
import p291o1.O;
import p291o1.T;
import p308oi.l;
import p308oi.p;
import p506z0.A;
import p506z0.AbstractC7007x;
import p506z0.C0;
import p506z0.D0;
import p506z0.F0;
import p506z0.InterfaceC6970f1;
import p506z0.InterfaceC6980j;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC6980j {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f64863H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f64864L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f64866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC7007x f64867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O0 f64868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64870e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final K<E, b> f64871f = W.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K<Object, E> f64872g = W.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f64873h = new c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f64874j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final K<Object, E> f64875k = W.b();
    public final O0.a l = new O0.a(0);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final K<Object, M0.b> f64876x = W.b();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final B0.c<Object> f64877y = new B0.c<>(0, new Object[16]);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final String f64865M = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements N0, InterfaceC5440d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f64878a;

        public a() {
            this.f64878a = P.this.f64873h;
        }

        @Override // O1.c
        public final float A1(float f10) {
            return this.f64878a.getDensity() * f10;
        }

        @Override // O1.c
        public final long B(float f10) {
            return this.f64878a.B(f10);
        }

        @Override // O1.c
        public final long C(long j10) {
            return this.f64878a.C(j10);
        }

        @Override // p252m1.InterfaceC5440d0
        public final InterfaceC5436b0 G0(int i10, int i11, Map<AbstractC5433a, Integer> map, l<? super y0.a, Unit> lVar) {
            return this.f64878a.e2(i10, i11, map, null, lVar);
        }

        @Override // O1.c
        public final float H0(long j10) {
            return this.f64878a.H0(j10);
        }

        @Override // O1.c
        public final float K(long j10) {
            return this.f64878a.K(j10);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p252m1.N0
        public final List<Z> S(Object obj, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            P p8 = P.this;
            E eD = p8.f64872g.d(obj);
            E e10 = p8.f64866a;
            if (eD != null && ((B0.c.a) e10.B()).f758a.r((T) eD) < p8.f64869d) {
                return eD.z();
            }
            B0.c<Object> cVar = p8.f64877y;
            if (cVar.f757c < p8.f64870e) {
                p234l1.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
            }
            K<Object, E> k10 = p8.f64872g;
            E eD2 = k10.d(obj);
            int i10 = cVar.f757c;
            int i11 = p8.f64870e;
            if (i10 == i11) {
                cVar.e(obj);
            } else {
                Object[] objArr = cVar.f755a;
                Object obj2 = objArr[i11];
                objArr[i11] = obj;
            }
            p8.f64870e++;
            K<Object, E> k11 = p8.f64875k;
            boolean zA = k11.a(obj);
            K<Object, M0.b> k12 = p8.f64876x;
            if (zA || eD2 != null) {
                if (!zA && eD2 != null) {
                    p8.k(((B0.c.a) e10.B()).f758a.r((T) eD2), ((B0.c.a) e10.B()).f758a.f757c);
                    p8.f64864L++;
                    k10.k(obj);
                    k11.m(obj, eD2);
                    k12.m(obj, p8.f(obj));
                    if (e10.b()) {
                        p8.i();
                    }
                }
                E eD3 = k11.d(obj);
                b bVarD = eD3 != null ? p8.f64871f.d(eD3) : null;
                if (bVarD != null && bVarD.f64883d) {
                    p8.n(eD3, obj, false, pVar);
                }
            } else {
                p8.l(obj, pVar, false);
                k12.m(obj, p8.f(obj));
            }
            E eD4 = k11.d(obj);
            if (eD4 == null) {
                return x.f36258a;
            }
            List<T> listC0 = eD4.f66496j0.f66543p.c0();
            int size = listC0.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((T) ((B0.c.a) listC0).get(i12)).f66637f.f66530b = true;
            }
            return listC0;
        }

        @Override // O1.c
        public final long U(float f10) {
            return this.f64878a.U(f10);
        }

        @Override // O1.c
        public final long U1(long j10) {
            return this.f64878a.U1(j10);
        }

        @Override // p252m1.InterfaceC5440d0
        public final InterfaceC5436b0 e2(int i10, int i11, Map map, androidx.compose.ui.platform.a.C0347a.c cVar, l lVar) {
            return this.f64878a.e2(i10, i11, map, cVar, lVar);
        }

        @Override // O1.c
        public final float getDensity() {
            return this.f64878a.f64889b;
        }

        @Override // p252m1.InterfaceC5474v
        public final n getLayoutDirection() {
            return this.f64878a.f64888a;
        }

        @Override // p252m1.InterfaceC5474v
        public final boolean k0() {
            return this.f64878a.k0();
        }

        @Override // O1.c
        public final float q1(int i10) {
            return this.f64878a.q1(i10);
        }

        @Override // O1.c
        public final float r1(float f10) {
            return f10 / this.f64878a.getDensity();
        }

        @Override // O1.c
        public final int x0(float f10) {
            return this.f64878a.x0(f10);
        }

        @Override // O1.c
        public final float y1() {
            return this.f64878a.f64890c;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f64880a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p<? super InterfaceC6988n, ? super Integer, Unit> f64881b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public InterfaceC6970f1 f64882c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f64883d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f64884e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public F0 f64885f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public C0 f64886g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f64887h;

        public b() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements N0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f64888a = n.Rtl;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f64889b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f64890c;

        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p252m1.N0
        public final List<Z> S(Object obj, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            P p8 = P.this;
            p8.i();
            E e10 = p8.f64866a;
            E.d dVar = e10.f66496j0.f66532d;
            E.d dVar2 = E.d.Measuring;
            if (dVar != dVar2 && dVar != E.d.LayingOut && dVar != E.d.LookaheadMeasuring && dVar != E.d.LookaheadLayingOut) {
                p234l1.a.b("subcompose can only be used inside the measure or layout blocks");
            }
            K<Object, E> k10 = p8.f64872g;
            E eD = k10.d(obj);
            if (eD == null) {
                eD = p8.f64875k.k(obj);
                if (eD != null) {
                    p8.f64871f.d(eD);
                    if (p8.f64864L <= 0) {
                        p234l1.a.b("Check failed.");
                    }
                    p8.f64864L--;
                } else {
                    eD = p8.o(obj);
                    if (eD == null) {
                        int i10 = p8.f64869d;
                        E e11 = new E(2);
                        e10.f66471T = true;
                        e10.M(i10, e11);
                        Unit unit = Unit.f62964a;
                        e10.f66471T = false;
                        eD = e11;
                    }
                }
                k10.m(obj, eD);
            }
            E e12 = eD;
            if (v.e0(p8.f64869d, e10.B()) != e12) {
                int iR = ((B0.c.a) e10.B()).f758a.r((T) e12);
                if (iR < p8.f64869d) {
                    p234l1.a.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
                }
                int i11 = p8.f64869d;
                if (i11 != iR) {
                    p8.k(iR, i11);
                }
            }
            p8.f64869d++;
            p8.n(e12, obj, false, pVar);
            return (dVar == dVar2 || dVar == E.d.LayingOut) ? e12.z() : e12.y();
        }

        @Override // p252m1.InterfaceC5440d0
        public final InterfaceC5436b0 e2(int i10, int i11, Map map, androidx.compose.ui.platform.a.C0347a.c cVar, l lVar) {
            if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
                p234l1.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new Q(i10, i11, map, cVar, this, P.this, lVar);
        }

        @Override // O1.c
        public final float getDensity() {
            return this.f64889b;
        }

        @Override // p252m1.InterfaceC5474v
        public final n getLayoutDirection() {
            return this.f64888a;
        }

        @Override // p252m1.InterfaceC5474v
        public final boolean k0() {
            E.d dVar = P.this.f64866a.f66496j0.f66532d;
            return dVar == E.d.LookaheadLayingOut || dVar == E.d.LookaheadMeasuring;
        }

        @Override // O1.c
        public final float y1() {
            return this.f64890c;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements M0.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C f64892a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Object f64894c;

        public e(Object obj) {
            this.f64894c = obj;
            int[] iArr = C1106n.f3649a;
            this.f64892a = new C((Object) null);
        }

        @Override // m1.M0.b
        public final long a(int i10) {
            E eD = P.this.f64875k.d(this.f64894c);
            if (eD == null || !eD.b()) {
                return 0L;
            }
            int i11 = ((B0.c.a) eD.A()).f758a.f757c;
            if (i10 < 0 || i10 >= i11) {
                p234l1.a.d("Index (" + i10 + ") is out of bound of [0, " + i11 + ')');
            }
            if (!this.f64892a.a(i10)) {
                return 0L;
            }
            int i12 = ((E) ((B0.c.a) eD.A()).get(i10)).f66496j0.f66543p.f65019a;
            return (((long) ((E) ((B0.c.a) eD.A()).get(i10)).f66496j0.f66543p.f65020b) & 4294967295L) | (((long) i12) << 32);
        }

        @Override // m1.M0.b
        public final int b() {
            E eD = P.this.f64875k.d(this.f64894c);
            if (eD != null) {
                return ((B0.c.a) eD.A()).f758a.f757c;
            }
            return 0;
        }

        @Override // m1.M0.b
        public final void c(R4.n nVar) {
            C5554b0 c5554b0;
            i.c cVar;
            E eD = P.this.f64875k.d(this.f64894c);
            if (eD == null || (c5554b0 = eD.f66494i0) == null || (cVar = c5554b0.f66680f) == null) {
                return;
            }
            R6.b.k(cVar, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", nVar);
        }

        @Override // m1.M0.b
        public final void d(int i10, long j10) {
            P p8 = P.this;
            E eD = p8.f64875k.d(this.f64894c);
            if (eD == null || !eD.b()) {
                return;
            }
            int i11 = ((B0.c.a) eD.A()).f758a.f757c;
            if (i10 < 0 || i10 >= i11) {
                p234l1.a.d("Index (" + i10 + ") is out of bound of [0, " + i11 + ')');
            }
            if (eD.h()) {
                p234l1.a.a("Pre-measure called on node that is not placed");
            }
            E e10 = p8.f64866a;
            e10.f66471T = true;
            ((androidx.compose.ui.platform.a) I.a(eD)).y((E) ((B0.c.a) eD.A()).get(i10), j10);
            Unit unit = Unit.f62964a;
            e10.f66471T = false;
            this.f64892a.b(i10);
        }

        @Override // m1.M0.b
        public final void dispose() {
            P.b(P.this, this.f64894c);
        }
    }

    public P(E e10, O0 o10) {
        this.f64866a = e10;
        this.f64868c = o10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static final void b(P p8, Object obj) {
        p8.i();
        E eK = p8.f64875k.k(obj);
        E e10 = p8.f64866a;
        if (eK != null) {
            if (p8.f64864L <= 0) {
                p234l1.a.b("No pre-composed items to dispose");
            }
            int iR = ((B0.c.a) e10.B()).f758a.r((T) eK);
            if (iR < ((B0.c.a) e10.B()).f758a.f757c - p8.f64864L) {
                p234l1.a.b("Item is not in pre-composed item range");
            }
            p8.f64863H++;
            p8.f64864L--;
            b bVarD = p8.f64871f.d(eK);
            if (bVarD != null) {
                d(bVarD);
            }
            int i10 = (((B0.c.a) e10.B()).f758a.f757c - p8.f64864L) - p8.f64863H;
            p8.k(iR, i10);
            p8.h(i10);
        }
        if (p8.f64877y.q(obj)) {
            E.g0(e10, true, 6);
        }
    }

    public static void d(b bVar) {
        F0 f10 = bVar.f64885f;
        if (f10 != null) {
            f10.cancel();
            bVar.f64885f = null;
            InterfaceC6970f1 interfaceC6970f1 = bVar.f64882c;
            if (interfaceC6970f1 != null) {
                interfaceC6970f1.dispose();
            }
            bVar.f64882c = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004e A[LOOP:0: B:5:0x0014->B:17:0x004e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0050 A[EDGE_INSN: B:21:0x0050->B:18:0x0050 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004e], SYNTHETIC] */
    @Override // p506z0.InterfaceC6980j
    public final void a() {
        InterfaceC6970f1 interfaceC6970f1;
        E e10 = this.f64866a;
        e10.f66471T = true;
        K<E, b> k10 = this.f64871f;
        Object[] objArr = k10.f3549c;
        long[] jArr = k10.f3547a;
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
                        if ((255 & j10) < 128 && (interfaceC6970f1 = ((b) objArr[(i10 << 3) + i12]).f64882c) != null) {
                            interfaceC6970f1.dispose();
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
        e10.a0();
        Unit unit = Unit.f62964a;
        e10.f66471T = false;
        k10.g();
        this.f64872g.g();
        this.f64864L = 0;
        this.f64863H = 0;
        this.f64875k.g();
        i();
    }

    public final void c(b bVar, boolean z10) {
        F0 f10 = bVar.f64885f;
        if (f10 != null) {
            g gVarA = g.a.a();
            l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            g gVarB = g.a.b(gVarA);
            try {
                E e10 = this.f64866a;
                e10.f66471T = true;
                if (z10) {
                    while (!f10.a()) {
                        try {
                            f10.b(new A.e(7));
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                f10.apply();
                bVar.f64885f = null;
                Unit unit = Unit.f62964a;
                e10.f66471T = false;
                g.a.d(gVarA, gVarB, lVarE);
            } catch (Throwable th3) {
                g.a.d(gVarA, gVarB, lVarE);
                throw th3;
            }
        }
    }

    @Override // p506z0.InterfaceC6980j
    public final void e() {
        j(true);
    }

    public final M0.b f(Object obj) {
        return !this.f64866a.b() ? new d() : new e(obj);
    }

    @Override // p506z0.InterfaceC6980j
    public final void g() {
        j(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h(int i10) {
        boolean z10;
        boolean z11;
        this.f64863H = 0;
        List<E> listB = this.f64866a.B();
        B0.c.a aVar = (B0.c.a) listB;
        int i11 = (aVar.f758a.f757c - this.f64864L) - 1;
        if (i10 <= i11) {
            this.l.clear();
            if (i10 <= i11) {
                int i12 = i10;
                while (true) {
                    b bVarD = this.f64871f.d((E) aVar.get(i12));
                    kotlin.jvm.internal.l.d(bVarD);
                    this.l.f64862a.b(bVarD.f64880a);
                    if (i12 == i11) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
            this.f64868c.a(this.l);
            g gVarA = g.a.a();
            l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            g gVarB = g.a.b(gVarA);
            z10 = false;
            while (i11 >= i10) {
                try {
                    E e10 = (E) ((B0.c.a) listB).get(i11);
                    b bVarD2 = this.f64871f.d(e10);
                    kotlin.jvm.internal.l.d(bVarD2);
                    b bVar = bVarD2;
                    Object obj = bVar.f64880a;
                    if (this.l.f64862a.a(obj)) {
                        this.f64863H++;
                        if (((Boolean) bVar.f64886g.getValue()).booleanValue()) {
                            J j10 = e10.f66496j0;
                            T t9 = j10.f66543p;
                            E.f fVar = E.f.NotUsed;
                            t9.f66652x = fVar;
                            O o10 = j10.f66544q;
                            if (o10 != null) {
                                o10.f66597k = fVar;
                            }
                            m(bVar, false);
                            if (bVar.f64887h) {
                                z10 = true;
                            }
                        }
                    } else {
                        E e11 = this.f64866a;
                        e11.f66471T = true;
                        this.f64871f.k(e10);
                        InterfaceC6970f1 interfaceC6970f1 = bVar.f64882c;
                        if (interfaceC6970f1 != null) {
                            interfaceC6970f1.dispose();
                        }
                        this.f64866a.b0(i11, 1);
                        Unit unit = Unit.f62964a;
                        e11.f66471T = false;
                    }
                    this.f64872g.k(obj);
                    i11--;
                } catch (Throwable th2) {
                    g.a.d(gVarA, gVarB, lVarE);
                    throw th2;
                }
            }
            Unit unit2 = Unit.f62964a;
            g.a.d(gVarA, gVarB, lVarE);
        } else {
            z10 = false;
        }
        if (z10) {
            synchronized (M0.n.f11908c) {
                L<w> l = M0.n.f11915j.f11869h;
                z11 = l != null && l.c();
            }
            if (z11) {
                M0.n.a();
            }
        }
        i();
    }

    public final void i() {
        int i10 = ((B0.c.a) this.f64866a.B()).f758a.f757c;
        K<E, b> k10 = this.f64871f;
        if (k10.f3551e != i10) {
            p234l1.a.a("Inconsistency between the count of nodes tracked by the state (" + k10.f3551e + ") and the children count on the SubcomposeLayout (" + i10 + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i10 - this.f64863H) - this.f64864L < 0) {
            StringBuilder sbC = C1334e.c(i10, "Incorrect state. Total children ", ". Reusable children ");
            sbC.append(this.f64863H);
            sbC.append(". Precomposed children ");
            sbC.append(this.f64864L);
            p234l1.a.a(sbC.toString());
        }
        K<Object, E> k11 = this.f64875k;
        if (k11.f3551e == this.f64864L) {
            return;
        }
        p234l1.a.a("Incorrect state. Precomposed children " + this.f64864L + ". Map size " + k11.f3551e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z10) {
        this.f64864L = 0;
        this.f64875k.g();
        List<E> listB = this.f64866a.B();
        int i10 = ((B0.c.a) listB).f758a.f757c;
        if (this.f64863H != i10) {
            this.f64863H = i10;
            g gVarA = g.a.a();
            l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            g gVarB = g.a.b(gVarA);
            for (int i11 = 0; i11 < i10; i11++) {
                try {
                    E e10 = (E) ((B0.c.a) listB).get(i11);
                    b bVarD = this.f64871f.d(e10);
                    if (bVarD != null && ((Boolean) bVarD.f64886g.getValue()).booleanValue()) {
                        J j10 = e10.f66496j0;
                        T t9 = j10.f66543p;
                        E.f fVar = E.f.NotUsed;
                        t9.f66652x = fVar;
                        O o10 = j10.f66544q;
                        if (o10 != null) {
                            o10.f66597k = fVar;
                        }
                        m(bVarD, z10);
                        bVarD.f64880a = K0.f64843a;
                    }
                } catch (Throwable th2) {
                    g.a.d(gVarA, gVarB, lVarE);
                    throw th2;
                }
            }
            Unit unit = Unit.f62964a;
            g.a.d(gVarA, gVarB, lVarE);
            this.f64872g.g();
        }
        i();
    }

    public final void k(int i10, int i11) {
        E e10 = this.f64866a;
        e10.f66471T = true;
        e10.U(i10, i11, 1);
        Unit unit = Unit.f62964a;
        e10.f66471T = false;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void l(Object obj, p<? super InterfaceC6988n, ? super Integer, Unit> pVar, boolean z10) {
        E e10 = this.f64866a;
        if (e10.b()) {
            i();
            if (this.f64872g.b(obj)) {
                return;
            }
            this.f64876x.k(obj);
            K<Object, E> k10 = this.f64875k;
            Object objD = k10.d(obj);
            if (objD == null) {
                objD = o(obj);
                if (objD != null) {
                    k(((B0.c.a) e10.B()).f758a.r((T) objD), ((B0.c.a) e10.B()).f758a.f757c);
                    this.f64864L++;
                } else {
                    int i10 = ((B0.c.a) e10.B()).f758a.f757c;
                    E e11 = new E(2);
                    e10.f66471T = true;
                    e10.M(i10, e11);
                    Unit unit = Unit.f62964a;
                    e10.f66471T = false;
                    this.f64864L++;
                    objD = e11;
                }
                k10.m(obj, objD);
            }
            n((E) objD, obj, z10, pVar);
        }
    }

    public final void m(b bVar, boolean z10) {
        InterfaceC6970f1 interfaceC6970f1;
        if (z10 || !bVar.f64887h) {
            bVar.f64886g = f.h(Boolean.FALSE);
        } else {
            bVar.f64886g.setValue(Boolean.FALSE);
        }
        if (bVar.f64885f != null) {
            d(bVar);
            return;
        }
        if (z10) {
            InterfaceC6970f1 interfaceC6970f2 = bVar.f64882c;
            if (interfaceC6970f2 != null) {
                interfaceC6970f2.w();
                return;
            }
            return;
        }
        InterfaceC5580o0 outOfFrameExecutor = I.a(this.f64866a).getOutOfFrameExecutor();
        if (outOfFrameExecutor != null) {
            outOfFrameExecutor.d(new T(bVar));
        } else {
            if (bVar.f64887h || (interfaceC6970f1 = bVar.f64882c) == null) {
                return;
            }
            interfaceC6970f1.w();
        }
    }

    public final void n(E e10, Object obj, boolean z10, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        A a10;
        E e11 = this.f64866a;
        K<E, b> k10 = this.f64871f;
        b bVarD = k10.d(e10);
        if (bVarD == null) {
            h hVar = C5451j.f64976a;
            bVarD = new b();
            bVarD.f64880a = obj;
            bVarD.f64881b = hVar;
            bVarD.f64882c = null;
            bVarD.f64886g = f.h(Boolean.TRUE);
            k10.m(e10, bVarD);
        }
        b bVar = bVarD;
        boolean z11 = bVar.f64881b != pVar;
        if (bVar.f64885f != null) {
            if (z11) {
                d(bVar);
            } else if (z10) {
                return;
            } else {
                c(bVar, true);
            }
        }
        InterfaceC6970f1 interfaceC6970f1 = bVar.f64882c;
        boolean zX = interfaceC6970f1 != null ? interfaceC6970f1.x() : true;
        if (z11 || zX || bVar.f64883d) {
            bVar.f64881b = pVar;
            if (bVar.f64885f != null) {
                p234l1.a.a("new subcompose call while paused composition is still active");
            }
            g gVarA = g.a.a();
            l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
            g gVarB = g.a.b(gVarA);
            try {
                e11.f66471T = true;
                InterfaceC6970f1 interfaceC6970f2 = bVar.f64882c;
                AbstractC7007x abstractC7007x = this.f64867b;
                if (abstractC7007x == null) {
                    p234l1.a.c("parent composition reference not set");
                    throw new p020ai.h();
                }
                if (interfaceC6970f2 == null || interfaceC6970f2.e()) {
                    if (z10) {
                        ViewGroup.LayoutParams layoutParams = j.f30174a;
                        a10 = new A(abstractC7007x, new M0(e10));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = j.f30174a;
                        a10 = new A(abstractC7007x, new M0(e10));
                    }
                    interfaceC6970f2 = a10;
                }
                bVar.f64882c = interfaceC6970f2;
                p<? super InterfaceC6988n, ? super Integer, Unit> hVar2 = bVar.f64881b;
                if (I.a(e11).getOutOfFrameExecutor() != null) {
                    bVar.f64887h = false;
                } else {
                    bVar.f64887h = true;
                    hVar2 = new h(1524156494, new W(bVar, hVar2), true);
                }
                if (z10) {
                    if (bVar.f64884e) {
                        bVar.f64885f = ((D0) interfaceC6970f2).k(hVar2);
                    } else {
                        bVar.f64885f = ((D0) interfaceC6970f2).p(hVar2);
                    }
                } else if (bVar.f64884e) {
                    interfaceC6970f2.b(hVar2);
                } else {
                    interfaceC6970f2.c(hVar2);
                }
                bVar.f64884e = false;
                Unit unit = Unit.f62964a;
                e11.f66471T = false;
                g.a.d(gVarA, gVarB, lVarE);
                bVar.f64883d = false;
            } catch (Throwable th2) {
                g.a.d(gVarA, gVarB, lVarE);
                throw th2;
            }
        }
    }

    public final E o(Object obj) {
        K<E, b> k10;
        int i10;
        if (this.f64863H == 0) {
            return null;
        }
        B0.c.a aVar = (B0.c.a) this.f64866a.B();
        int i11 = aVar.f758a.f757c - this.f64864L;
        int i12 = i11 - this.f64863H;
        int i13 = i11 - 1;
        int i14 = i13;
        while (true) {
            k10 = this.f64871f;
            if (i14 < i12) {
                i10 = -1;
                break;
            }
            b bVarD = k10.d((E) aVar.get(i14));
            kotlin.jvm.internal.l.d(bVarD);
            if (kotlin.jvm.internal.l.c(bVarD.f64880a, obj)) {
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
                b bVarD2 = k10.d((E) aVar.get(i13));
                kotlin.jvm.internal.l.d(bVarD2);
                b bVar = bVarD2;
                Object obj2 = bVar.f64880a;
                if (obj2 == K0.f64843a || this.f64868c.b(obj, obj2)) {
                    bVar.f64880a = obj;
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
            k(i14, i12);
        }
        this.f64863H--;
        E e10 = (E) aVar.get(i12);
        b bVarD3 = k10.d(e10);
        kotlin.jvm.internal.l.d(bVarD3);
        b bVar2 = bVarD3;
        bVar2.f64886g = f.h(Boolean.TRUE);
        bVar2.f64884e = true;
        bVar2.f64883d = true;
        return e10;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements M0.b {
        @Override // m1.M0.b
        public final void dispose() {
        }
    }
}
