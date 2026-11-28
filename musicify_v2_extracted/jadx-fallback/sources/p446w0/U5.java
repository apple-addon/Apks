package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U5 extends O0.i.c implements p291o1.B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public Q.k f78645L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f78646M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public I.E<java.lang.Float> f78647Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f78648T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public I.C1231c<java.lang.Float, I.C1255o> f78649U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public I.C1231c<java.lang.Float, I.C1255o> f78650V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public float f78651W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public float f78652X;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.ThumbNode$measure$1", f = "Switch.kt", l = {272}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.U5 f78654b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f78655c;

        public a(p446w0.U5 r1, float r2, kotlin.coroutines.Continuation<? super w0.U5.a> r3) {
                r0 = this;
                r0.f78654b = r1
                r0.f78655c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                w0.U5$a r2 = new w0.U5$a
                w0.U5 r0 = r1.f78654b
                float r1 = r1.f78655c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.U5$a r0 = (w0.U5.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f78653a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L3d
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                w0.U5 r10 = r9.f78654b
                I.c<java.lang.Float, I.o> r3 = r10.f78650V
                if (r3 == 0) goto L3f
                java.lang.Float r4 = new java.lang.Float
                float r1 = r9.f78655c
                r4.<init>(r1)
                boolean r1 = r10.f78648T
                if (r1 == 0) goto L2d
                I.j0<java.lang.Float> r10 = p446w0.C6503t5.f79777f
            L2b:
                r5 = r10
                goto L30
            L2d:
                I.E<java.lang.Float> r10 = r10.f78647Q
                goto L2b
            L30:
                r9.f78653a = r2
                r6 = 0
                r8 = 12
                r7 = r9
                java.lang.Object r10 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L3d
                return r0
            L3d:
                I.j r10 = (I.C1245j) r10
            L3f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.ThumbNode$measure$2", f = "Switch.kt", l = {278}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.U5 f78657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f78658c;

        public b(p446w0.U5 r1, float r2, kotlin.coroutines.Continuation<? super w0.U5.b> r3) {
                r0 = this;
                r0.f78657b = r1
                r0.f78658c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                w0.U5$b r2 = new w0.U5$b
                w0.U5 r0 = r1.f78657b
                float r1 = r1.f78658c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.U5$b r0 = (w0.U5.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f78656a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L3d
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                w0.U5 r10 = r9.f78657b
                I.c<java.lang.Float, I.o> r3 = r10.f78649U
                if (r3 == 0) goto L3f
                java.lang.Float r4 = new java.lang.Float
                float r1 = r9.f78658c
                r4.<init>(r1)
                boolean r1 = r10.f78648T
                if (r1 == 0) goto L2d
                I.j0<java.lang.Float> r10 = p446w0.C6503t5.f79777f
            L2b:
                r5 = r10
                goto L30
            L2d:
                I.E<java.lang.Float> r10 = r10.f78647Q
                goto L2b
            L30:
                r9.f78656a = r2
                r6 = 0
                r8 = 12
                r7 = r9
                java.lang.Object r10 = I.C1231c.c(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L3d
                return r0
            L3d:
                I.j r10 = (I.C1245j) r10
            L3f:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.ThumbNode$onAttach$1", f = "Switch.kt", l = {227}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f78659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.U5 f78660b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlin.jvm.internal.D f78661a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ p446w0.U5 f78662b;

            public a(kotlin.jvm.internal.D r1, p446w0.U5 r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f78661a = r1
                    r0.f78662b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r3, kotlin.coroutines.Continuation r4) {
                    r2 = this;
                    Q.j r3 = (Q.j) r3
                    boolean r4 = r3 instanceof Q.m.b
                    kotlin.jvm.internal.D r0 = r2.f78661a
                    r1 = 1
                    if (r4 == 0) goto Lf
                    int r3 = r0.f62967a
                    int r3 = r3 + r1
                    r0.f62967a = r3
                    goto L24
                Lf:
                    boolean r4 = r3 instanceof Q.m.c
                    if (r4 == 0) goto L1a
                    int r3 = r0.f62967a
                    int r3 = r3 + (-1)
                    r0.f62967a = r3
                    goto L24
                L1a:
                    boolean r3 = r3 instanceof Q.m.a
                    if (r3 == 0) goto L24
                    int r3 = r0.f62967a
                    int r3 = r3 + (-1)
                    r0.f62967a = r3
                L24:
                    int r3 = r0.f62967a
                    if (r3 <= 0) goto L29
                    goto L2a
                L29:
                    r1 = 0
                L2a:
                    w0.U5 r2 = r2.f78662b
                    boolean r3 = r2.f78648T
                    if (r3 == r1) goto L39
                    r2.f78648T = r1
                    o1.E r2 = p291o1.C5571k.g(r2)
                    r2.P()
                L39:
                    kotlin.Unit r2 = kotlin.Unit.f62964a
                    return r2
            }
        }

        public c(p446w0.U5 r1, kotlin.coroutines.Continuation<? super w0.U5.c> r2) {
                r0 = this;
                r0.f78660b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                w0.U5$c r1 = new w0.U5$c
                w0.U5 r0 = r0.f78660b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.U5$c r0 = (w0.U5.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f78659a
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
                kotlin.jvm.internal.D r6 = new kotlin.jvm.internal.D
                r6.<init>()
                w0.U5 r1 = r5.f78660b
                Q.k r3 = r1.f78645L
                Qj.o0 r3 = r3.c()
                w0.U5$c$a r4 = new w0.U5$c$a
                r4.<init>(r6, r1)
                r5.f78659a = r2
                r3.getClass()
                fi.a r5 = Qj.o0.l(r3, r4, r5)
                if (r5 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public U5() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // O0.i.c
    public final boolean g2() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O0.i.c
    public final void j2() {
            r3 = this;
            Nj.G r0 = r3.f2()
            w0.U5$c r1 = new w0.U5$c
            r2 = 0
            r1.<init>(r3, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }

    @Override // p291o1.B
    public final p252m1.InterfaceC5436b0 o(p252m1.InterfaceC5440d0 r6, p252m1.Z r7, long r8) {
            r5 = this;
            int r0 = O1.a.h(r8)
            int r0 = r7.f(r0)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            int r8 = O1.a.g(r8)
            int r8 = r7.x(r8)
            if (r8 == 0) goto L18
            r8 = r2
            goto L19
        L18:
            r8 = r1
        L19:
            boolean r9 = r5.f78648T
            if (r9 == 0) goto L20
            float r8 = p486y0.Q.f84335n
            goto L2c
        L20:
            if (r8 != 0) goto L2a
            boolean r8 = r5.f78646M
            if (r8 == 0) goto L27
            goto L2a
        L27:
            float r8 = p446w0.C6503t5.f79773b
            goto L2c
        L2a:
            float r8 = p446w0.C6503t5.f79772a
        L2c:
            float r8 = r6.A1(r8)
            I.c<java.lang.Float, I.o> r9 = r5.f78650V
            if (r9 == 0) goto L3f
            java.lang.Object r9 = r9.d()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            goto L40
        L3f:
            r9 = r8
        L40:
            int r9 = (int) r9
            if (r9 < 0) goto L45
            r0 = r2
            goto L46
        L45:
            r0 = r1
        L46:
            if (r9 < 0) goto L49
            r1 = r2
        L49:
            r0 = r0 & r1
            if (r0 != 0) goto L51
            java.lang.String r0 = "width and height must be >= 0"
            O1.i.a(r0)
        L51:
            long r0 = O1.b.h(r9, r9, r9, r9)
            m1.y0 r7 = r7.z(r0)
            float r0 = p446w0.C6503t5.f79775d
            float r1 = r6.r1(r8)
            float r0 = r0 - r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            float r0 = r6.A1(r0)
            float r1 = p446w0.C6503t5.f79774c
            float r2 = p446w0.C6503t5.f79772a
            float r1 = r1 - r2
            float r2 = p446w0.C6503t5.f79776e
            float r1 = r1 - r2
            float r1 = r6.A1(r1)
            boolean r2 = r5.f78648T
            if (r2 == 0) goto L84
            boolean r3 = r5.f78646M
            if (r3 == 0) goto L84
            float r0 = p486y0.Q.f84342u
            float r0 = r6.A1(r0)
            float r0 = r1 - r0
            goto L96
        L84:
            if (r2 == 0) goto L91
            boolean r2 = r5.f78646M
            if (r2 != 0) goto L91
            float r0 = p486y0.Q.f84342u
            float r0 = r6.A1(r0)
            goto L96
        L91:
            boolean r2 = r5.f78646M
            if (r2 == 0) goto L96
            r0 = r1
        L96:
            I.c<java.lang.Float, I.o> r1 = r5.f78650V
            r2 = 0
            if (r1 == 0) goto La4
            z0.C0 r1 = r1.f6719e
            java.lang.Object r1 = r1.getValue()
            java.lang.Float r1 = (java.lang.Float) r1
            goto La5
        La4:
            r1 = r2
        La5:
            boolean r1 = kotlin.jvm.internal.l.b(r1, r8)
            r3 = 3
            if (r1 != 0) goto Lb8
            Nj.G r1 = r5.f2()
            w0.U5$a r4 = new w0.U5$a
            r4.<init>(r5, r8, r2)
            Nj.C1699g.c(r1, r2, r2, r4, r3)
        Lb8:
            I.c<java.lang.Float, I.o> r1 = r5.f78649U
            if (r1 == 0) goto Lc5
            z0.C0 r1 = r1.f6719e
            java.lang.Object r1 = r1.getValue()
            java.lang.Float r1 = (java.lang.Float) r1
            goto Lc6
        Lc5:
            r1 = r2
        Lc6:
            boolean r1 = kotlin.jvm.internal.l.b(r1, r0)
            if (r1 != 0) goto Ld8
            Nj.G r1 = r5.f2()
            w0.U5$b r4 = new w0.U5$b
            r4.<init>(r5, r0, r2)
            Nj.C1699g.c(r1, r2, r2, r4, r3)
        Ld8:
            float r1 = r5.f78652X
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto Lec
            float r1 = r5.f78651W
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto Lec
            r5.f78652X = r8
            r5.f78651W = r0
        Lec:
            b0.a r8 = new b0.a
            r8.<init>(r7, r5, r0)
            bi.y r5 = p042bi.y.f36259a
            m1.b0 r5 = r6.G0(r9, r9, r5, r8)
            return r5
    }
}
