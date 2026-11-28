package p291o1;

import E1.C1059s;
import F.G;
import O0.i;
import O1.j;
import V0.C2543i;
import V0.C2544j;
import V0.C2558y;
import V0.InterfaceC2557x;
import V0.M;
import Y0.e;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p252m1.AbstractC5433a;
import p252m1.C5443f;
import p252m1.H0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5439d;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C extends AbstractC5558d0 {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final C2543i f66452D0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public O1.a f66453A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public a f66454B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public C5443f f66455C0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public B f66456z0;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends N {
        public a() {
            super(C.this);
        }

        @Override // p291o1.L
        public final int e0(AbstractC5433a abstractC5433a) {
            int iB = C1059s.b(this, abstractC5433a);
            this.f66576W.h(iB, abstractC5433a);
            return iB;
        }

        @Override // p252m1.InterfaceC5472u
        public final int f(int i10) {
            C c10 = C.this;
            B b10 = c10.f66456z0;
            AbstractC5558d0 abstractC5558d0 = c10.f66711U;
            l.d(abstractC5558d0);
            N nL1 = abstractC5558d0.l1();
            l.d(nL1);
            return b10.n(this, nL1, i10);
        }

        @Override // p252m1.InterfaceC5472u
        public final int o(int i10) {
            C c10 = C.this;
            B b10 = c10.f66456z0;
            AbstractC5558d0 abstractC5558d0 = c10.f66711U;
            l.d(abstractC5558d0);
            N nL1 = abstractC5558d0.l1();
            l.d(nL1);
            return b10.k(this, nL1, i10);
        }

        @Override // p252m1.InterfaceC5472u
        public final int v(int i10) {
            C c10 = C.this;
            B b10 = c10.f66456z0;
            AbstractC5558d0 abstractC5558d0 = c10.f66711U;
            l.d(abstractC5558d0);
            N nL1 = abstractC5558d0.l1();
            l.d(nL1);
            return b10.h(this, nL1, i10);
        }

        @Override // p252m1.InterfaceC5472u
        public final int x(int i10) {
            C c10 = C.this;
            B b10 = c10.f66456z0;
            AbstractC5558d0 abstractC5558d0 = c10.f66711U;
            l.d(abstractC5558d0);
            N nL1 = abstractC5558d0.l1();
            l.d(nL1);
            return b10.s(this, nL1, i10);
        }

        @Override // p252m1.Z
        public final y0 z(long j10) {
            Z(j10);
            O1.a aVar = new O1.a(j10);
            C c10 = C.this;
            c10.f66453A0 = aVar;
            B b10 = c10.f66456z0;
            AbstractC5558d0 abstractC5558d0 = c10.f66711U;
            l.d(abstractC5558d0);
            N nL1 = abstractC5558d0.l1();
            l.d(nL1);
            N.S0(this, b10.o(this, nL1, j10));
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC5436b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC5436b0 f66458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f66459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f66460c;

        public b(InterfaceC5436b0 interfaceC5436b0, C c10) {
            this.f66458a = interfaceC5436b0;
            a aVar = c10.f66454B0;
            l.d(aVar);
            this.f66459b = aVar.f65019a;
            a aVar2 = c10.f66454B0;
            l.d(aVar2);
            this.f66460c = aVar2.f65020b;
        }

        @Override // p252m1.InterfaceC5436b0
        public final int e() {
            return this.f66460c;
        }

        @Override // p252m1.InterfaceC5436b0
        public final int g() {
            return this.f66459b;
        }

        @Override // p252m1.InterfaceC5436b0
        public final Map<AbstractC5433a, Integer> j() {
            return this.f66458a.j();
        }

        @Override // p252m1.InterfaceC5436b0
        public final void n() {
            this.f66458a.n();
        }

        @Override // p252m1.InterfaceC5436b0
        public final p308oi.l<H0, Unit> o() {
            return this.f66458a.o();
        }
    }

    static {
        C2543i c2543iA = C2544j.a();
        c2543iA.c(C2558y.f23309g);
        c2543iA.p(1.0f);
        c2543iA.i(1);
        f66452D0 = c2543iA;
    }

    public C(E e10, B b10) {
        super(e10);
        this.f66456z0 = b10;
        this.f66454B0 = e10.f66495j != null ? new a() : null;
        this.f66455C0 = (b10.g().f14369c & 512) != 0 ? new C5443f(this, (InterfaceC5439d) b10) : null;
    }

    @Override // p291o1.AbstractC5558d0
    public final void Q1(InterfaceC2557x interfaceC2557x, e eVar) {
        AbstractC5558d0 abstractC5558d0;
        AbstractC5558d0 abstractC5558d1 = this.f66711U;
        l.d(abstractC5558d1);
        abstractC5558d1.Y0(interfaceC2557x, eVar);
        if (!I.a(this.f66708M).getShowLayoutBounds() || (abstractC5558d0 = this.f66711U) == null) {
            return;
        }
        if (O1.l.b(this.f65021c, abstractC5558d0.f65021c) && j.b(abstractC5558d0.f66721e0, 0L)) {
            return;
        }
        long j10 = this.f65021c;
        interfaceC2557x.c(0.5f, 0.5f, ((int) (j10 >> 32)) - 0.5f, ((int) (j10 & 4294967295L)) - 0.5f, f66452D0);
    }

    @Override // p291o1.AbstractC5558d0, p252m1.y0
    public final void W(long j10, float f10, e eVar) {
        super.W(j10, f10, eVar);
        j2();
    }

    @Override // p291o1.AbstractC5558d0, p252m1.y0
    public final void X(long j10, float f10, p308oi.l<? super M, Unit> lVar) {
        super.X(j10, f10, lVar);
        j2();
    }

    @Override // p291o1.L
    public final int e0(AbstractC5433a abstractC5433a) {
        a aVar = this.f66454B0;
        if (aVar == null) {
            return C1059s.b(this, abstractC5433a);
        }
        G<AbstractC5433a> g10 = aVar.f66576W;
        int iA = g10.a(abstractC5433a);
        if (iA >= 0) {
            return g10.f3522c[iA];
        }
        return Integer.MIN_VALUE;
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int i10) {
        C5443f c5443f = this.f66455C0;
        if (c5443f != null) {
            InterfaceC5439d interfaceC5439d = c5443f.f64969b;
            AbstractC5558d0 abstractC5558d0 = this.f66711U;
            l.d(abstractC5558d0);
            return interfaceC5439d.S1(c5443f, abstractC5558d0, i10);
        }
        B b10 = this.f66456z0;
        AbstractC5558d0 abstractC5558d1 = this.f66711U;
        l.d(abstractC5558d1);
        return b10.n(this, abstractC5558d1, i10);
    }

    @Override // p291o1.AbstractC5558d0
    public final void g1() {
        if (this.f66454B0 == null) {
            this.f66454B0 = new a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    public final void j2() {
        boolean z10;
        if (this.f66553k) {
            return;
        }
        I1();
        AbstractC5558d0 abstractC5558d0 = this.f66711U;
        l.d(abstractC5558d0);
        C5443f c5443f = this.f66455C0;
        if (c5443f != null) {
            l.d(this.f66454B0);
            if (c5443f.f64970c) {
                z10 = false;
            } else {
                long j10 = this.f65021c;
                a aVar = this.f66454B0;
                if (O1.l.a(j10, aVar != null ? new O1.l(aVar.V0()) : null)) {
                    long j11 = abstractC5558d0.f65021c;
                    N nL1 = abstractC5558d0.l1();
                    if (O1.l.a(j11, nL1 != null ? new O1.l(nL1.V0()) : null)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            }
            abstractC5558d0.f66709Q = z10;
        }
        abstractC5558d0.l = this.l;
        w0().n();
        abstractC5558d0.l = false;
        abstractC5558d0.f66709Q = false;
    }

    public final void k2(B b10) {
        if (!b10.equals(this.f66456z0)) {
            if ((b10.g().f14369c & 512) != 0) {
                InterfaceC5439d interfaceC5439d = (InterfaceC5439d) b10;
                C5443f c5443f = this.f66455C0;
                if (c5443f != null) {
                    c5443f.f64969b = interfaceC5439d;
                } else {
                    c5443f = new C5443f(this, interfaceC5439d);
                }
                this.f66455C0 = c5443f;
            } else {
                this.f66455C0 = null;
            }
        }
        this.f66456z0 = b10;
    }

    @Override // p291o1.AbstractC5558d0
    public final N l1() {
        return this.f66454B0;
    }

    @Override // p291o1.AbstractC5558d0
    public final i.c n1() {
        return this.f66456z0.g();
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int i10) {
        C5443f c5443f = this.f66455C0;
        if (c5443f != null) {
            InterfaceC5439d interfaceC5439d = c5443f.f64969b;
            AbstractC5558d0 abstractC5558d0 = this.f66711U;
            l.d(abstractC5558d0);
            return interfaceC5439d.N1(c5443f, abstractC5558d0, i10);
        }
        B b10 = this.f66456z0;
        AbstractC5558d0 abstractC5558d1 = this.f66711U;
        l.d(abstractC5558d1);
        return b10.k(this, abstractC5558d1, i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int i10) {
        C5443f c5443f = this.f66455C0;
        if (c5443f != null) {
            InterfaceC5439d interfaceC5439d = c5443f.f64969b;
            AbstractC5558d0 abstractC5558d0 = this.f66711U;
            l.d(abstractC5558d0);
            return interfaceC5439d.G(c5443f, abstractC5558d0, i10);
        }
        B b10 = this.f66456z0;
        AbstractC5558d0 abstractC5558d1 = this.f66711U;
        l.d(abstractC5558d1);
        return b10.h(this, abstractC5558d1, i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int i10) {
        C5443f c5443f = this.f66455C0;
        if (c5443f != null) {
            InterfaceC5439d interfaceC5439d = c5443f.f64969b;
            AbstractC5558d0 abstractC5558d0 = this.f66711U;
            l.d(abstractC5558d0);
            return interfaceC5439d.D1(c5443f, abstractC5558d0, i10);
        }
        B b10 = this.f66456z0;
        AbstractC5558d0 abstractC5558d1 = this.f66711U;
        l.d(abstractC5558d1);
        return b10.s(this, abstractC5558d1, i10);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    @Override // p252m1.Z
    public final y0 z(long j10) {
        InterfaceC5436b0 interfaceC5436b0O;
        boolean z10;
        O1.a aVar;
        if (this.f66710T) {
            O1.a aVar2 = this.f66453A0;
            if (aVar2 == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            j10 = aVar2.f14391a;
        }
        Z(j10);
        C5443f c5443f = this.f66455C0;
        if (c5443f != null) {
            InterfaceC5439d interfaceC5439d = c5443f.f64969b;
            a aVar3 = c5443f.f64968a.f66454B0;
            l.d(aVar3);
            InterfaceC5436b0 interfaceC5436b0W0 = aVar3.w0();
            interfaceC5436b0W0.g();
            interfaceC5436b0W0.e();
            boolean z11 = interfaceC5439d.l1() || (aVar = this.f66453A0) == null || j10 != aVar.f14391a;
            c5443f.f64970c = z11;
            if (!z11) {
                AbstractC5558d0 abstractC5558d0 = this.f66711U;
                l.d(abstractC5558d0);
                abstractC5558d0.f66710T = true;
            }
            l.d(this.f66711U);
            interfaceC5436b0O = interfaceC5439d.O();
            AbstractC5558d0 abstractC5558d1 = this.f66711U;
            l.d(abstractC5558d1);
            abstractC5558d1.f66710T = false;
            int iG = interfaceC5436b0O.g();
            a aVar4 = this.f66454B0;
            l.d(aVar4);
            if (iG == aVar4.f65019a) {
                int iE = interfaceC5436b0O.e();
                a aVar5 = this.f66454B0;
                l.d(aVar5);
                z10 = iE == aVar5.f65020b;
            }
            if (!c5443f.f64970c) {
                AbstractC5558d0 abstractC5558d2 = this.f66711U;
                l.d(abstractC5558d2);
                long j11 = abstractC5558d2.f65021c;
                AbstractC5558d0 abstractC5558d3 = this.f66711U;
                l.d(abstractC5558d3);
                N nL1 = abstractC5558d3.l1();
                if (O1.l.a(j11, nL1 != null ? new O1.l(nL1.V0()) : null) && !z10) {
                    interfaceC5436b0O = new b(interfaceC5436b0O, this);
                }
            }
        } else {
            B b10 = this.f66456z0;
            AbstractC5558d0 abstractC5558d4 = this.f66711U;
            l.d(abstractC5558d4);
            interfaceC5436b0O = b10.o(this, abstractC5558d4, j10);
        }
        X1(interfaceC5436b0O);
        G1();
        return this;
    }
}
