package H;

import I.C1257p;
import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L0 extends U0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public I.C0<EnumC1176m0> f5639L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public I.C0<EnumC1176m0>.a<O1.l, C1257p> f5640M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public I.C0<EnumC1176m0>.a<O1.j, C1257p> f5641Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public I.C0<EnumC1176m0>.a<O1.j, C1257p> f5642T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public M0 f5643U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public O0 f5644V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public p308oi.a<Boolean> f5645W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public T0 f5646X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f5647Y = W.f5706a;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public O0.c f5648Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final i f5649a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final j f5650b0;

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5651a;

        static {
            int[] iArr = new int[EnumC1176m0.values().length];
            try {
                iArr[EnumC1176m0.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1176m0.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1176m0.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f5651a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5652a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p252m1.y0 y0Var) {
            super(1);
            this.f5652a = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            aVar.h(this.f5652a, 0, 0, 0.0f);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f5655c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<V0.M, Unit> f5656d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(p252m1.y0 y0Var, long j10, long j11, p308oi.l<? super V0.M, Unit> lVar) {
            super(1);
            this.f5653a = y0Var;
            this.f5654b = j10;
            this.f5655c = j11;
            this.f5656d = lVar;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            long j10 = this.f5654b;
            long j11 = this.f5655c;
            aVar.o(this.f5653a, ((int) (j10 >> 32)) + ((int) (j11 >> 32)), ((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)), 0.0f, this.f5656d);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0 f5657a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p252m1.y0 y0Var) {
            super(1);
            this.f5657a = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            aVar.h(this.f5657a, 0, 0, 0.0f);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.l<EnumC1176m0, O1.l> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5659b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j10) {
            super(1);
            this.f5659b = j10;
        }

        @Override // p308oi.l
        public final O1.l invoke(EnumC1176m0 enumC1176m0) {
            p308oi.l<O1.l, O1.l> lVar;
            p308oi.l<O1.l, O1.l> lVar2;
            L0 l10 = L0.this;
            l10.getClass();
            int i10 = a.f5651a[enumC1176m0.ordinal()];
            long j10 = this.f5659b;
            if (i10 != 1) {
                if (i10 == 2) {
                    X x10 = l10.f5643U.a().f5794c;
                    if (x10 != null && (lVar = x10.f5708b) != null) {
                        j10 = lVar.invoke(new O1.l(j10)).f14406a;
                    }
                } else {
                    if (i10 != 3) {
                        throw new p020ai.n();
                    }
                    X x11 = l10.f5644V.a().f5794c;
                    if (x11 != null && (lVar2 = x11.f5708b) != null) {
                        j10 = lVar2.invoke(new O1.l(j10)).f14406a;
                    }
                }
            }
            return new O1.l(j10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<EnumC1176m0>, I.E<O1.j>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f5660a = new f(1);

        @Override // p308oi.l
        public final I.E<O1.j> invoke(I.C0.b<EnumC1176m0> bVar) {
            return C1182p0.f5848c;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.l<EnumC1176m0, O1.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5662b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j10) {
            super(1);
            this.f5662b = j10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x006a  */
        @Override // p308oi.l
        public final O1.j invoke(EnumC1176m0 enumC1176m0) {
            long jC;
            int i10;
            EnumC1176m0 enumC1176m1 = enumC1176m0;
            L0 l10 = L0.this;
            if (l10.f5648Z == null || l10.r2() == null || kotlin.jvm.internal.l.c(l10.f5648Z, l10.r2()) || (i10 = a.f5651a[enumC1176m1.ordinal()]) == 1 || i10 == 2) {
                jC = 0;
            } else {
                if (i10 != 3) {
                    throw new p020ai.n();
                }
                X x10 = l10.f5644V.a().f5794c;
                if (x10 != null) {
                    long j10 = this.f5662b;
                    long j11 = x10.f5708b.invoke(new O1.l(j10)).f14406a;
                    O0.c cVarR2 = l10.r2();
                    kotlin.jvm.internal.l.d(cVarR2);
                    O1.n nVar = O1.n.Ltr;
                    long jA = cVarR2.a(j10, j11, nVar);
                    O0.c cVar = l10.f5648Z;
                    kotlin.jvm.internal.l.d(cVar);
                    jC = O1.j.c(jA, cVar.a(j10, j11, nVar));
                } else {
                    jC = 0;
                }
            }
            return new O1.j(jC);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.l<EnumC1176m0, O1.j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f5664b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j10) {
            super(1);
            this.f5664b = j10;
        }

        /* JADX WARN: Type inference failed for: r8v11, types: [kotlin.jvm.internal.n, oi.l] */
        /* JADX WARN: Type inference failed for: r8v8, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p308oi.l
        public final O1.j invoke(EnumC1176m0 enumC1176m0) {
            EnumC1176m0 enumC1176m1 = enumC1176m0;
            L0 l10 = L0.this;
            c1 c1Var = l10.f5643U.a().f5793b;
            long j10 = this.f5664b;
            long j11 = 0;
            long j12 = c1Var != null ? ((O1.j) c1Var.f5779a.invoke(new O1.l(j10))).f14400a : 0L;
            c1 c1Var2 = l10.f5644V.a().f5793b;
            long j13 = c1Var2 != null ? ((O1.j) c1Var2.f5779a.invoke(new O1.l(j10))).f14400a : 0L;
            int i10 = a.f5651a[enumC1176m1.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    j11 = j12;
                } else {
                    if (i10 != 3) {
                        throw new p020ai.n();
                    }
                    j11 = j13;
                }
            }
            return new O1.j(j11);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<EnumC1176m0>, I.E<O1.l>> {
        public i() {
            super(1);
        }

        @Override // p308oi.l
        public final I.E<O1.l> invoke(I.C0.b<EnumC1176m0> bVar) {
            I.C0.b<EnumC1176m0> bVar2 = bVar;
            EnumC1176m0 enumC1176m0 = EnumC1176m0.PreEnter;
            EnumC1176m0 enumC1176m1 = EnumC1176m0.Visible;
            boolean zD = bVar2.d(enumC1176m0, enumC1176m1);
            I.E<O1.l> e10 = null;
            L0 l10 = L0.this;
            if (zD) {
                X x10 = l10.f5643U.a().f5794c;
                if (x10 != null) {
                    e10 = x10.f5709c;
                }
            } else if (bVar2.d(enumC1176m1, EnumC1176m0.PostExit)) {
                X x11 = l10.f5644V.a().f5794c;
                if (x11 != null) {
                    e10 = x11.f5709c;
                }
            } else {
                e10 = C1182p0.f5849d;
            }
            return e10 == null ? C1182p0.f5849d : e10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.l<I.C0.b<EnumC1176m0>, I.E<O1.j>> {
        public j() {
            super(1);
        }

        @Override // p308oi.l
        public final I.E<O1.j> invoke(I.C0.b<EnumC1176m0> bVar) {
            I.C0.b<EnumC1176m0> bVar2 = bVar;
            EnumC1176m0 enumC1176m0 = EnumC1176m0.PreEnter;
            EnumC1176m0 enumC1176m1 = EnumC1176m0.Visible;
            boolean zD = bVar2.d(enumC1176m0, enumC1176m1);
            L0 l10 = L0.this;
            if (zD) {
                c1 c1Var = l10.f5643U.a().f5793b;
                return c1Var != null ? c1Var.f5780b : C1182p0.f5848c;
            }
            if (!bVar2.d(enumC1176m1, EnumC1176m0.PostExit)) {
                return C1182p0.f5848c;
            }
            c1 c1Var2 = l10.f5644V.a().f5793b;
            return c1Var2 != null ? c1Var2.f5780b : C1182p0.f5848c;
        }
    }

    public L0(I.C0<EnumC1176m0> c10, I.C0<EnumC1176m0>.a<O1.l, C1257p> aVar, I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar2, I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar3, M0 m10, O0 o10, p308oi.a<Boolean> aVar4, T0 t9) {
        this.f5639L = c10;
        this.f5640M = aVar;
        this.f5641Q = aVar2;
        this.f5642T = aVar3;
        this.f5643U = m10;
        this.f5644V = o10;
        this.f5645W = aVar4;
        this.f5646X = t9;
        O1.b.b(0, 0, 15);
        this.f5649a0 = new i();
        this.f5650b0 = new j();
    }

    @Override // O0.i.c
    public final void j2() {
        this.f5647Y = W.f5706a;
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, p252m1.Z z10, long j10) {
        I.C0.a.C0066a c0066aA;
        long j11;
        long j12;
        if (this.f5639L.f6558a.f6712b.getValue() == this.f5639L.f6561d.getValue()) {
            this.f5648Z = null;
        } else if (this.f5648Z == null) {
            O0.c cVarR2 = r2();
            if (cVarR2 == null) {
                cVarR2 = O0.c.a.f14339a;
            }
            this.f5648Z = cVarR2;
        }
        boolean zK0 = interfaceC5440d0.k0();
        p042bi.y yVar = p042bi.y.f36259a;
        if (zK0) {
            p252m1.y0 y0VarZ = z10.z(j10);
            long j13 = (((long) y0VarZ.f65019a) << 32) | (((long) y0VarZ.f65020b) & 4294967295L);
            this.f5647Y = j13;
            return interfaceC5440d0.G0((int) (j13 >> 32), (int) (j13 & 4294967295L), yVar, new b(y0VarZ));
        }
        if (!this.f5645W.invoke().booleanValue()) {
            p252m1.y0 y0VarZ2 = z10.z(j10);
            return interfaceC5440d0.G0(y0VarZ2.f65019a, y0VarZ2.f65020b, yVar, new d(y0VarZ2));
        }
        C1187s0 c1187s0A = this.f5646X.a();
        p252m1.y0 y0VarZ3 = z10.z(j10);
        long j14 = (((long) y0VarZ3.f65019a) << 32) | (((long) y0VarZ3.f65020b) & 4294967295L);
        long j15 = !O1.l.b(this.f5647Y, W.f5706a) ? this.f5647Y : j14;
        I.C0<EnumC1176m0>.a<O1.l, C1257p> aVar = this.f5640M;
        if (aVar != null) {
            c0066aA = aVar.a(this.f5649a0, new e(j15));
        } else {
            c0066aA = null;
        }
        if (c0066aA != null) {
            j14 = ((O1.l) c0066aA.getValue()).f14406a;
        }
        long jD = O1.b.d(j10, j14);
        I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar2 = this.f5641Q;
        long jA = 0;
        if (aVar2 != null) {
            j11 = ((O1.j) aVar2.a(f.f5660a, new g(j15)).getValue()).f14400a;
        } else {
            j11 = 0;
        }
        I.C0<EnumC1176m0>.a<O1.j, C1257p> aVar3 = this.f5642T;
        if (aVar3 != null) {
            j12 = ((O1.j) aVar3.a(this.f5650b0, new h(j15)).getValue()).f14400a;
        } else {
            j12 = 0;
        }
        O0.c cVar = this.f5648Z;
        if (cVar != null) {
            jA = cVar.a(j15, jD, O1.n.Ltr);
        }
        return interfaceC5440d0.G0((int) (jD >> 32), (int) (jD & 4294967295L), yVar, new c(y0VarZ3, O1.j.d(jA, j12), j11, c1187s0A));
    }

    public final O0.c r2() {
        O0.c cVar;
        O0.c cVar2;
        if (this.f5639L.e().d(EnumC1176m0.PreEnter, EnumC1176m0.Visible)) {
            X x10 = this.f5643U.a().f5794c;
            if (x10 != null && (cVar2 = x10.f5707a) != null) {
                return cVar2;
            }
            X x11 = this.f5644V.a().f5794c;
            if (x11 != null) {
                return x11.f5707a;
            }
            return null;
        }
        X x12 = this.f5644V.a().f5794c;
        if (x12 != null && (cVar = x12.f5707a) != null) {
            return cVar;
        }
        X x13 = this.f5643U.a().f5794c;
        if (x13 != null) {
            return x13.f5707a;
        }
        return null;
    }
}
