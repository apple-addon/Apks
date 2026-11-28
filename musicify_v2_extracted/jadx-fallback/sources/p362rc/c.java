package p362rc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.pins.PinsWidget$provideGlance$initialData$1", f = "PinsWidget.kt", l = {53, 59, 62}, m = "invokeSuspend")
public final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f74905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f74906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f74907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X2.r f74908d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.pins.PinsWidget$provideGlance$initialData$1$3$1", f = "PinsWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f74909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f74910b;

        public a(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r1, kotlin.coroutines.Continuation<? super rc.c.a> r2) {
                r0 = this;
                r0.f74910b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                rc.c$a r0 = new rc.c$a
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f74910b
                r0.<init>(r1, r3)
                r0.f74909a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                rc.c$a r0 = (rc.c.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                java.lang.Object r2 = r1.f74909a
                O2.a r2 = (O2.a) r2
                rc.k r0 = p362rc.k.f74939c
                r0.getClass()
                O2.e$a<java.lang.String> r0 = p362rc.k.f74941e
                java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r1.f74910b
                java.lang.String r1 = p474x9.a2.e(r1)
                r2.h(r0, r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public c(android.content.Context r1, X2.r r2, kotlin.coroutines.Continuation<? super p362rc.c> r3) {
            r0 = this;
            r0.f74907c = r1
            r0.f74908d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            rc.c r2 = new rc.c
            android.content.Context r0 = r1.f74907c
            X2.r r1 = r1.f74908d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            rc.c r0 = (p362rc.c) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f74906b
            r2 = 0
            X2.r r3 = r8.f74908d
            android.content.Context r4 = r8.f74907c
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L2b
            if (r1 == r7) goto L27
            if (r1 == r6) goto L23
            if (r1 != r5) goto L1b
            java.lang.Object r8 = r8.f74905a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L94
            goto L84
        L1b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L23:
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L94
            goto L65
        L27:
            p020ai.r.b(r9)
            goto L37
        L2b:
            p020ai.r.b(r9)
            r8.f74906b = r7
            java.lang.Object r9 = p287ni.a.g(r4, r3, r8)
            if (r9 != r0) goto L37
            goto L82
        L37:
            O2.e r9 = (O2.e) r9
            rc.k r1 = p362rc.k.f74939c
            r1.getClass()
            O2.e$a<java.lang.String> r7 = p362rc.k.f74941e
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
            rc.d r7 = p362rc.d.f74911c
            java.util.List r9 = p474x9.a2.c(r9)
            if (r9 != 0) goto L5b
            goto L5c
        L5b:
            return r9
        L5c:
            r8.f74906b = r6     // Catch: java.lang.Exception -> L94
            java.io.Serializable r9 = r1.l(r8)     // Catch: java.lang.Exception -> L94
            if (r9 != r0) goto L65
            goto L82
        L65:
            r1 = r9
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> L94
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.Exception -> L94
            boolean r6 = r6.isEmpty()     // Catch: java.lang.Exception -> L94
            if (r6 != 0) goto L86
            rc.d r6 = p362rc.d.f74911c     // Catch: java.lang.Exception -> L94
            rc.c$a r6 = new rc.c$a     // Catch: java.lang.Exception -> L94
            r6.<init>(r1, r2)     // Catch: java.lang.Exception -> L94
            r8.f74905a = r9     // Catch: java.lang.Exception -> L94
            r8.f74906b = r5     // Catch: java.lang.Exception -> L94
            java.lang.Object r8 = p287ni.a.l(r4, r3, r6, r8)     // Catch: java.lang.Exception -> L94
            if (r8 != r0) goto L83
        L82:
            return r0
        L83:
            r8 = r9
        L84:
            r9 = r8
            goto L91
        L86:
            java.lang.String r8 = p362rc.d.f74912d     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = "initialData query failed, no data"
            int r8 = android.util.Log.e(r8, r0)     // Catch: java.lang.Exception -> L94
            Nj.K.c(r8)     // Catch: java.lang.Exception -> L94
        L91:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> L94
            return r9
        L94:
            r8 = move-exception
            boolean r9 = r8 instanceof java.util.concurrent.CancellationException
            if (r9 != 0) goto L9e
            rc.d r8 = p362rc.d.f74911c
            bi.x r8 = p042bi.x.f36258a
            return r8
        L9e:
            throw r8
    }
}
