package p358r8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2", f = "FpdiHealthProbe.kt", l = {55}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f74865b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$1", f = "FpdiHealthProbe.kt", l = {54}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super P9.a>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74866a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f74867b;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                r8.g$a r1 = new r8.g$a
                r0 = 2
                r1.<init>(r0, r3)
                r1.f74867b = r2
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super P9.a> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                r8.g$a r0 = (r8.g.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f74866a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L2d
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f74867b
                Qj.h r6 = (Qj.InterfaceC1833h) r6
                P9.a r1 = new P9.a
                com.apple.android.music.viewmodel.e r3 = com.apple.android.music.viewmodel.e.APP_FOREGROUND
                r4 = 0
                r1.<init>(r3, r4)
                r5.f74866a = r2
                java.lang.Object r5 = r6.emit(r1, r5)
                if (r5 != r0) goto L2d
                return r0
            L2d:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$2", f = "FpdiHealthProbe.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<P9.a, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f74868a;

        public b(android.content.Context r1, kotlin.coroutines.Continuation<? super r8.g.b> r2) {
                r0 = this;
                r0.f74868a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                r8.g$b r1 = new r8.g$b
                android.content.Context r0 = r0.f74868a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(P9.a r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                P9.a r1 = (P9.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                r8.g$b r0 = (r8.g.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                gc.d r2 = p144gc.d.d()
                r2.getClass()
                android.content.Context r1 = r1.f74868a
                boolean r1 = p144gc.d.f(r1)
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$runWhenOnline$2$3", f = "FpdiHealthProbe.kt", l = {57}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f74870b;

        public c(android.content.Context r1, kotlin.coroutines.Continuation<? super r8.g.c> r2) {
                r0 = this;
                r0.f74870b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                r8.g$c r1 = new r8.g$c
                android.content.Context r0 = r0.f74870b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                r8.g$c r0 = (r8.g.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f74869a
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
                r8.a r4 = p358r8.a.f74842a
                r3.f74869a = r2
                android.content.Context r1 = r3.f74870b
                java.lang.String r2 = "on_app_foreground"
                java.lang.Object r3 = p358r8.a.a(r4, r1, r2, r3)
                if (r3 != r0) goto L27
                return r0
            L27:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public g(android.content.Context r1, kotlin.coroutines.Continuation<? super p358r8.g> r2) {
            r0 = this;
            r0.f74865b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            r8.g r1 = new r8.g
            android.content.Context r0 = r0.f74865b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            r8.g r0 = (p358r8.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f74864a
            android.content.Context r2 = r6.f74865b
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            p020ai.r.b(r7)
            goto L3b
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L18:
            p020ai.r.b(r7)
            P9.f r7 = P9.f.f15333a
            r7.getClass()
            Qj.k0 r7 = P9.f.f15342j
            r8.g$a r1 = new r8.g$a
            r5 = 2
            r1.<init>(r5, r4)
            Qj.y r5 = new Qj.y
            r5.<init>(r7, r1)
            r8.g$b r7 = new r8.g$b
            r7.<init>(r2, r4)
            r6.f74864a = r3
            java.lang.Object r6 = com.apple.android.music.library3.Q0.w(r5, r7, r6)
            if (r6 != r0) goto L3b
            return r0
        L3b:
            Xj.c r6 = Nj.Y.f13596a
            Xj.b r6 = Xj.b.f26480b
            r8.g$c r7 = new r8.g$c
            r7.<init>(r2, r4)
            java.lang.String r0 = "FpdiHealthProbe"
            com.apple.android.music.utils.H.a(r0, r6, r7)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
