package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements Zg.y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f28577f = 0.0d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f28578g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f28579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qg.g f28580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p041bh.f f28581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J4.C1437n2 f28582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p108ei.e f28583e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$logSession$1", f = "SessionFirelogPublisher.kt", l = {63, 64, 70}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Zg.o f28584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Zg.z f28585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Zg.x f28586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p229kg.f f28587d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Zg.v f28588e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public p041bh.f f28589f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28590g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Zg.z f28591h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ Zg.v f28592j;

        public a(Zg.z r1, Zg.v r2, kotlin.coroutines.Continuation<? super Zg.z.a> r3) {
                r0 = this;
                r0.f28591h = r1
                r0.f28592j = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Zg.z$a r2 = new Zg.z$a
                Zg.z r0 = r1.f28591h
                Zg.v r1 = r1.f28592j
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Zg.z$a r0 = (Zg.z.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                r19 = this;
                r0 = r19
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f28590g
                r3 = 3
                r4 = 2
                r5 = 1
                Zg.z r6 = r0.f28591h
                if (r2 == 0) goto L3b
                if (r2 == r5) goto L35
                if (r2 == r4) goto L2f
                if (r2 != r3) goto L27
                bh.f r1 = r0.f28589f
                Zg.v r2 = r0.f28588e
                kg.f r3 = r0.f28587d
                Zg.x r4 = r0.f28586c
                Zg.z r6 = r0.f28585b
                Zg.o r0 = r0.f28584a
                p020ai.r.b(r20)
                r9 = r2
                r2 = r0
                r0 = r20
                goto L7f
            L27:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2f:
                p020ai.r.b(r20)
                r2 = r20
                goto L5c
            L35:
                p020ai.r.b(r20)
                r2 = r20
                goto L47
            L3b:
                p020ai.r.b(r20)
                r0.f28590g = r5
                java.lang.Object r2 = Zg.z.b(r6, r0)
                if (r2 != r1) goto L47
                goto L7c
            L47:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L102
                Zg.o$a r2 = Zg.o.f28533c
                Qg.g r5 = r6.f28580b
                r0.f28590g = r4
                java.lang.Object r2 = r2.a(r5, r0)
                if (r2 != r1) goto L5c
                goto L7c
            L5c:
                Zg.o r2 = (Zg.o) r2
                Zg.x r4 = Zg.x.f28575a
                kg.f r5 = r6.f28579a
                bh.f r7 = r6.f28581c
                ah.a r8 = p019ah.a.f29075a
                r0.f28584a = r2
                r0.f28585b = r6
                r0.f28586c = r4
                r0.f28587d = r5
                Zg.v r9 = r0.f28592j
                r0.f28588e = r9
                r0.f28589f = r7
                r0.f28590g = r3
                java.lang.Object r0 = r8.b(r0)
                if (r0 != r1) goto L7d
            L7c:
                return r1
            L7d:
                r3 = r5
                r1 = r7
            L7f:
                java.util.Map r0 = (java.util.Map) r0
                java.lang.String r5 = r2.f28534a
                r4.getClass()
                java.lang.String r4 = "firebaseApp"
                kotlin.jvm.internal.l.g(r3, r4)
                java.lang.String r4 = "sessionDetails"
                kotlin.jvm.internal.l.g(r9, r4)
                java.lang.String r4 = "sessionsSettings"
                kotlin.jvm.internal.l.g(r1, r4)
                java.lang.String r4 = "subscribers"
                kotlin.jvm.internal.l.g(r0, r4)
                java.lang.String r2 = r2.f28535b
                java.lang.String r4 = "firebaseAuthenticationToken"
                kotlin.jvm.internal.l.g(r2, r4)
                Zg.w r4 = new Zg.w
                Zg.k r7 = Zg.EnumC2819k.SESSION_START
                Zg.D r10 = new Zg.D
                Zg.j r8 = new Zg.j
                ah.c$a r11 = ah.c.a.PERFORMANCE
                java.lang.Object r11 = r0.get(r11)
                ah.c r11 = (p019ah.c) r11
                if (r11 != 0) goto Lb6
                Zg.i r11 = Zg.EnumC2817i.COLLECTION_SDK_NOT_INSTALLED
                goto Lc1
            Lb6:
                boolean r11 = r11.a()
                if (r11 == 0) goto Lbf
                Zg.i r11 = Zg.EnumC2817i.COLLECTION_ENABLED
                goto Lc1
            Lbf:
                Zg.i r11 = Zg.EnumC2817i.COLLECTION_DISABLED
            Lc1:
                ah.c$a r12 = ah.c.a.CRASHLYTICS
                java.lang.Object r0 = r0.get(r12)
                ah.c r0 = (p019ah.c) r0
                if (r0 != 0) goto Lce
                Zg.i r0 = Zg.EnumC2817i.COLLECTION_SDK_NOT_INSTALLED
                goto Ld9
            Lce:
                boolean r0 = r0.a()
                if (r0 == 0) goto Ld7
                Zg.i r0 = Zg.EnumC2817i.COLLECTION_ENABLED
                goto Ld9
            Ld7:
                Zg.i r0 = Zg.EnumC2817i.COLLECTION_DISABLED
            Ld9:
                double r12 = r1.a()
                r8.<init>(r11, r0, r12)
                java.lang.String r11 = r9.f28568a
                java.lang.String r12 = r9.f28569b
                int r13 = r9.f28570c
                long r14 = r9.f28571d
                r18 = r2
                r17 = r5
                r16 = r8
                r10.<init>(r11, r12, r13, r14, r16, r17, r18)
                Zg.b r0 = Zg.x.a(r3)
                r4.<init>(r7, r10, r0)
                int r0 = Zg.z.f28578g
                r6.getClass()
                J4.n2 r0 = r6.f28582d     // Catch: java.lang.RuntimeException -> L102
                r0.b(r4)     // Catch: java.lang.RuntimeException -> L102
            L102:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            double r0 = java.lang.Math.random()
            Zg.z.f28577f = r0
            return
    }

    public z(p229kg.f r1, Qg.g r2, p041bh.f r3, J4.C1437n2 r4, p108ei.e r5) {
            r0 = this;
            r0.<init>()
            r0.f28579a = r1
            r0.f28580b = r2
            r0.f28581c = r3
            r0.f28582d = r4
            r0.f28583e = r5
            return
    }

    public static final java.lang.Object b(Zg.z r4, p150gi.c r5) {
            r4.getClass()
            boolean r0 = r5 instanceof Zg.A
            if (r0 == 0) goto L16
            r0 = r5
            Zg.A r0 = (Zg.A) r0
            int r1 = r0.f28446d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f28446d = r1
            goto L1b
        L16:
            Zg.A r0 = new Zg.A
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f28444b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f28446d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            Zg.z r4 = r0.f28443a
            p020ai.r.b(r5)
            goto L44
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r5)
            r0.f28443a = r4
            r0.f28446d = r3
            bh.f r5 = r4.f28581c
            java.lang.Object r5 = r5.b(r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            bh.f r5 = r4.f28581c
            Dg.a r0 = r5.f36183a
            java.lang.Boolean r0 = r0.b()
            if (r0 == 0) goto L53
            boolean r3 = r0.booleanValue()
            goto L5f
        L53:
            bh.b r5 = r5.f36184b
            java.lang.Boolean r5 = r5.a()
            if (r5 == 0) goto L5f
            boolean r3 = r5.booleanValue()
        L5f:
            if (r3 != 0) goto L64
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L64:
            bh.f r4 = r4.f28581c
            double r4 = r4.a()
            double r0 = Zg.z.f28577f
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 > 0) goto L73
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L73:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
    }

    @Override // Zg.y
    public final void a(Zg.v r4) {
            r3 = this;
            ei.e r0 = r3.f28583e
            Uj.d r0 = Nj.H.a(r0)
            Zg.z$a r1 = new Zg.z$a
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
