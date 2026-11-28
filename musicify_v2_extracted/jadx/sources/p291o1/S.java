package p291o1;

import B0.c;
import V.P;
import com.google.android.gms.internal.measurement.C4625j2;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p242la.C5335f0;
import p252m1.y0;
import p381sa.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f66608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5579o f66609b = new C5579o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P f66612e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c<q0.a> f66613f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f66614g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c<a> f66615h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public O1.a f66616i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E f66617a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f66618b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f66619c;

        public a(E e10, boolean z10, boolean z11) {
            this.f66617a = e10;
            this.f66618b = z10;
            this.f66619c = z11;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66620a;

        static {
            int[] iArr = new int[E.d.values().length];
            try {
                iArr[E.d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E.d.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[E.d.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[E.d.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[E.d.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f66620a = iArr;
        }
    }

    public S(E e10) {
        this.f66608a = e10;
        P p8 = new P();
        p8.f23050a = new c(0, new E[16]);
        this.f66612e = p8;
        this.f66613f = new c<>(0, new q0.a[16]);
        this.f66614g = 1L;
        this.f66615h = new c<>(0, new a[16]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static boolean b(E e10, O1.a aVar) {
        boolean zA0;
        E e11 = e10.f66495j;
        if (e11 == null) {
            return false;
        }
        J j10 = e10.f66496j0;
        if (aVar == null) {
            O o10 = j10.f66544q;
            O1.a aVar2 = o10 != null ? o10.f66577H : null;
            if (aVar2 == null || e11 == null) {
                zA0 = false;
            } else {
                l.d(o10);
                zA0 = o10.A0(aVar2.f14391a);
            }
        } else if (e11 != null) {
            O o11 = j10.f66544q;
            l.d(o11);
            zA0 = o11.A0(aVar.f14391a);
        } else {
            zA0 = false;
        }
        E eH = e10.H();
        if (zA0 && eH != null) {
            if (eH.f66495j == null) {
                E.g0(eH, false, 3);
                return zA0;
            }
            if (e10.F() == E.f.InMeasureBlock) {
                E.e0(eH, false, 3);
                return zA0;
            }
            if (e10.F() == E.f.InLayoutBlock) {
                eH.d0(false);
            }
        }
        return zA0;
    }

    public static boolean c(E e10, O1.a aVar) {
        boolean zY = aVar != null ? e10.Y(aVar) : E.Z(e10);
        E eH = e10.H();
        if (zY && eH != null) {
            if (e10.E() == E.f.InMeasureBlock) {
                E.g0(eH, false, 3);
                return zY;
            }
            if (e10.E() == E.f.InLayoutBlock) {
                eH.f0(false);
            }
        }
        return zY;
    }

    public static boolean h(E e10) {
        O o10;
        K k10;
        if (e10.f66496j0.f66533e) {
            return (e10.F() == E.f.NotUsed && ((o10 = e10.f66496j0.f66544q) == null || (k10 = o10.f66582U) == null || !k10.f())) ? false : true;
        }
        return false;
    }

    public static boolean i(E e10) {
        if (!e10.D()) {
            return false;
        }
        do {
            if (e10.E() == E.f.NotUsed && !e10.f66496j0.f66543p.f66632a0.f()) {
                E eH = e10.H();
                if ((eH != null ? eH.f66496j0.f66532d : null) != E.d.Measuring) {
                    return false;
                }
            }
            e10 = e10.H();
            if (e10 == null) {
                return false;
            }
        } while (!e10.h());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void a(boolean z10) {
        ?? r10;
        P p8 = this.f66612e;
        if (z10) {
            p8.getClass();
            E e10 = this.f66608a;
            if (e10.f66506s0 > 0) {
                c cVar = (c) p8.f23050a;
                cVar.o();
                cVar.e(e10);
                e10.f66505r0 = true;
            }
        }
        c cVar2 = (c) p8.f23050a;
        int i10 = cVar2.f757c;
        if (i10 != 0) {
            C5335f0.I(cVar2.f755a, C5578n0.f66787a, 0, i10);
            int i11 = cVar2.f757c;
            E[] eArr = (E[]) p8.f23051b;
            if (eArr != null) {
                int length = eArr.length;
                r10 = eArr;
                if (length < i11) {
                    r10 = new E[Math.max(16, i11)];
                }
            } else {
                r10 = new E[Math.max(16, i11)];
            }
            p8.f23051b = null;
            for (int i12 = 0; i12 < i11; i12++) {
                r10[i12] = cVar2.f755a[i12];
            }
            cVar2.o();
            for (int i13 = i11 - 1; -1 < i13; i13--) {
                E e11 = r10[i13];
                l.d(e11);
                if (e11.f66505r0) {
                    P.a(e11);
                }
                r10[i13] = 0;
            }
            p8.f23051b = r10;
        }
    }

    public final void d() {
        c<a> cVar = this.f66615h;
        int i10 = cVar.f757c;
        if (i10 != 0) {
            a[] aVarArr = cVar.f755a;
            for (int i11 = 0; i11 < i10; i11++) {
                a aVar = aVarArr[i11];
                if (aVar.f66617a.b()) {
                    boolean z10 = aVar.f66618b;
                    boolean z11 = aVar.f66619c;
                    E e10 = aVar.f66617a;
                    if (z10) {
                        E.e0(e10, z11, 2);
                    } else {
                        E.g0(e10, z11, 2);
                    }
                }
            }
            cVar.o();
        }
    }

    public final void e(E e10) {
        c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            if (l.c(e11.S(), Boolean.TRUE) && !e11.f66507t0) {
                if (this.f66609b.b(e11)) {
                    e11.T();
                }
                e(e11);
            }
        }
    }

    public final void f(E e10, boolean z10) {
        if (!this.f66610c) {
            p234l1.a.b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z10 ? e10.f66496j0.f66533e : e10.D()) {
            p234l1.a.a("node not yet measured");
        }
        g(e10, z10);
    }

    public final void g(E e10, boolean z10) {
        O o10;
        K k10;
        c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            if ((!z10 && (e11.E() == E.f.InMeasureBlock || e11.f66496j0.f66543p.f66632a0.f())) || (z10 && (e11.F() == E.f.InMeasureBlock || ((o10 = e11.f66496j0.f66544q) != null && (k10 = o10.f66582U) != null && k10.f())))) {
                boolean zE = C4625j2.e(e11);
                J j10 = e11.f66496j0;
                if (zE && !z10) {
                    if (j10.f66533e && this.f66609b.b(e11)) {
                        m(e11, true, false);
                    } else {
                        f(e11, true);
                    }
                }
                if (z10 ? j10.f66533e : e11.D()) {
                    m(e11, z10, false);
                }
                if (!(z10 ? j10.f66533e : e11.D())) {
                    g(e11, z10);
                }
            }
        }
        if (z10 ? e10.f66496j0.f66533e : e10.D()) {
            m(e10, z10, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean j(p308oi.a<Unit> aVar) {
        boolean z10;
        boolean z11;
        E e10;
        boolean z12;
        C5579o c5579o = this.f66609b;
        E e11 = this.f66608a;
        if (!e11.b()) {
            p234l1.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!e11.h()) {
            p234l1.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f66610c) {
            p234l1.a.a("performMeasureAndLayout called during measure layout");
        }
        if (this.f66616i != null) {
            this.f66610c = true;
            this.f66611d = true;
            try {
                boolean zC = c5579o.c();
                d dVar = c5579o.f66788a;
                if (zC) {
                    z10 = false;
                    while (true) {
                        d dVar2 = c5579o.f66790c;
                        d dVar3 = c5579o.f66789b;
                        if (!((H0) dVar.f75504b).isEmpty()) {
                            e10 = (E) ((H0) dVar.f75504b).first();
                            dVar.c(e10);
                            z12 = e10.f66495j != null;
                            z11 = false;
                        } else if (!((H0) dVar3.f75504b).isEmpty()) {
                            e10 = (E) ((H0) dVar3.f75504b).first();
                            dVar3.c(e10);
                            z12 = e10.f66495j != null;
                            z11 = true;
                        } else {
                            if (((H0) dVar2.f75504b).isEmpty()) {
                                break;
                            }
                            E e12 = (E) ((H0) dVar2.f75504b).first();
                            dVar2.c(e12);
                            z11 = true;
                            e10 = e12;
                            z12 = false;
                        }
                        boolean zM = m(e10, z12, z11);
                        if (!z11) {
                            if (e10.f66496j0.f66534f) {
                                c5579o.a(e10, EnumC5589y.LookaheadPlacement);
                            }
                            if (e10.C()) {
                                c5579o.a(e10, EnumC5589y.Placement);
                            }
                        }
                        if (e10 == e11 && zM) {
                            z10 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.invoke();
                    }
                } else {
                    z10 = false;
                }
                this.f66610c = false;
                this.f66611d = false;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    this.f66610c = false;
                    this.f66611d = false;
                    throw th3;
                }
            }
        } else {
            z10 = false;
        }
        c<q0.a> cVar = this.f66613f;
        q0.a[] aVarArr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            aVarArr[i11].i();
        }
        cVar.o();
        return z10;
    }

    public final void k(E e10, long j10) {
        if (e10.f66507t0) {
            return;
        }
        E e11 = this.f66608a;
        if (e10.equals(e11)) {
            p234l1.a.a("measureAndLayout called on root");
        }
        if (!e11.b()) {
            p234l1.a.a("performMeasureAndLayout called with unattached root");
        }
        if (!e11.h()) {
            p234l1.a.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f66610c) {
            p234l1.a.a("performMeasureAndLayout called during measure layout");
        }
        if (this.f66616i != null) {
            this.f66610c = true;
            this.f66611d = false;
            try {
                C5579o c5579o = this.f66609b;
                c5579o.f66788a.c(e10);
                c5579o.f66789b.c(e10);
                c5579o.f66790c.c(e10);
                if ((b(e10, new O1.a(j10)) || e10.f66496j0.f66534f) && l.c(e10.S(), Boolean.TRUE)) {
                    e10.T();
                }
                e(e10);
                c(e10, new O1.a(j10));
                if (e10.C() && e10.h()) {
                    e10.c0();
                    P p8 = this.f66612e;
                    p8.getClass();
                    if (e10.f66506s0 > 0) {
                        ((c) p8.f23050a).e(e10);
                        e10.f66505r0 = true;
                    }
                }
                d();
                this.f66610c = false;
                this.f66611d = false;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    this.f66610c = false;
                    this.f66611d = false;
                    throw th3;
                }
            }
        }
        c<q0.a> cVar = this.f66613f;
        q0.a[] aVarArr = cVar.f755a;
        int i10 = cVar.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            aVarArr[i11].i();
        }
        cVar.o();
    }

    public final void l() {
        C5579o c5579o = this.f66609b;
        if (c5579o.c()) {
            E e10 = this.f66608a;
            if (!e10.b()) {
                p234l1.a.a("performMeasureAndLayout called with unattached root");
            }
            if (!e10.h()) {
                p234l1.a.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f66610c) {
                p234l1.a.a("performMeasureAndLayout called during measure layout");
            }
            if (this.f66616i != null) {
                this.f66610c = true;
                this.f66611d = false;
                try {
                    if (!((H0) c5579o.f66790c.f75504b).isEmpty() && !((H0) c5579o.f66788a.f75504b).isEmpty()) {
                        if (e10.f66495j != null) {
                            o(e10, true);
                        } else {
                            n(e10);
                        }
                    }
                    o(e10, false);
                    this.f66610c = false;
                    this.f66611d = false;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        this.f66610c = false;
                        this.f66611d = false;
                        throw th3;
                    }
                }
            }
        }
    }

    public final boolean m(E e10, boolean z10, boolean z11) {
        O1.a aVar;
        boolean zB;
        y0.a placementScope;
        C5586v c5586v;
        E eH;
        O o10;
        K k10;
        if (!e10.f66507t0) {
            boolean zH = e10.h();
            J j10 = e10.f66496j0;
            if (zH || j10.f66543p.f66628W || i(e10) || l.c(e10.S(), Boolean.TRUE) || h(e10) || j10.f66543p.f66632a0.f() || ((o10 = j10.f66544q) != null && (k10 = o10.f66582U) != null && k10.f())) {
                E e11 = this.f66608a;
                if (e10 == e11) {
                    aVar = this.f66616i;
                    l.d(aVar);
                } else {
                    aVar = null;
                }
                if (z10) {
                    zB = j10.f66533e ? b(e10, aVar) : false;
                    if (z11 && ((zB || j10.f66534f) && l.c(e10.S(), Boolean.TRUE))) {
                        e10.T();
                    }
                } else {
                    boolean zC = e10.D() ? c(e10, aVar) : false;
                    if (z11 && e10.C() && (e10 == e11 || ((eH = e10.H()) != null && eH.h() && j10.f66543p.f66628W))) {
                        if (e10 == e11) {
                            if (e10.f66489f0 == E.f.NotUsed) {
                                e10.p();
                            }
                            E eH2 = e10.H();
                            if (eH2 == null || (c5586v = eH2.f66494i0.f66677c) == null || (placementScope = c5586v.f66554x) == null) {
                                placementScope = I.a(e10).getPlacementScope();
                            }
                            y0.a.k(placementScope, j10.f66543p, 0, 0);
                        } else {
                            e10.c0();
                        }
                        P p8 = this.f66612e;
                        p8.getClass();
                        if (e10.f66506s0 > 0) {
                            ((c) p8.f23050a).e(e10);
                            e10.f66505r0 = true;
                        }
                    }
                    zB = zC;
                }
                d();
                return zB;
            }
        }
        return false;
    }

    public final void n(E e10) {
        c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            if (e11.E() == E.f.InMeasureBlock || e11.f66496j0.f66543p.f66632a0.f()) {
                if (C4625j2.e(e11)) {
                    o(e11, true);
                } else {
                    n(e11);
                }
            }
        }
    }

    public final void o(E e10, boolean z10) {
        O1.a aVar;
        if (e10.f66507t0) {
            return;
        }
        if (e10 == this.f66608a) {
            aVar = this.f66616i;
            l.d(aVar);
        } else {
            aVar = null;
        }
        if (z10) {
            b(e10, aVar);
        } else {
            c(e10, aVar);
        }
    }

    public final boolean p(E e10, boolean z10) {
        int i10 = b.f66620a[e10.f66496j0.f66532d.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                this.f66615h.e(new a(e10, false, z10));
            } else {
                if (i10 != 5) {
                    throw new n();
                }
                if (!e10.D() || z10) {
                    e10.f66496j0.f66543p.f66629X = true;
                    if (!e10.f66507t0 && (e10.h() || i(e10))) {
                        E eH = e10.H();
                        if (eH == null || !eH.D()) {
                            this.f66609b.a(e10, EnumC5589y.Measurement);
                        }
                        if (!this.f66611d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void q(long j10) {
        O1.a aVar = this.f66616i;
        if (aVar == null ? false : O1.a.b(aVar.f14391a, j10)) {
            return;
        }
        if (this.f66610c) {
            p234l1.a.a("updateRootConstraints called while measuring");
        }
        this.f66616i = new O1.a(j10);
        E e10 = this.f66608a;
        E e11 = e10.f66495j;
        J j11 = e10.f66496j0;
        if (e11 != null) {
            j11.f66533e = true;
        }
        j11.f66543p.f66629X = true;
        this.f66609b.a(e10, e11 != null ? EnumC5589y.LookaheadMeasurement : EnumC5589y.Measurement);
    }
}
