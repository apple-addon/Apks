package p421uc;

/* JADX INFO: renamed from: uc.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget$provideGlance$initialData$1", f = "RecentlyPlayedWidget.kt", l = {50, 59, 63}, m = "invokeSuspend")
public final class C6296d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f76592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f76594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X2.r f76595d;

    /* JADX INFO: renamed from: uc.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.recentlyplayed.RecentlyPlayedWidget$provideGlance$initialData$1$3$1", f = "RecentlyPlayedWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f76596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f76597b;

        public a(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, kotlin.coroutines.Continuation<? super p421uc.C6296d.a> r2) {
                r0 = this;
                r0.f76597b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                uc.d$a r0 = new uc.d$a
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f76597b
                r0.<init>(r1, r3)
                r0.f76596a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                uc.d$a r0 = (p421uc.C6296d.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f76596a
                O2.a r2 = (O2.a) r2
                uc.J r0 = p421uc.J.f76574c
                r0.getClass()
                O2.e$a<java.lang.String> r0 = p421uc.J.f76576e
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f76597b
                java.lang.String r1 = p474x9.a2.e(r1)
                r2.h(r0, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C6296d(android.content.Context r1, X2.r r2, kotlin.coroutines.Continuation<? super p421uc.C6296d> r3) {
            r0 = this;
            r0.f76594c = r1
            r0.f76595d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            uc.d r2 = new uc.d
            android.content.Context r0 = r1.f76594c
            X2.r r1 = r1.f76595d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            uc.d r0 = (p421uc.C6296d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f76593b
            X2.r r2 = r8.f76595d
            android.content.Context r3 = r8.f76594c
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L2b
            if (r1 == r7) goto L27
            if (r1 == r5) goto L23
            if (r1 != r4) goto L1b
            java.lang.Object r8 = r8.f76592a
            p020ai.r.b(r9)
            goto L87
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L23:
            p020ai.r.b(r9)
            goto L65
        L27:
            p020ai.r.b(r9)
            goto L37
        L2b:
            p020ai.r.b(r9)
            r8.f76593b = r7
            java.lang.Object r9 = p287ni.a.g(r3, r2, r8)
            if (r9 != r0) goto L37
            goto L85
        L37:
            O2.e r9 = (O2.e) r9
            uc.J r1 = p421uc.J.f76574c
            r1.getClass()
            O2.e$a<java.lang.String> r7 = p421uc.J.f76576e
            java.lang.Object r9 = r9.c(r7)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L5b
            boolean r7 = Gj.A.Q(r9)
            if (r7 != 0) goto L4f
            goto L50
        L4f:
            r9 = r6
        L50:
            if (r9 == 0) goto L5b
            uc.e r7 = p421uc.C6297e.f76598c
            java.util.List r9 = p474x9.a2.c(r9)
            if (r9 == 0) goto L5b
            return r9
        L5b:
            r8.f76593b = r5
            r9 = 0
            java.io.Serializable r9 = r1.k(r9, r8)
            if (r9 != r0) goto L65
            goto L85
        L65:
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            r5 = r1
            java.util.Collection r5 = (java.util.Collection) r5
            if (r5 == 0) goto L89
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L74
            goto L89
        L74:
            uc.e r5 = p421uc.C6297e.f76598c
            uc.d$a r5 = new uc.d$a
            r5.<init>(r1, r6)
            r8.f76592a = r9
            r8.f76593b = r4
            java.lang.Object r8 = p287ni.a.l(r3, r2, r5, r8)
            if (r8 != r0) goto L86
        L85:
            return r0
        L86:
            r8 = r9
        L87:
            r9 = r8
            goto L94
        L89:
            java.lang.String r8 = p421uc.C6297e.f76599d
            java.lang.String r0 = "initialData network request failed, no data"
            int r8 = android.util.Log.e(r8, r0)
            Nj.K.c(r8)
        L94:
            java.util.List r9 = (java.util.List) r9
            return r9
    }
}
