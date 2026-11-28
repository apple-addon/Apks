package I;

/* JADX INFO: renamed from: I.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", l = {418}, m = "invokeSuspend", v = 1)
public final class C1237f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.j f6744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f6746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pj.h<java.lang.Object> f6747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I.C1231c<java.lang.Object, java.lang.Object> f6748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f6749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f6750g;

    /* JADX INFO: renamed from: I.f$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", l = {427}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f6752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<java.lang.Object, java.lang.Object> f6753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f6754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f6755e;

        public a(java.lang.Object r1, I.C1231c r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, kotlin.coroutines.Continuation r5) {
                r0 = this;
                r0.f6752b = r1
                r0.f6753c = r2
                r0.f6754d = r3
                r0.f6755e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                I.f$a r0 = new I.f$a
                z0.t0 r3 = r6.f6754d
                z0.t0 r4 = r6.f6755e
                java.lang.Object r1 = r6.f6752b
                I.c<java.lang.Object, java.lang.Object> r2 = r6.f6753c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                I.f$a r0 = (I.C1237f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r10.f6751a
                I.c<java.lang.Object, java.lang.Object> r2 = r10.f6753c
                r3 = 1
                if (r1 == 0) goto L18
                if (r1 != r3) goto L10
                p020ai.r.b(r11)
                r8 = r10
                goto L45
            L10:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r11)
                throw r10
            L18:
                p020ai.r.b(r11)
                z0.C0 r11 = r2.f6719e
                java.lang.Object r11 = r11.getValue()
                java.lang.Object r1 = r10.f6752b
                boolean r11 = kotlin.jvm.internal.l.c(r1, r11)
                if (r11 != 0) goto L58
                I.l0<java.lang.Float> r11 = I.C1239g.f6765a
                z0.t0 r11 = r10.f6754d
                java.lang.Object r11 = r11.getValue()
                r6 = r11
                I.l r6 = (I.InterfaceC1249l) r6
                r10.f6751a = r3
                r7 = 0
                r9 = 12
                I.c<java.lang.Object, java.lang.Object> r4 = r10.f6753c
                java.lang.Object r5 = r10.f6752b
                r8 = r10
                java.lang.Object r10 = I.C1231c.c(r4, r5, r6, r7, r8, r9)
                if (r10 != r0) goto L45
                return r0
            L45:
                I.l0<java.lang.Float> r10 = I.C1239g.f6765a
                z0.t0 r10 = r8.f6755e
                java.lang.Object r10 = r10.getValue()
                oi.l r10 = (p308oi.l) r10
                if (r10 == 0) goto L58
                java.lang.Object r11 = r2.d()
                r10.invoke(r11)
            L58:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public C1237f(Pj.h r1, I.C1231c r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4, kotlin.coroutines.Continuation r5) {
            r0 = this;
            r0.f6747d = r1
            r0.f6748e = r2
            r0.f6749f = r3
            r0.f6750g = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            I.f r0 = new I.f
            z0.t0 r3 = r6.f6749f
            z0.t0 r4 = r6.f6750g
            Pj.h<java.lang.Object> r1 = r6.f6747d
            I.c<java.lang.Object, java.lang.Object> r2 = r6.f6748e
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f6746c = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I.f r0 = (I.C1237f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r12.f6745b
            Pj.h<java.lang.Object> r2 = r12.f6747d
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            Pj.j r1 = r12.f6744a
            java.lang.Object r4 = r12.f6746c
            Nj.G r4 = (Nj.G) r4
            p020ai.r.b(r13)
            goto L36
        L15:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1d:
            p020ai.r.b(r13)
            java.lang.Object r13 = r12.f6746c
            Nj.G r13 = (Nj.G) r13
            Pj.j r1 = r2.iterator()
            r4 = r13
        L29:
            r12.f6746c = r4
            r12.f6744a = r1
            r12.f6745b = r3
            java.lang.Object r13 = r1.a(r12)
            if (r13 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L61
            java.lang.Object r13 = r1.next()
            java.lang.Object r5 = r2.B()
            java.lang.Object r5 = Pj.l.b(r5)
            if (r5 != 0) goto L4e
            r7 = r13
            goto L4f
        L4e:
            r7 = r5
        L4f:
            I.f$a r6 = new I.f$a
            z0.t0 r10 = r12.f6750g
            z0.t0 r9 = r12.f6749f
            I.c<java.lang.Object, java.lang.Object> r8 = r12.f6748e
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r13 = 3
            r5 = 0
            Nj.C1699g.c(r4, r5, r5, r6, r13)
            goto L29
        L61:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
