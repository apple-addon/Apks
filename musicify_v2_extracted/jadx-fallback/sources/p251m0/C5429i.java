package p251m0;

/* JADX INFO: renamed from: m0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5429i extends p251m0.AbstractC5427g implements p291o1.InterfaceC5565h {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p233l0.m1 f64704Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public p251m0.q f64705T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p233l0.l1 f64706U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f64707V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final p506z0.C0 f64708W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final I.C1231c<U0.c, I.C1257p> f64709X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final K.M0 f64710Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Nj.J0 f64711Z;

    /* JADX INFO: renamed from: m0.i$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", f = "AndroidTextFieldMagnifier.android.kt", l = {144}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f64712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f64713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p251m0.C5429i f64714c;

        /* JADX INFO: renamed from: m0.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0767a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p251m0.C5429i f64715a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f64716b;

            public C0767a(p251m0.C5429i r1, Nj.G r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f64715a = r1
                    r0.f64716b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                    r8 = this;
                    U0.c r9 = (U0.c) r9
                    long r0 = r9.f21743a
                    m0.i r9 = r8.f64715a
                    I.c<U0.c, I.p> r2 = r9.f64709X
                    java.lang.Object r2 = r2.d()
                    U0.c r2 = (U0.c) r2
                    long r2 = r2.f21743a
                    r4 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                    long r2 = r2 & r4
                    r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
                    int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                    I.c<U0.c, I.p> r3 = r9.f64709X
                    if (r2 == 0) goto L54
                    long r4 = r4 & r0
                    int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                    if (r2 == 0) goto L54
                    java.lang.Object r2 = r3.d()
                    U0.c r2 = (U0.c) r2
                    long r4 = r2.f21743a
                    r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
                    long r4 = r4 & r6
                    int r2 = (int) r4
                    float r2 = java.lang.Float.intBitsToFloat(r2)
                    long r4 = r0 & r6
                    int r4 = (int) r4
                    float r4 = java.lang.Float.intBitsToFloat(r4)
                    int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r2 != 0) goto L45
                    goto L54
                L45:
                    m0.h r10 = new m0.h
                    r2 = 0
                    r10.<init>(r9, r0, r2)
                    Nj.G r8 = r8.f64716b
                    r9 = 3
                    Nj.C1699g.c(r8, r2, r2, r10, r9)
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
                L54:
                    U0.c r8 = new U0.c
                    r8.<init>(r0)
                    java.lang.Object r8 = r3.e(r8, r10)
                    fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
                    if (r8 != r9) goto L62
                    return r8
                L62:
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }
        }

        public a(p251m0.C5429i r1, kotlin.coroutines.Continuation<? super p251m0.C5429i.a> r2) {
                r0 = this;
                r0.f64714c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                m0.i$a r0 = new m0.i$a
                m0.i r1 = r1.f64714c
                r0.<init>(r1, r3)
                r0.f64713b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                m0.i$a r0 = (p251m0.C5429i.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f64712a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L36
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f64713b
                Nj.G r6 = (Nj.G) r6
                bb.b r1 = new bb.b
                m0.i r3 = r5.f64714c
                r4 = 6
                r1.<init>(r3, r4)
                Qj.m0 r1 = C4.f.l(r1)
                m0.i$a$a r4 = new m0.i$a$a
                r4.<init>(r3, r6)
                r5.f64712a = r2
                java.lang.Object r5 = r1.collect(r4, r5)
                if (r5 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C5429i(p233l0.m1 r19, p251m0.q r20, p233l0.l1 r21, boolean r22) {
            r18 = this;
            r0 = r18
            r0.<init>()
            r1 = r19
            r0.f64704Q = r1
            r1 = r20
            r0.f64705T = r1
            r1 = r21
            r0.f64706U = r1
            r1 = r22
            r0.f64707V = r1
            O1.l r1 = new O1.l
            r2 = 0
            r1.<init>(r2)
            z0.C0 r1 = C4.f.h(r1)
            r0.f64708W = r1
            I.c r2 = new I.c
            l0.m1 r3 = r0.f64704Q
            m0.q r4 = r0.f64705T
            l0.l1 r5 = r0.f64706U
            java.lang.Object r1 = r1.getValue()
            O1.l r1 = (O1.l) r1
            long r6 = r1.f14406a
            long r3 = p251m0.C5426f.a(r3, r4, r5, r6)
            U0.c r1 = new U0.c
            r1.<init>(r3)
            I.T0 r3 = p311p0.X.f67569b
            long r4 = p311p0.X.f67570c
            U0.c r6 = new U0.c
            r6.<init>(r4)
            r4 = 8
            r2.<init>(r1, r3, r6, r4)
            r0.f64709X = r2
            K.M0 r7 = new K.M0
            bb.a r8 = new bb.a
            r1 = 4
            r8.<init>(r0, r1)
            S.Q r9 = new S.Q
            r1 = 5
            r9.<init>(r0, r1)
            w1.K<oi.a<U0.c>> r1 = K.N0.f9509a
            K.e1 r17 = K.e1.f9657a
            r15 = 2143289344(0x7fc00000, float:NaN)
            r16 = 1
            r10 = 2143289344(0x7fc00000, float:NaN)
            r11 = 1
            r12 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r14 = 2143289344(0x7fc00000, float:NaN)
            r7.<init>(r8, r9, r10, r11, r12, r14, r15, r16, r17)
            r0.r2(r7)
            r0.f64710Y = r7
            return
    }

    @Override // p251m0.AbstractC5427g, p291o1.G0
    public final void I0(p447w1.L r1) {
            r0 = this;
            K.M0 r0 = r0.f64710Y
            r0.I0(r1)
            return
    }

    @Override // p251m0.AbstractC5427g, p291o1.r
    public final void i(p291o1.H r1) {
            r0 = this;
            r1.Z1()
            K.M0 r0 = r0.f64710Y
            r0.i(r1)
            return
    }

    @Override // O0.i.c
    public final void j2() {
            r0 = this;
            r0.v2()
            return
    }

    @Override // p251m0.AbstractC5427g, p252m1.InterfaceC5458m0
    public final void m(p291o1.AbstractC5558d0 r1) {
            r0 = this;
            K.M0 r0 = r0.f64710Y
            r0.m(r1)
            return
    }

    @Override // p251m0.AbstractC5427g
    public final void u2(p233l0.m1 r5, p251m0.q r6, p233l0.l1 r7, boolean r8) {
            r4 = this;
            l0.m1 r0 = r4.f64704Q
            m0.q r1 = r4.f64705T
            l0.l1 r2 = r4.f64706U
            boolean r3 = r4.f64707V
            r4.f64704Q = r5
            r4.f64705T = r6
            r4.f64706U = r7
            r4.f64707V = r8
            boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
            if (r5 == 0) goto L26
            boolean r5 = kotlin.jvm.internal.l.c(r6, r1)
            if (r5 == 0) goto L26
            boolean r5 = kotlin.jvm.internal.l.c(r7, r2)
            if (r5 == 0) goto L26
            if (r8 == r3) goto L25
            goto L26
        L25:
            return
        L26:
            r4.v2()
            return
    }

    public final void v2() {
            r4 = this;
            Nj.J0 r0 = r4.f64711Z
            r1 = 0
            if (r0 == 0) goto L8
            r0.a(r1)
        L8:
            r4.f64711Z = r1
            w1.K<oi.a<U0.c>> r0 = K.N0.f9509a
            Nj.G r0 = r4.f2()
            m0.i$a r2 = new m0.i$a
            r2.<init>(r4, r1)
            r3 = 3
            Nj.J0 r0 = Nj.C1699g.c(r0, r1, r1, r2, r3)
            r4.f64711Z = r0
            return
    }
}
