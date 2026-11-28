package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistGeneratedCoverArtKt$PlaylistGeneratedCoverArt$2$1", f = "PlaylistGeneratedCoverArt.kt", l = {}, m = "invokeSuspend")
public final class b0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f80455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f80456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y0.e f80457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f80458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f80459e;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistGeneratedCoverArtKt$PlaylistGeneratedCoverArt$2$1$1", f = "PlaylistGeneratedCoverArt.kt", l = {60}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f80460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Y0.e f80461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f80462c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f80463d;

        public a(Y0.e r1, p308oi.l<? super java.lang.String, kotlin.Unit> r2, p308oi.a<kotlin.Unit> r3, kotlin.coroutines.Continuation<? super w7.b0.a> r4) {
                r0 = this;
                r0.f80461b = r1
                r0.f80462c = r2
                r0.f80463d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                w7.b0$a r3 = new w7.b0$a
                oi.l<java.lang.String, kotlin.Unit> r0 = r2.f80462c
                oi.a<kotlin.Unit> r1 = r2.f80463d
                Y0.e r2 = r2.f80461b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w7.b0$a r0 = (w7.b0.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f80460a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f80460a = r2
                Y0.e r4 = r3.f80461b
                java.lang.Object r4 = r4.l(r3)
                if (r4 != r0) goto L23
                return r0
            L23:
                V0.O r4 = (V0.O) r4
                android.graphics.Bitmap r4 = V0.C2542h.a(r4)
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
                r1 = 0
                java.lang.String r4 = p453w7.c0.b(r4, r0, r1)
                int r0 = p453w7.i0.f80492a
                oi.l<java.lang.String, kotlin.Unit> r0 = r3.f80462c
                r0.invoke(r4)
                oi.a<kotlin.Unit> r3 = r3.f80463d
                r3.invoke()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public b0(boolean r1, Y0.e r2, p308oi.l<? super java.lang.String, kotlin.Unit> r3, p308oi.a<kotlin.Unit> r4, kotlin.coroutines.Continuation<? super p453w7.b0> r5) {
            r0 = this;
            r0.f80456b = r1
            r0.f80457c = r2
            r0.f80458d = r3
            r0.f80459e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            w7.b0 r0 = new w7.b0
            oi.l<java.lang.String, kotlin.Unit> r3 = r6.f80458d
            oi.a<kotlin.Unit> r4 = r6.f80459e
            boolean r1 = r6.f80456b
            Y0.e r2 = r6.f80457c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r0.f80455a = r7
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w7.b0 r0 = (p453w7.b0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r6)
            java.lang.Object r6 = r5.f80455a
            Nj.G r6 = (Nj.G) r6
            boolean r0 = r5.f80456b
            if (r0 == 0) goto L21
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            w7.b0$a r1 = new w7.b0$a
            Y0.e r2 = r5.f80457c
            oi.l<java.lang.String, kotlin.Unit> r3 = r5.f80458d
            oi.a<kotlin.Unit> r5 = r5.f80459e
            r4 = 0
            r1.<init>(r2, r3, r5, r4)
            r5 = 2
            Nj.C1699g.c(r6, r0, r4, r1, r5)
        L21:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
