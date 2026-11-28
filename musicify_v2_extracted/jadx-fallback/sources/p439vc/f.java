package p439vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidget$provideGlance$initialData$1", f = "RecommendationsWidget.kt", l = {58, 68, 71}, m = "invokeSuspend")
public final class f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f77615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f77616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f77617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ X2.r f77618d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.recommendations.RecommendationsWidget$provideGlance$initialData$1$3$1", f = "RecommendationsWidget.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<O2.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f77619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.Recommendation f77620b;

        public a(com.apple.android.music.mediaapi.models.Recommendation r1, kotlin.coroutines.Continuation<? super vc.f.a> r2) {
                r0 = this;
                r0.f77620b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                vc.f$a r0 = new vc.f$a
                com.apple.android.music.mediaapi.models.Recommendation r1 = r1.f77620b
                r0.<init>(r1, r3)
                r0.f77619a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(O2.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                O2.a r1 = (O2.a) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                vc.f$a r0 = (vc.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                java.lang.Object r4 = r3.f77619a
                O2.a r4 = (O2.a) r4
                vc.q r0 = p439vc.q.f77654c
                r0.getClass()
                O2.e$a<java.lang.String> r1 = p439vc.q.f77655d
                com.apple.android.music.mediaapi.models.Recommendation r3 = r3.f77620b
                java.lang.String r2 = p474x9.a2.d(r3)
                r4.h(r1, r2)
                com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
                if (r3 == 0) goto L2d
                java.lang.String r3 = r3.getCanonicalKind()
                if (r3 == 0) goto L2d
                r0.getClass()
                O2.e$a<java.lang.String> r0 = p439vc.q.f77656e
                r4.h(r0, r3)
            L2d:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public f(android.content.Context r1, X2.r r2, kotlin.coroutines.Continuation<? super p439vc.f> r3) {
            r0 = this;
            r0.f77617c = r1
            r0.f77618d = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            vc.f r2 = new vc.f
            android.content.Context r0 = r1.f77617c
            X2.r r1 = r1.f77618d
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            vc.f r0 = (p439vc.f) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            r9 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r9.f77616b
            r2 = 0
            X2.r r3 = r9.f77618d
            android.content.Context r4 = r9.f77617c
            r5 = 3
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L2b
            if (r1 == r7) goto L27
            if (r1 == r6) goto L23
            if (r1 != r5) goto L1b
            java.lang.Object r9 = r9.f77615a
            p020ai.r.b(r10)
            goto L84
        L1b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L23:
            p020ai.r.b(r10)
            goto L6c
        L27:
            p020ai.r.b(r10)
            goto L37
        L2b:
            p020ai.r.b(r10)
            r9.f77616b = r7
            java.lang.Object r10 = p287ni.a.g(r4, r3, r9)
            if (r10 != r0) goto L37
            goto L82
        L37:
            O2.e r10 = (O2.e) r10
            vc.q r1 = p439vc.q.f77654c
            r1.getClass()
            O2.e$a<java.lang.String> r7 = p439vc.q.f77655d
            java.lang.Object r7 = r10.c(r7)
            java.lang.String r7 = (java.lang.String) r7
            O2.e$a<java.lang.String> r8 = p439vc.q.f77656e
            java.lang.Object r10 = r10.c(r8)
            java.lang.String r10 = (java.lang.String) r10
            if (r7 == 0) goto L63
            boolean r8 = Gj.A.Q(r7)
            if (r8 != 0) goto L57
            goto L58
        L57:
            r7 = r2
        L58:
            if (r7 == 0) goto L63
            vc.g r8 = p439vc.g.f77621c
            com.apple.android.music.mediaapi.models.MediaEntity r7 = p474x9.a2.a(r7)
            if (r7 == 0) goto L63
            return r7
        L63:
            r9.f77616b = r6
            java.lang.Object r10 = r1.k(r10, r9)
            if (r10 != r0) goto L6c
            goto L82
        L6c:
            r1 = r10
            com.apple.android.music.mediaapi.models.Recommendation r1 = (com.apple.android.music.mediaapi.models.Recommendation) r1
            if (r1 == 0) goto L85
            vc.g r6 = p439vc.g.f77621c
            vc.f$a r6 = new vc.f$a
            r6.<init>(r1, r2)
            r9.f77615a = r10
            r9.f77616b = r5
            java.lang.Object r9 = p287ni.a.l(r4, r3, r6, r9)
            if (r9 != r0) goto L83
        L82:
            return r0
        L83:
            r9 = r10
        L84:
            r10 = r9
        L85:
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            return r10
    }
}
