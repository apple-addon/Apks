package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {210, 214, 215, 221}, m = "invokeSuspend")
public final class Y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Qj.u0 f16044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f16045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Rj.AbstractC2044b f16046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16047e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<java.lang.Integer, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ int f16048a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                Qj.Y$a r1 = new Qj.Y$a
                r0 = 2
                r1.<init>(r0, r3)
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r1.f16048a = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(java.lang.Integer r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qj.Y$a r0 = (Qj.Y.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                int r1 = r1.f16048a
                if (r1 <= 0) goto Lb
                r1 = 1
                goto Lc
            Lb:
                r1 = 0
            Lc:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {223}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Qj.s0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f16051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Rj.AbstractC2044b f16052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f16053e;

        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f16054a = null;

            static {
                    Qj.s0[] r0 = Qj.s0.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    Qj.s0 r1 = Qj.s0.START     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    Qj.s0 r1 = Qj.s0.STOP     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    Qj.s0 r1 = Qj.s0.STOP_AND_RESET_REPLAY_CACHE     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    Qj.Y.b.a.f16054a = r0
                    return
            }
        }

        public b(Qj.InterfaceC1832g<java.lang.Object> r1, Qj.i0<java.lang.Object> r2, java.lang.Object r3, kotlin.coroutines.Continuation<? super Qj.Y.b> r4) {
                r0 = this;
                r0.f16051c = r1
                Rj.b r2 = (Rj.AbstractC2044b) r2
                r0.f16052d = r2
                r0.f16053e = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                r3 = this;
                Qj.Y$b r0 = new Qj.Y$b
                Rj.b r1 = r3.f16052d
                java.lang.Object r2 = r3.f16053e
                Qj.g<java.lang.Object> r3 = r3.f16051c
                r0.<init>(r3, r1, r2, r5)
                r0.f16050b = r4
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.s0 r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.s0 r1 = (Qj.s0) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Qj.Y$b r0 = (Qj.Y.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f16049a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L4d
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f16050b
                Qj.s0 r4 = (Qj.s0) r4
                int[] r1 = Qj.Y.b.a.f16054a
                int r4 = r4.ordinal()
                r4 = r1[r4]
                Rj.b r1 = r3.f16052d
                if (r4 == r2) goto L42
                r0 = 2
                if (r4 == r0) goto L4d
                r0 = 3
                if (r4 != r0) goto L3c
                Uj.y r4 = Qj.q0.f16186a
                java.lang.Object r3 = r3.f16053e
                if (r3 != r4) goto L38
                r1.h()
                goto L4d
            L38:
                r1.a(r3)
                goto L4d
            L3c:
                ai.n r3 = new ai.n
                r3.<init>()
                throw r3
            L42:
                r3.f16049a = r2
                Qj.g<java.lang.Object> r4 = r3.f16051c
                java.lang.Object r3 = r4.collect(r1, r3)
                if (r3 != r0) goto L4d
                return r0
            L4d:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public Y(Qj.u0 r1, Qj.InterfaceC1832g<java.lang.Object> r2, Qj.i0<java.lang.Object> r3, java.lang.Object r4, kotlin.coroutines.Continuation<? super Qj.Y> r5) {
            r0 = this;
            r0.f16044b = r1
            r0.f16045c = r2
            Rj.b r3 = (Rj.AbstractC2044b) r3
            r0.f16046d = r3
            r0.f16047e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            Qj.Y r0 = new Qj.Y
            Rj.b r3 = r6.f16046d
            Qj.u0 r1 = r6.f16044b
            Qj.g<java.lang.Object> r2 = r6.f16045c
            java.lang.Object r4 = r6.f16047e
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
            Qj.Y r0 = (Qj.Y) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f16043a
            Rj.b r2 = r8.f16046d
            r3 = 4
            r4 = 3
            r5 = 1
            Qj.g<java.lang.Object> r6 = r8.f16045c
            r7 = 2
            if (r1 == 0) goto L27
            if (r1 == r5) goto L23
            if (r1 == r7) goto L1f
            if (r1 == r4) goto L23
            if (r1 != r3) goto L17
            goto L23
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1f:
            p020ai.r.b(r9)
            goto L50
        L23:
            p020ai.r.b(r9)
            goto L75
        L27:
            p020ai.r.b(r9)
            E5.c r9 = Qj.u0.a.f16218a
            Qj.u0 r1 = r8.f16044b
            if (r1 != r9) goto L39
            r8.f16043a = r5
            java.lang.Object r8 = r6.collect(r2, r8)
            if (r8 != r0) goto L75
            goto L74
        L39:
            Qj.v0 r9 = Qj.u0.a.f16219b
            r5 = 0
            if (r1 != r9) goto L59
            Rj.A r9 = r2.b()
            Qj.Y$a r1 = new Qj.Y$a
            r1.<init>(r7, r5)
            r8.f16043a = r7
            java.lang.Object r9 = com.apple.android.music.library3.Q0.w(r9, r1, r8)
            if (r9 != r0) goto L50
            goto L74
        L50:
            r8.f16043a = r4
            java.lang.Object r8 = r6.collect(r2, r8)
            if (r8 != r0) goto L75
            goto L74
        L59:
            Rj.A r9 = r2.b()
            Qj.g r9 = r1.b(r9)
            Qj.g r9 = com.apple.android.music.library3.Q0.o(r9)
            Qj.Y$b r1 = new Qj.Y$b
            java.lang.Object r4 = r8.f16047e
            r1.<init>(r6, r2, r4, r5)
            r8.f16043a = r3
            java.lang.Object r8 = com.apple.android.music.library3.Q0.k(r9, r1, r8)
            if (r8 != r0) goto L75
        L74:
            return r0
        L75:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
