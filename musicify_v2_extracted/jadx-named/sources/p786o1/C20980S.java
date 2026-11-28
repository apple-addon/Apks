package p786o1;

import ai.C8537n;
import com.google.android.gms.internal.measurement.C17183j2;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p022B0.C0212c;
import p295O1.C4287a;
import p437V.C6915P;
import p741l1.C20115a;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21222a;
import sa.C23136d;

/* JADX INFO: renamed from: o1.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20980S {

    /* JADX INFO: renamed from: a */
    public final C20956E f68281a;

    /* JADX INFO: renamed from: b */
    public final C21016o f68282b = new C21016o();

    /* JADX INFO: renamed from: c */
    public boolean f68283c;

    /* JADX INFO: renamed from: d */
    public boolean f68284d;

    /* JADX INFO: renamed from: e */
    public final C6915P f68285e;

    /* JADX INFO: renamed from: f */
    public final C0212c<InterfaceC21021q0.a> f68286f;

    /* JADX INFO: renamed from: g */
    public final long f68287g;

    /* JADX INFO: renamed from: h */
    public final C0212c<a> f68288h;

    /* JADX INFO: renamed from: i */
    public C4287a f68289i;

    /* JADX INFO: renamed from: o1.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C20956E f68290a;

        /* JADX INFO: renamed from: b */
        public final boolean f68291b;

        /* JADX INFO: renamed from: c */
        public final boolean f68292c;

        public a(C20956E c20956e, boolean z10, boolean z11) {
            this.f68290a = c20956e;
            this.f68291b = z10;
            this.f68292c = z11;
        }
    }

    /* JADX INFO: renamed from: o1.S$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f68293a;

        static {
            int[] iArr = new int[C20956E.d.values().length];
            try {
                iArr[C20956E.d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C20956E.d.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C20956E.d.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C20956E.d.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C20956E.d.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f68293a = iArr;
        }
    }

    public C20980S(C20956E c20956e) {
        this.f68281a = c20956e;
        C6915P c6915p = new C6915P();
        c6915p.f23345a = new C0212c(0, new C20956E[16]);
        this.f68285e = c6915p;
        this.f68286f = new C0212c<>(0, new InterfaceC21021q0.a[16]);
        this.f68287g = 1L;
        this.f68288h = new C0212c<>(0, new a[16]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX INFO: renamed from: b */
    public static boolean m27670b(C20956E c20956e, C4287a c4287a) {
        boolean zM27655A0;
        C20956E c20956e2 = c20956e.f68164j;
        if (c20956e2 == null) {
            return false;
        }
        C20966J c20966j = c20956e.f68165j0;
        if (c4287a == null) {
            C20976O c20976o = c20966j.f68215q;
            C4287a c4287a2 = c20976o != null ? c20976o.f68249H : null;
            if (c4287a2 == null || c20956e2 == null) {
                zM27655A0 = false;
            } else {
                C19981l.m26522d(c20976o);
                zM27655A0 = c20976o.m27655A0(c4287a2.f14574a);
            }
        } else if (c20956e2 != null) {
            C20976O c20976o2 = c20966j.f68215q;
            C19981l.m26522d(c20976o2);
            zM27655A0 = c20976o2.m27655A0(c4287a.f14574a);
        } else {
            zM27655A0 = false;
        }
        C20956E c20956eM27563H = c20956e.m27563H();
        if (zM27655A0 && c20956eM27563H != null) {
            if (c20956eM27563H.f68164j == null) {
                C20956E.m27553g0(c20956eM27563H, false, 3);
                return zM27655A0;
            }
            if (c20956e.m27561F() == C20956E.f.InMeasureBlock) {
                C20956E.m27552e0(c20956eM27563H, false, 3);
                return zM27655A0;
            }
            if (c20956e.m27561F() == C20956E.f.InLayoutBlock) {
                c20956eM27563H.m27585d0(false);
            }
        }
        return zM27655A0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m27671c(C20956E c20956e, C4287a c4287a) {
        boolean zM27580Y = c4287a != null ? c20956e.m27580Y(c4287a) : C20956E.m27551Z(c20956e);
        C20956E c20956eM27563H = c20956e.m27563H();
        if (zM27580Y && c20956eM27563H != null) {
            if (c20956e.m27560E() == C20956E.f.InMeasureBlock) {
                C20956E.m27553g0(c20956eM27563H, false, 3);
                return zM27580Y;
            }
            if (c20956e.m27560E() == C20956E.f.InLayoutBlock) {
                c20956eM27563H.m27586f0(false);
            }
        }
        return zM27580Y;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m27672h(C20956E c20956e) {
        C20976O c20976o;
        C20968K c20968k;
        if (c20956e.f68165j0.f68203e) {
            return (c20956e.m27561F() == C20956E.f.NotUsed && ((c20976o = c20956e.f68165j0.f68215q) == null || (c20968k = c20976o.f68254U) == null || !c20968k.m27700f())) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m27673i(C20956E c20956e) {
        if (!c20956e.m27559D()) {
            return false;
        }
        do {
            if (c20956e.m27560E() == C20956E.f.NotUsed && !c20956e.f68165j0.f68214p.f68305a0.m27700f()) {
                C20956E c20956eM27563H = c20956e.m27563H();
                if ((c20956eM27563H != null ? c20956eM27563H.f68165j0.f68202d : null) != C20956E.d.Measuring) {
                    return false;
                }
            }
            c20956e = c20956e.m27563H();
            if (c20956e == null) {
                return false;
            }
        } while (!c20956e.mo27015h());
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX INFO: renamed from: a */
    public final void m27674a(boolean z10) {
        ?? r10;
        C6915P c6915p = this.f68285e;
        if (z10) {
            c6915p.getClass();
            C20956E c20956e = this.f68281a;
            if (c20956e.f68176s0 > 0) {
                C0212c c0212c = (C0212c) c6915p.f23345a;
                c0212c.m408o();
                c0212c.m403e(c20956e);
                c20956e.f68175r0 = true;
            }
        }
        C0212c c0212c2 = (C0212c) c6915p.f23345a;
        int i10 = c0212c2.f734c;
        if (i10 != 0) {
            C20236f0.m26718I(c0212c2.f732a, C21015n0.f68461a, 0, i10);
            int i11 = c0212c2.f734c;
            C20956E[] c20956eArr = (C20956E[]) c6915p.f23346b;
            if (c20956eArr != null) {
                int length = c20956eArr.length;
                r10 = c20956eArr;
                if (length < i11) {
                    r10 = new C20956E[Math.max(16, i11)];
                }
            } else {
                r10 = new C20956E[Math.max(16, i11)];
            }
            c6915p.f23346b = null;
            for (int i12 = 0; i12 < i11; i12++) {
                r10[i12] = c0212c2.f732a[i12];
            }
            c0212c2.m408o();
            for (int i13 = i11 - 1; -1 < i13; i13--) {
                C20956E c20956e2 = r10[i13];
                C19981l.m26522d(c20956e2);
                if (c20956e2.f68175r0) {
                    C6915P.m9305a(c20956e2);
                }
                r10[i13] = 0;
            }
            c6915p.f23346b = r10;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27675d() {
        C0212c<a> c0212c = this.f68288h;
        int i10 = c0212c.f734c;
        if (i10 != 0) {
            a[] aVarArr = c0212c.f732a;
            for (int i11 = 0; i11 < i10; i11++) {
                a aVar = aVarArr[i11];
                if (aVar.f68290a.mo27013b()) {
                    boolean z10 = aVar.f68291b;
                    boolean z11 = aVar.f68292c;
                    C20956E c20956e = aVar.f68290a;
                    if (z10) {
                        C20956E.m27552e0(c20956e, z11, 2);
                    } else {
                        C20956E.m27553g0(c20956e, z11, 2);
                    }
                }
            }
            c0212c.m408o();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m27676e(C20956E c20956e) {
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            if (C19981l.m26521c(c20956e2.m27574S(), Boolean.TRUE) && !c20956e2.f68177t0) {
                if (this.f68282b.m27778b(c20956e2)) {
                    c20956e2.m27575T();
                }
                m27676e(c20956e2);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m27677f(C20956E c20956e, boolean z10) {
        if (!this.f68283c) {
            C20115a.m26657b("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z10 ? c20956e.f68165j0.f68203e : c20956e.m27559D()) {
            C20115a.m26656a("node not yet measured");
        }
        m27678g(c20956e, z10);
    }

    /* JADX INFO: renamed from: g */
    public final void m27678g(C20956E c20956e, boolean z10) {
        C20976O c20976o;
        C20968K c20968k;
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            if ((!z10 && (c20956e2.m27560E() == C20956E.f.InMeasureBlock || c20956e2.f68165j0.f68214p.f68305a0.m27700f())) || (z10 && (c20956e2.m27561F() == C20956E.f.InMeasureBlock || ((c20976o = c20956e2.f68165j0.f68215q) != null && (c20968k = c20976o.f68254U) != null && c20968k.m27700f())))) {
                boolean zM21554e = C17183j2.m21554e(c20956e2);
                C20966J c20966j = c20956e2.f68165j0;
                if (zM21554e && !z10) {
                    if (c20966j.f68203e && this.f68282b.m27778b(c20956e2)) {
                        m27682m(c20956e2, true, false);
                    } else {
                        m27677f(c20956e2, true);
                    }
                }
                if (z10 ? c20966j.f68203e : c20956e2.m27559D()) {
                    m27682m(c20956e2, z10, false);
                }
                if (!(z10 ? c20966j.f68203e : c20956e2.m27559D())) {
                    m27678g(c20956e2, z10);
                }
            }
        }
        if (z10 ? c20956e.f68165j0.f68203e : c20956e.m27559D()) {
            m27682m(c20956e, z10, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public final boolean m27679j(InterfaceC21222a<Unit> interfaceC21222a) {
        boolean z10;
        boolean z11;
        C20956E c20956e;
        boolean z12;
        C21016o c21016o = this.f68282b;
        C20956E c20956e2 = this.f68281a;
        if (!c20956e2.mo27013b()) {
            C20115a.m26656a("performMeasureAndLayout called with unattached root");
        }
        if (!c20956e2.mo27015h()) {
            C20115a.m26656a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f68283c) {
            C20115a.m26656a("performMeasureAndLayout called during measure layout");
        }
        if (this.f68289i != null) {
            this.f68283c = true;
            this.f68284d = true;
            try {
                boolean zM27779c = c21016o.m27779c();
                C23136d c23136d = c21016o.f68462a;
                if (zM27779c) {
                    z10 = false;
                    while (true) {
                        C23136d c23136d2 = c21016o.f68464c;
                        C23136d c23136d3 = c21016o.f68463b;
                        if (!((C20963H0) c23136d.f77236b).isEmpty()) {
                            c20956e = (C20956E) ((C20963H0) c23136d.f77236b).first();
                            c23136d.m29440c(c20956e);
                            z12 = c20956e.f68164j != null;
                            z11 = false;
                        } else if (!((C20963H0) c23136d3.f77236b).isEmpty()) {
                            c20956e = (C20956E) ((C20963H0) c23136d3.f77236b).first();
                            c23136d3.m29440c(c20956e);
                            z12 = c20956e.f68164j != null;
                            z11 = true;
                        } else {
                            if (((C20963H0) c23136d2.f77236b).isEmpty()) {
                                break;
                            }
                            C20956E c20956e3 = (C20956E) ((C20963H0) c23136d2.f77236b).first();
                            c23136d2.m29440c(c20956e3);
                            z11 = true;
                            c20956e = c20956e3;
                            z12 = false;
                        }
                        boolean zM27682m = m27682m(c20956e, z12, z11);
                        if (!z11) {
                            if (c20956e.f68165j0.f68204f) {
                                c21016o.m27777a(c20956e, EnumC21036y.LookaheadPlacement);
                            }
                            if (c20956e.m27558C()) {
                                c21016o.m27777a(c20956e, EnumC21036y.Placement);
                            }
                        }
                        if (c20956e == c20956e2 && zM27682m) {
                            z10 = true;
                        }
                    }
                    if (interfaceC21222a != null) {
                        interfaceC21222a.invoke();
                    }
                } else {
                    z10 = false;
                }
                this.f68283c = false;
                this.f68284d = false;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    this.f68283c = false;
                    this.f68284d = false;
                    throw th3;
                }
            }
        } else {
            z10 = false;
        }
        C0212c<InterfaceC21021q0.a> c0212c = this.f68286f;
        InterfaceC21021q0.a[] aVarArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            aVarArr[i11].mo27587i();
        }
        c0212c.m408o();
        return z10;
    }

    /* JADX INFO: renamed from: k */
    public final void m27680k(C20956E c20956e, long j10) {
        if (c20956e.f68177t0) {
            return;
        }
        C20956E c20956e2 = this.f68281a;
        if (c20956e.equals(c20956e2)) {
            C20115a.m26656a("measureAndLayout called on root");
        }
        if (!c20956e2.mo27013b()) {
            C20115a.m26656a("performMeasureAndLayout called with unattached root");
        }
        if (!c20956e2.mo27015h()) {
            C20115a.m26656a("performMeasureAndLayout called with unplaced root");
        }
        if (this.f68283c) {
            C20115a.m26656a("performMeasureAndLayout called during measure layout");
        }
        if (this.f68289i != null) {
            this.f68283c = true;
            this.f68284d = false;
            try {
                C21016o c21016o = this.f68282b;
                c21016o.f68462a.m29440c(c20956e);
                c21016o.f68463b.m29440c(c20956e);
                c21016o.f68464c.m29440c(c20956e);
                if ((m27670b(c20956e, new C4287a(j10)) || c20956e.f68165j0.f68204f) && C19981l.m26521c(c20956e.m27574S(), Boolean.TRUE)) {
                    c20956e.m27575T();
                }
                m27676e(c20956e);
                m27671c(c20956e, new C4287a(j10));
                if (c20956e.m27558C() && c20956e.mo27015h()) {
                    c20956e.m27583c0();
                    C6915P c6915p = this.f68285e;
                    c6915p.getClass();
                    if (c20956e.f68176s0 > 0) {
                        ((C0212c) c6915p.f23345a).m403e(c20956e);
                        c20956e.f68175r0 = true;
                    }
                }
                m27675d();
                this.f68283c = false;
                this.f68284d = false;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    this.f68283c = false;
                    this.f68284d = false;
                    throw th3;
                }
            }
        }
        C0212c<InterfaceC21021q0.a> c0212c = this.f68286f;
        InterfaceC21021q0.a[] aVarArr = c0212c.f732a;
        int i10 = c0212c.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            aVarArr[i11].mo27587i();
        }
        c0212c.m408o();
    }

    /* JADX INFO: renamed from: l */
    public final void m27681l() {
        C21016o c21016o = this.f68282b;
        if (c21016o.m27779c()) {
            C20956E c20956e = this.f68281a;
            if (!c20956e.mo27013b()) {
                C20115a.m26656a("performMeasureAndLayout called with unattached root");
            }
            if (!c20956e.mo27015h()) {
                C20115a.m26656a("performMeasureAndLayout called with unplaced root");
            }
            if (this.f68283c) {
                C20115a.m26656a("performMeasureAndLayout called during measure layout");
            }
            if (this.f68289i != null) {
                this.f68283c = true;
                this.f68284d = false;
                try {
                    if (!((C20963H0) c21016o.f68464c.f77236b).isEmpty() && !((C20963H0) c21016o.f68462a.f77236b).isEmpty()) {
                        if (c20956e.f68164j != null) {
                            m27684o(c20956e, true);
                        } else {
                            m27683n(c20956e);
                        }
                    }
                    m27684o(c20956e, false);
                    this.f68283c = false;
                    this.f68284d = false;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        this.f68283c = false;
                        this.f68284d = false;
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m27682m(C20956E c20956e, boolean z10, boolean z11) {
        C4287a c4287a;
        boolean zM27670b;
        AbstractC20556y0.a placementScope;
        C21030v c21030v;
        C20956E c20956eM27563H;
        C20976O c20976o;
        C20968K c20968k;
        if (!c20956e.f68177t0) {
            boolean zMo27015h = c20956e.mo27015h();
            C20966J c20966j = c20956e.f68165j0;
            if (zMo27015h || c20966j.f68214p.f68301W || m27673i(c20956e) || C19981l.m26521c(c20956e.m27574S(), Boolean.TRUE) || m27672h(c20956e) || c20966j.f68214p.f68305a0.m27700f() || ((c20976o = c20966j.f68215q) != null && (c20968k = c20976o.f68254U) != null && c20968k.m27700f())) {
                C20956E c20956e2 = this.f68281a;
                if (c20956e == c20956e2) {
                    c4287a = this.f68289i;
                    C19981l.m26522d(c4287a);
                } else {
                    c4287a = null;
                }
                if (z10) {
                    zM27670b = c20966j.f68203e ? m27670b(c20956e, c4287a) : false;
                    if (z11 && ((zM27670b || c20966j.f68204f) && C19981l.m26521c(c20956e.m27574S(), Boolean.TRUE))) {
                        c20956e.m27575T();
                    }
                } else {
                    boolean zM27671c = c20956e.m27559D() ? m27671c(c20956e, c4287a) : false;
                    if (z11 && c20956e.m27558C() && (c20956e == c20956e2 || ((c20956eM27563H = c20956e.m27563H()) != null && c20956eM27563H.mo27015h() && c20966j.f68214p.f68301W))) {
                        if (c20956e == c20956e2) {
                            if (c20956e.f68158f0 == C20956E.f.NotUsed) {
                                c20956e.m27600p();
                            }
                            C20956E c20956eM27563H2 = c20956e.m27563H();
                            if (c20956eM27563H2 == null || (c21030v = c20956eM27563H2.f68163i0.f68351c) == null || (placementScope = c21030v.f68226x) == null) {
                                placementScope = C20964I.m27619a(c20956e).getPlacementScope();
                            }
                            AbstractC20556y0.a.m27088k(placementScope, c20966j.f68214p, 0, 0);
                        } else {
                            c20956e.m27583c0();
                        }
                        C6915P c6915p = this.f68285e;
                        c6915p.getClass();
                        if (c20956e.f68176s0 > 0) {
                            ((C0212c) c6915p.f23345a).m403e(c20956e);
                            c20956e.f68175r0 = true;
                        }
                    }
                    zM27670b = zM27671c;
                }
                m27675d();
                return zM27670b;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final void m27683n(C20956E c20956e) {
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            if (c20956e2.m27560E() == C20956E.f.InMeasureBlock || c20956e2.f68165j0.f68214p.f68305a0.m27700f()) {
                if (C17183j2.m21554e(c20956e2)) {
                    m27684o(c20956e2, true);
                } else {
                    m27683n(c20956e2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m27684o(C20956E c20956e, boolean z10) {
        C4287a c4287a;
        if (c20956e.f68177t0) {
            return;
        }
        if (c20956e == this.f68281a) {
            c4287a = this.f68289i;
            C19981l.m26522d(c4287a);
        } else {
            c4287a = null;
        }
        if (z10) {
            m27670b(c20956e, c4287a);
        } else {
            m27671c(c20956e, c4287a);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m27685p(C20956E c20956e, boolean z10) {
        int i10 = b.f68293a[c20956e.f68165j0.f68202d.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                this.f68288h.m403e(new a(c20956e, false, z10));
            } else {
                if (i10 != 5) {
                    throw new C8537n();
                }
                if (!c20956e.m27559D() || z10) {
                    c20956e.f68165j0.f68214p.f68302X = true;
                    if (!c20956e.f68177t0 && (c20956e.mo27015h() || m27673i(c20956e))) {
                        C20956E c20956eM27563H = c20956e.m27563H();
                        if (c20956eM27563H == null || !c20956eM27563H.m27559D()) {
                            this.f68282b.m27777a(c20956e, EnumC21036y.Measurement);
                        }
                        if (!this.f68284d) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final void m27686q(long j10) {
        C4287a c4287a = this.f68289i;
        if (c4287a == null ? false : C4287a.m6447b(c4287a.f14574a, j10)) {
            return;
        }
        if (this.f68283c) {
            C20115a.m26656a("updateRootConstraints called while measuring");
        }
        this.f68289i = new C4287a(j10);
        C20956E c20956e = this.f68281a;
        C20956E c20956e2 = c20956e.f68164j;
        C20966J c20966j = c20956e.f68165j0;
        if (c20956e2 != null) {
            c20966j.f68203e = true;
        }
        c20966j.f68214p.f68302X = true;
        this.f68282b.m27777a(c20956e, c20956e2 != null ? EnumC21036y.LookaheadMeasurement : EnumC21036y.Measurement);
    }
}
