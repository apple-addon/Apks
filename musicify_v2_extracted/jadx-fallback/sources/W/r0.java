package W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends O0.i.c implements p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public p445vi.m f24568L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public W.o0 f24569M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.D0 f24570Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f24571T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public p447w1.C6559n f24572U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final F7.r f24573V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Aa.a f24574W;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.foundation.lazy.layout.LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2", f = "LazyLayoutSemantics.kt", l = {213}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ W.r0 f24576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f24577c;

        public a(W.r0 r1, int r2, kotlin.coroutines.Continuation<? super W.r0.a> r3) {
                r0 = this;
                r0.f24576b = r1
                r0.f24577c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                W.r0$a r2 = new W.r0$a
                W.r0 r0 = r1.f24576b
                int r1 = r1.f24577c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                W.r0$a r0 = (W.r0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f24575a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L27
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                W.r0 r4 = r3.f24576b
                W.o0 r4 = r4.f24569M
                r3.f24575a = r2
                int r1 = r3.f24577c
                java.lang.Object r3 = r4.d(r1, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public r0(p445vi.m r1, W.o0 r2, O.D0 r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f24568L = r1
            r0.f24569M = r2
            r0.f24570Q = r3
            r0.f24571T = r4
            F7.r r1 = new F7.r
            r2 = 3
            r1.<init>(r0, r2)
            r0.f24573V = r1
            r0.r2()
            return
    }

    @Override // p291o1.G0
    public final void I0(p447w1.L r6) {
            r5 = this;
            p447w1.H.r(r6)
            w1.K<oi.l<java.lang.Object, java.lang.Integer>> r0 = p447w1.D.f80062M
            F7.r r1 = r5.f24573V
            r6.d(r0, r1)
            O.D0 r0 = r5.f24570Q
            O.D0 r1 = O.D0.Vertical
            r2 = 0
            java.lang.String r3 = "scrollAxisRange"
            if (r0 != r1) goto L27
            w1.n r0 = r5.f24572U
            if (r0 == 0) goto L23
            w1.K<w1.n> r1 = p447w1.D.f80086v
            vi.l<java.lang.Object>[] r3 = p447w1.H.f80111a
            r4 = 13
            r3 = r3[r4]
            r6.d(r1, r0)
            goto L36
        L23:
            kotlin.jvm.internal.l.m(r3)
            throw r2
        L27:
            w1.n r0 = r5.f24572U
            if (r0 == 0) goto L6b
            w1.K<w1.n> r1 = p447w1.D.f80085u
            vi.l<java.lang.Object>[] r3 = p447w1.H.f80111a
            r4 = 12
            r3 = r3[r4]
            r6.d(r1, r0)
        L36:
            Aa.a r0 = r5.f24574W
            if (r0 == 0) goto L44
            w1.K<w1.a<oi.l<java.lang.Integer, java.lang.Boolean>>> r1 = p447w1.C6561p.f80158f
            w1.a r3 = new w1.a
            r3.<init>(r2, r0)
            r6.d(r1, r3)
        L44:
            F7.v r0 = new F7.v
            r1 = 2
            r0.<init>(r5, r1)
            w1.K<w1.a<oi.l<java.util.List<java.lang.Float>, java.lang.Boolean>>> r1 = p447w1.C6561p.f80152C
            w1.a r3 = new w1.a
            w1.G r4 = new w1.G
            r4.<init>(r0)
            r3.<init>(r2, r4)
            r6.d(r1, r3)
            W.o0 r5 = r5.f24569M
            w1.d r5 = r5.c()
            w1.K<w1.d> r0 = p447w1.D.f80071f
            vi.l<java.lang.Object>[] r1 = p447w1.H.f80111a
            r2 = 23
            r1 = r1[r2]
            r6.d(r0, r5)
            return
        L6b:
            kotlin.jvm.internal.l.m(r3)
            throw r2
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final void r2() {
            r4 = this;
            w1.n r0 = new w1.n
            O4.A r1 = new O4.A
            r2 = 2
            r1.<init>(r4, r2)
            O4.B r2 = new O4.B
            r3 = 3
            r2.<init>(r4, r3)
            r0.<init>(r1, r2)
            r4.f24572U = r0
            boolean r0 = r4.f24571T
            if (r0 == 0) goto L1e
            Aa.a r0 = new Aa.a
            r1 = 4
            r0.<init>(r4, r1)
            goto L1f
        L1e:
            r0 = 0
        L1f:
            r4.f24574W = r0
            return
    }
}
