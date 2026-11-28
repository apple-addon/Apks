package p401tc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.radio.RadioWidget$provideGlance$initialData$1", f = "RadioWidget.kt", l = {52, 57, 60}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f76222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f76223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f76224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X2.r f76225d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.radio.RadioWidget$provideGlance$initialData$1$3$1", f = "RadioWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f76226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f76227b;

        public a(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, kotlin.coroutines.Continuation<? super tc.c.a> r2) {
                r0 = this;
                r0.f76227b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                tc.c$a r0 = new tc.c$a
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f76227b
                r0.<init>(r1, r3)
                r0.f76226a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                tc.c$a r0 = (tc.c.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f76226a
                O2.a r2 = (O2.a) r2
                tc.g r0 = p401tc.g.f76238c
                r0.getClass()
                O2.e$a<java.lang.String> r0 = p401tc.g.f76240e
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f76227b
                java.lang.String r1 = p474x9.a2.e(r1)
                r2.h(r0, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public c(android.content.Context r1, X2.r r2, kotlin.coroutines.Continuation<? super p401tc.c> r3) {
            r0 = this;
            r0.f76224c = r1
            r0.f76225d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            tc.c r2 = new tc.c
            android.content.Context r0 = r1.f76224c
            X2.r r1 = r1.f76225d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            tc.c r0 = (p401tc.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f76223b
            r2 = 0
            X2.r r3 = r8.f76225d
            android.content.Context r4 = r8.f76224c
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L2b
            if (r1 == r7) goto L27
            if (r1 == r6) goto L23
            if (r1 != r5) goto L1b
            java.lang.Object r8 = r8.f76222a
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
            r8.f76223b = r7
            java.lang.Object r9 = p287ni.a.g(r4, r3, r8)
            if (r9 != r0) goto L37
            goto L85
        L37:
            O2.e r9 = (O2.e) r9
            tc.g r1 = p401tc.g.f76238c
            r1.getClass()
            O2.e$a<java.lang.String> r7 = p401tc.g.f76240e
            java.lang.Object r9 = r9.c(r7)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L5c
            boolean r7 = Gj.A.Q(r9)
            if (r7 != 0) goto L4f
            goto L50
        L4f:
            r9 = r2
        L50:
            if (r9 == 0) goto L5c
            tc.d r7 = p401tc.d.f76228c
            java.util.List r9 = p474x9.a2.c(r9)
            if (r9 != 0) goto L5b
            goto L5c
        L5b:
            return r9
        L5c:
            r8.f76223b = r6
            java.lang.Object r9 = r1.j(r8)
            if (r9 != r0) goto L65
            goto L85
        L65:
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L89
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L74
            goto L89
        L74:
            tc.d r6 = p401tc.d.f76228c
            tc.c$a r6 = new tc.c$a
            r6.<init>(r1, r2)
            r8.f76222a = r9
            r8.f76223b = r5
            java.lang.Object r8 = p287ni.a.l(r4, r3, r6, r8)
            if (r8 != r0) goto L86
        L85:
            return r0
        L86:
            r8 = r9
        L87:
            r9 = r8
            goto L94
        L89:
            java.lang.String r8 = p401tc.d.f76229d
            java.lang.String r0 = "initialData query failed, no data"
            int r8 = android.util.Log.e(r8, r0)
            Nj.K.c(r8)
        L94:
            java.util.List r9 = (java.util.List) r9
            return r9
    }
}
