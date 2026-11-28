package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$1", f = "PlaylistEditFragment.kt", l = {1086, 1094}, m = "invokeSuspend")
public final class B1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f38675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.J0 f38676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38677d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Boolean, kotlin.Unit> f38678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f38680c;

        public a(p308oi.l<? super java.lang.Boolean, kotlin.Unit> r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2, long r3, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.B1.a> r5) {
                r0 = this;
                r0.f38678a = r1
                r0.f38679b = r2
                r0.f38680c = r3
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.collection.mediaapi.fragment.B1$a r0 = new com.apple.android.music.collection.mediaapi.fragment.B1$a
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r6.f38679b
                long r3 = r6.f38680c
                oi.l<java.lang.Boolean, kotlin.Unit> r1 = r6.f38678a
                r5 = r8
                r0.<init>(r1, r2, r3, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.B1$a r0 = (com.apple.android.music.collection.mediaapi.fragment.B1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                java.lang.Boolean r3 = java.lang.Boolean.FALSE
                oi.l<java.lang.Boolean, kotlin.Unit> r0 = r2.f38678a
                r0.invoke(r3)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3 = r2.f38679b
                r3.onBackPressed()
                long r0 = r2.f38680c
                r3.E1(r0)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    public B1(p308oi.l r1, Nj.J0 r2, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f38675b = r1
            r0.f38676c = r2
            r0.f38677d = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.collection.mediaapi.fragment.B1 r3 = new com.apple.android.music.collection.mediaapi.fragment.B1
            Nj.J0 r0 = r2.f38676c
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = r2.f38677d
            oi.l<java.lang.Boolean, kotlin.Unit> r2 = r2.f38675b
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.B1 r0 = (com.apple.android.music.collection.mediaapi.fragment.B1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            r12 = this;
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f38674a
            oi.l<java.lang.Boolean, kotlin.Unit> r2 = r12.f38675b
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L21
            if (r0 == r4) goto L1a
            if (r0 != r3) goto L12
            p020ai.r.b(r13)
            goto L72
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1a:
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L1e
            goto L3d
        L1e:
            r0 = move-exception
            r13 = r0
            goto L34
        L21:
            p020ai.r.b(r13)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r2.invoke(r13)
            Nj.J0 r13 = r12.f38676c     // Catch: java.lang.Exception -> L1e
            r12.f38674a = r4     // Catch: java.lang.Exception -> L1e
            java.lang.Object r13 = r13.L(r12)     // Catch: java.lang.Exception -> L1e
            if (r13 != r1) goto L3d
            goto L71
        L34:
            boolean r0 = r13 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L75
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r2.invoke(r13)
        L3d:
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r13 = r12.f38677d
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r13.A1()
            J9.a r0 = r0.getPlaylistSession()
            if (r0 == 0) goto L51
            long r4 = r0.playlistPersistentID()
        L4f:
            r9 = r4
            goto L54
        L51:
            r4 = 0
            goto L4f
        L54:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r13 = r13.A1()
            r13.endSession()
            Xj.c r13 = Nj.Y.f13596a
            Oj.e r13 = Uj.q.f22955a
            com.apple.android.music.collection.mediaapi.fragment.B1$a r6 = new com.apple.android.music.collection.mediaapi.fragment.B1$a
            r11 = 0
            oi.l<java.lang.Boolean, kotlin.Unit> r7 = r12.f38675b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r8 = r12.f38677d
            r6.<init>(r7, r8, r9, r11)
            r12.f38674a = r3
            java.lang.Object r12 = Nj.C1699g.f(r13, r6, r12)
            if (r12 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L75:
            throw r13
    }
}
