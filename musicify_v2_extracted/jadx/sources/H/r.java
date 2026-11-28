package H;

import I.C1250l0;
import I.C1251m;
import I.C1257p;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5475v0;
import p506z0.D1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r<S> implements InterfaceC1183q<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.C0<S> f5854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O0.c f5855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public O1.n f5856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f5857d = C4.f.h(new O1.l(0));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.K<S, D1<O1.l>> f5858e = F.W.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I.C0.a.C0066a f5859f;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, d2 = {"LH/r$b;", "S", "Lo1/Y;", "LH/r$c;", "animation"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b<S> extends p291o1.Y<c<S>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final I.C0<S>.a<O1.l, C1257p> f5861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC7000t0 f5862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final r<S> f5863c;

        public b(I.C0.a aVar, InterfaceC7000t0 interfaceC7000t0, r rVar) {
            this.f5861a = aVar;
            this.f5862b = interfaceC7000t0;
            this.f5863c = rVar;
        }

        @Override // p291o1.Y
        public final O0.i.c a() {
            c cVar = new c();
            cVar.f5864L = this.f5861a;
            cVar.f5865M = this.f5862b;
            cVar.f5866Q = this.f5863c;
            cVar.f5867T = C1155c.f5744a;
            return cVar;
        }

        @Override // p291o1.Y
        public final void c(O0.i.c cVar) {
            c cVar2 = (c) cVar;
            cVar2.f5864L = this.f5861a;
            cVar2.f5865M = this.f5862b;
            cVar2.f5866Q = this.f5863c;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.l.c(bVar.f5861a, this.f5861a) && kotlin.jvm.internal.l.c(bVar.f5862b, this.f5862b);
        }

        public final int hashCode() {
            int iHashCode = this.f5863c.hashCode() * 31;
            I.C0<S>.a<O1.l, C1257p> aVar = this.f5861a;
            return this.f5862b.hashCode() + ((iHashCode + (aVar != null ? aVar.hashCode() : 0)) * 31);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<S> extends U0 {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public I.C0<S>.a<O1.l, C1257p> f5864L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public InterfaceC7000t0 f5865M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public r<S> f5866Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f5867T;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c<S> f5868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p252m1.y0 f5869b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f5870c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(c<S> cVar, p252m1.y0 y0Var, long j10) {
                super(1);
                this.f5868a = cVar;
                this.f5869b = y0Var;
                this.f5870c = j10;
            }

            @Override // p308oi.l
            public final Unit invoke(m1.y0.a aVar) {
                O0.c cVar = this.f5868a.f5866Q.f5855b;
                p252m1.y0 y0Var = this.f5869b;
                m1.y0.a.j(aVar, y0Var, cVar.a((((long) y0Var.f65020b) & 4294967295L) | (((long) y0Var.f65019a) << 32), this.f5870c, O1.n.Ltr));
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<S>, I.E<O1.l>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c<S> f5871a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f5872b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(c<S> cVar, long j10) {
                super(1);
                this.f5871a = cVar;
                this.f5872b = j10;
            }

            @Override // p308oi.l
            public final I.E<O1.l> invoke(Object obj) {
                long j10;
                I.E<O1.l> eB;
                I.C0.b bVar = (I.C0.b) obj;
                Object objE = bVar.e();
                c<S> cVar = this.f5871a;
                if (kotlin.jvm.internal.l.c(objE, cVar.f5866Q.e())) {
                    j10 = O1.l.b(cVar.f5867T, C1155c.f5744a) ? this.f5872b : cVar.f5867T;
                } else {
                    D1<O1.l> d1D = cVar.f5866Q.f5858e.d((S) bVar.e());
                    j10 = d1D != null ? d1D.getValue().f14406a : 0L;
                }
                D1<O1.l> d1D2 = cVar.f5866Q.f5858e.d((S) bVar.b());
                long j11 = d1D2 != null ? d1D2.getValue().f14406a : 0L;
                a1 a1Var = (a1) cVar.f5865M.getValue();
                return (a1Var == null || (eB = a1Var.b(j10, j11)) == null) ? C1251m.e(0.0f, 400.0f, null, 5) : eB;
            }
        }

        /* JADX INFO: renamed from: H.r$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0061c extends kotlin.jvm.internal.n implements p308oi.l<S, O1.l> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c<S> f5873a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ long f5874b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0061c(c<S> cVar, long j10) {
                super(1);
                this.f5873a = cVar;
                this.f5874b = j10;
            }

            @Override // p308oi.l
            public final O1.l invoke(Object obj) {
                long j10;
                c<S> cVar = this.f5873a;
                if (kotlin.jvm.internal.l.c(obj, cVar.f5866Q.e())) {
                    j10 = O1.l.b(cVar.f5867T, C1155c.f5744a) ? this.f5874b : cVar.f5867T;
                } else {
                    D1<O1.l> d1D = cVar.f5866Q.f5858e.d(obj);
                    j10 = d1D != null ? d1D.getValue().f14406a : 0L;
                }
                return new O1.l(j10);
            }
        }

        public c() {
            throw null;
        }

        @Override // O0.i.c
        public final void l2() {
            this.f5867T = C1155c.f5744a;
        }

        @Override // p291o1.B
        public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
            long j11;
            p252m1.y0 y0VarZ = z10.z(j10);
            if (interfaceC5440d0.k0()) {
                j11 = (((long) y0VarZ.f65019a) << 32) | (((long) y0VarZ.f65020b) & 4294967295L);
            } else {
                I.C0<S>.a<O1.l, C1257p> aVar = this.f5864L;
                if (aVar == null) {
                    j11 = (((long) y0VarZ.f65019a) << 32) | (((long) y0VarZ.f65020b) & 4294967295L);
                    this.f5867T = j11;
                } else {
                    long j12 = (((long) y0VarZ.f65020b) & 4294967295L) | (((long) y0VarZ.f65019a) << 32);
                    I.C0.a.C0066a c0066aA = aVar.a(new b(this, j12), new C0061c(this, j12));
                    this.f5866Q.f5859f = c0066aA;
                    j11 = ((O1.l) c0066aA.getValue()).f14406a;
                    this.f5867T = ((O1.l) c0066aA.getValue()).f14406a;
                }
            }
            return interfaceC5440d0.G0((int) (j11 >> 32), (int) (4294967295L & j11), p042bi.y.f36259a, new a(this, y0VarZ, j11));
        }
    }

    public r(I.C0<S> c10, O0.c cVar, O1.n nVar) {
        this.f5854a = c10;
        this.f5855b = cVar;
        this.f5856c = nVar;
    }

    public static final long g(r rVar, long j10, long j11) {
        return rVar.f5855b.a(j10, j11, O1.n.Ltr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final long h(r rVar) {
        I.C0.a.C0066a c0066a = rVar.f5859f;
        return c0066a != null ? ((O1.l) c0066a.getValue()).f14406a : ((O1.l) rVar.f5857d.getValue()).f14406a;
    }

    @Override // H.InterfaceC1183q
    public final P0 a(int i10, C1250l0 c1250l0, p308oi.l lVar) {
        if (i10 == 0 || ((i10 == 4 && this.f5856c == O1.n.Ltr) || (i10 == 5 && this.f5856c == O1.n.Rtl))) {
            C1194w c1194w = new C1194w(this, lVar);
            I.T0 t9 = C1182p0.f5846a;
            return new P0(new f1((Q0) null, new c1(new I0(c1194w), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 1 || ((i10 == 4 && this.f5856c == O1.n.Rtl) || (i10 == 5 && this.f5856c == O1.n.Ltr))) {
            C1196x c1196x = new C1196x(this, 0, lVar);
            I.T0 t10 = C1182p0.f5846a;
            return new P0(new f1((Q0) null, new c1(new I0(c1196x), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 2) {
            C1198y c1198y = new C1198y(this, lVar);
            I.T0 t11 = C1182p0.f5846a;
            return new P0(new f1((Q0) null, new c1(new K0(c1198y), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 != 3) {
            return O0.f5679a;
        }
        C1200z c1200z = new C1200z(this, lVar);
        I.T0 t12 = C1182p0.f5846a;
        return new P0(new f1((Q0) null, new c1(new K0(c1200z), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
    }

    @Override // I.C0.b
    public final S b() {
        return this.f5854a.e().b();
    }

    @Override // H.InterfaceC1183q
    public final N0 c(int i10, C1250l0 c1250l0, p308oi.l lVar) {
        if (i10 == 0 || ((i10 == 4 && this.f5856c == O1.n.Ltr) || (i10 == 5 && this.f5856c == O1.n.Rtl))) {
            C1186s c1186s = new C1186s(this, lVar);
            I.T0 t9 = C1182p0.f5846a;
            return new N0(new f1((Q0) null, new c1(new F0(c1186s), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 1 || ((i10 == 4 && this.f5856c == O1.n.Rtl) || (i10 == 5 && this.f5856c == O1.n.Ltr))) {
            C1188t c1188t = new C1188t(this, lVar);
            I.T0 t10 = C1182p0.f5846a;
            return new N0(new f1((Q0) null, new c1(new F0(c1188t), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 == 2) {
            C1190u c1190u = new C1190u(this, lVar);
            I.T0 t11 = C1182p0.f5846a;
            return new N0(new f1((Q0) null, new c1(new H0(c1190u), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
        }
        if (i10 != 3) {
            return M0.f5674a;
        }
        C1192v c1192v = new C1192v(this, lVar);
        I.T0 t12 = C1182p0.f5846a;
        return new N0(new f1((Q0) null, new c1(new H0(c1192v), c1250l0), (X) null, (V0) null, (LinkedHashMap) null, 125));
    }

    @Override // I.C0.b
    public final S e() {
        return this.f5854a.e().e();
    }

    @Override // H.InterfaceC1183q
    public final C1154b0 f(C1154b0 c1154b0, b1 b1Var) {
        c1154b0.f5741d = b1Var;
        return c1154b0;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC5475v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p506z0.C0 f5860a;

        public a(boolean z10) {
            this.f5860a = C4.f.h(Boolean.valueOf(z10));
        }

        @Override // p252m1.InterfaceC5475v0
        public final Object q(O1.c cVar, Object obj) {
            return this;
        }
    }
}
