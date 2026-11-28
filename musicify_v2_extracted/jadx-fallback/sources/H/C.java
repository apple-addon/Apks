package H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.animation.AnimatedVisibilityKt$AnimatedEnterExitImpl$shouldDisposeAfterExit$2$1", f = "AnimatedVisibility.kt", l = {736}, m = "invokeSuspend", v = 1)
public final class C extends p150gi.i implements p308oi.p<p506z0.M0<java.lang.Boolean>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I.C0<H.EnumC1176m0> f5591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f5592d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.C0<H.EnumC1176m0> f5593a;

        public a(I.C0<H.EnumC1176m0> r1) {
                r0 = this;
                r0.f5593a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final java.lang.Boolean invoke() {
                r2 = this;
                I.C0<H.m0> r2 = r2.f5593a
                I.b0 r0 = r2.f6558a
                z0.C0 r0 = r0.f6712b
                java.lang.Object r0 = r0.getValue()
                H.m0 r1 = H.EnumC1176m0.PostExit
                if (r0 != r1) goto L18
                z0.C0 r2 = r2.f6561d
                java.lang.Object r2 = r2.getValue()
                if (r2 != r1) goto L18
                r2 = 1
                goto L19
            L18:
                r2 = 0
            L19:
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.M0<java.lang.Boolean> f5594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I.C0<H.EnumC1176m0> f5595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f5596c;

        public b(p506z0.M0 r1, I.C0 r2, p506z0.InterfaceC7000t0 r3) {
                r0 = this;
                r0.<init>()
                r0.f5594a = r1
                r0.f5595b = r2
                r0.f5596c = r3
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
                r1 = this;
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L2b
                z0.t0 r2 = r1.f5596c
                java.lang.Object r2 = r2.getValue()
                oi.p r2 = (p308oi.p) r2
                I.C0<H.m0> r3 = r1.f5595b
                I.b0 r0 = r3.f6558a
                z0.C0 r0 = r0.f6712b
                java.lang.Object r0 = r0.getValue()
                z0.C0 r3 = r3.f6561d
                java.lang.Object r3 = r3.getValue()
                java.lang.Object r2 = r2.invoke(r0, r3)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                goto L2c
            L2b:
                r2 = 0
            L2c:
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                z0.M0<java.lang.Boolean> r1 = r1.f5594a
                r1.setValue(r2)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C(I.C0 r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f5591c = r1
            r0.f5592d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            H.C r0 = new H.C
            I.C0<H.m0> r1 = r2.f5591c
            z0.t0 r2 = r2.f5592d
            r0.<init>(r1, r2, r4)
            r0.f5590b = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(p506z0.M0<java.lang.Boolean> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            z0.M0 r1 = (p506z0.M0) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            H.C r0 = (H.C) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f5589a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L37
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            java.lang.Object r7 = r6.f5590b
            z0.M0 r7 = (p506z0.M0) r7
            H.C$a r1 = new H.C$a
            I.C0<H.m0> r3 = r6.f5591c
            r1.<init>(r3)
            Qj.m0 r1 = C4.f.l(r1)
            H.C$b r4 = new H.C$b
            z0.t0 r5 = r6.f5592d
            r4.<init>(r7, r3, r5)
            r6.f5589a = r2
            java.lang.Object r6 = r1.collect(r4, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
