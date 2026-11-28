package p410u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1", f = "PullRefreshState.kt", l = {196}, m = "invokeSuspend", v = 1)
public final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p410u0.m f76373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f76374c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1$1", f = "PullRefreshState.kt", l = {197}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p410u0.m f76376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ float f76377c;

        public a(p410u0.m r1, float r2, kotlin.coroutines.Continuation<? super u0.l.a> r3) {
                r0 = this;
                r0.f76376b = r1
                r0.f76377c = r2
                r1 = 1
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
                r2 = this;
                u0.l$a r0 = new u0.l$a
                u0.m r1 = r2.f76376b
                float r2 = r2.f76377c
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                u0.l$a r0 = (u0.l.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f76375a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L35
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                u0.m r10 = r9.f76376b
                z0.z0 r1 = r10.f76382e
                float r3 = r1.a()
                com.apple.android.music.browse.i r6 = new com.apple.android.music.browse.i
                r1 = 2
                r6.<init>(r10, r1)
                r9.f76375a = r2
                r5 = 0
                r8 = 12
                float r4 = r9.f76377c
                r7 = r9
                java.lang.Object r9 = I.C1269v0.c(r3, r4, r5, r6, r7, r8)
                if (r9 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public l(p410u0.m r1, float r2, kotlin.coroutines.Continuation<? super p410u0.l> r3) {
            r0 = this;
            r0.f76373b = r1
            r0.f76374c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            u0.l r2 = new u0.l
            u0.m r0 = r1.f76373b
            float r1 = r1.f76374c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            u0.l r0 = (p410u0.l) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f76372a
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
            u0.m r7 = r6.f76373b
            K.Q0 r1 = r7.f76386i
            u0.l$a r3 = new u0.l$a
            float r4 = r6.f76374c
            r5 = 0
            r3.<init>(r7, r4, r5)
            r6.f76372a = r2
            K.O0 r7 = K.O0.Default
            r1.getClass()
            K.R0 r2 = new K.R0
            r2.<init>(r7, r1, r3, r5)
            java.lang.Object r6 = Nj.H.e(r2, r6)
            if (r6 != r0) goto L37
            return r0
        L37:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
