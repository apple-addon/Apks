package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1", f = "MediaPlaybackManager.kt", l = {1430}, m = "invokeSuspend")
public final class T extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46223a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.medialibrary.library.MediaLibrary f46224b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M6.d f46225c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.Q f46226d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M6.d.b f46227e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Long f46228f;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$lookupCurrentItemInLibrary$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M6.d.b f46230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.Long f46231c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46232d;

        public a(com.apple.android.music.player.Q r1, M6.d.b r2, java.lang.Long r3, com.apple.android.music.model.CollectionItemView r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.T.a> r5) {
                r0 = this;
                r0.f46229a = r1
                r0.f46230b = r2
                r0.f46231c = r3
                r0.f46232d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.T$a r0 = new com.apple.android.music.player.T$a
                java.lang.Long r3 = r6.f46231c
                com.apple.android.music.model.CollectionItemView r4 = r6.f46232d
                com.apple.android.music.player.Q r1 = r6.f46229a
                M6.d$b r2 = r6.f46230b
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
                com.apple.android.music.player.T$a r0 = (com.apple.android.music.player.T.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r9)
                M6.d$b r9 = r8.f46230b
                int r9 = r9.e()
                java.lang.Long r0 = r8.f46231c
                long r0 = r0.longValue()
                com.apple.android.music.player.Q r2 = r8.f46229a
                z3.w r3 = r2.f46113j
                r4 = 0
                if (r3 == 0) goto L1b
                z3.y r5 = r3.f86992d
                goto L1c
            L1b:
                r5 = r4
            L1c:
                if (r5 == 0) goto L20
                android.os.Bundle r4 = r5.f87167J
            L20:
                if (r3 == 0) goto L92
                if (r5 == 0) goto L92
                if (r4 != 0) goto L27
                goto L92
            L27:
                M6.d$b r6 = M6.d.b.a(r9)
                M6.d$b r7 = M6.d.b.ID_TYPE_PID
                if (r6 != r7) goto L3a
                java.lang.String r6 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
                long r6 = r4.getLong(r6)
                int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r6 == 0) goto L3a
                goto L92
            L3a:
                java.lang.String r6 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
                java.lang.String r6 = r4.getString(r6)
                if (r6 == 0) goto L92
                M6.d$b r9 = M6.d.b.a(r9)
                M6.d$b r7 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
                if (r9 != r7) goto L53
                long r6 = java.lang.Long.parseLong(r6)
                int r9 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                if (r9 == 0) goto L53
                goto L92
            L53:
                android.os.Bundle r9 = new android.os.Bundle
                r9.<init>(r4)
                java.lang.String r0 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
                r1 = 2
                r9.putInt(r0, r1)
                java.lang.String r4 = "com.apple.android.music.playback.metadata.LIKE_STATE"
                r6 = 1
                r9.putInt(r4, r6)
                com.apple.android.music.model.CollectionItemView r8 = r8.f46232d
                if (r8 == 0) goto L79
                boolean r7 = r8.isInLibrary()
                if (r7 == 0) goto L6f
                r1 = r6
            L6f:
                r9.putInt(r0, r1)
                int r8 = r8.getLikeState()
                r9.putInt(r4, r8)
            L79:
                z3.w$b r8 = r3.a()
                z3.y$a r0 = r5.a()
                r0.f87201I = r9
                z3.y r9 = new z3.y
                r9.<init>(r0)
                r8.f87011k = r9
                z3.w r8 = r8.a()
                r9 = 0
                r2.P(r8, r9)
            L92:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public T(com.apple.android.medialibrary.library.MediaLibrary r1, M6.d r2, com.apple.android.music.player.Q r3, M6.d.b r4, java.lang.Long r5, kotlin.coroutines.Continuation<? super com.apple.android.music.player.T> r6) {
            r0 = this;
            r0.f46224b = r1
            r0.f46225c = r2
            r0.f46226d = r3
            r0.f46227e = r4
            r0.f46228f = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
            r7 = this;
            com.apple.android.music.player.T r0 = new com.apple.android.music.player.T
            M6.d$b r4 = r7.f46227e
            java.lang.Long r5 = r7.f46228f
            com.apple.android.medialibrary.library.MediaLibrary r1 = r7.f46224b
            M6.d r2 = r7.f46225c
            com.apple.android.music.player.Q r3 = r7.f46226d
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.T r0 = (com.apple.android.music.player.T) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            r10 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r10.f46223a
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            p020ai.r.b(r11)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            goto L41
        Le:
            r0 = move-exception
            r10 = r0
            goto L6d
        L11:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L19:
            p020ai.r.b(r11)
            com.apple.android.medialibrary.library.MediaLibrary r11 = r10.f46224b     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            M6.d r1 = r10.f46225c     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            zh.m r11 = r11.P(r1)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            r10.f46223a = r2     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            Nj.l r1 = new Nj.l     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r10)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            r1.<init>(r2, r4)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            r1.s()     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            lh.f r2 = new lh.f     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            r2.<init>(r1)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            r11.b(r2)     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            java.lang.Object r11 = r1.r()     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            if (r11 != r0) goto L41
            return r0
        L41:
            com.apple.android.medialibrary.results.l r11 = (com.apple.android.medialibrary.results.l) r11     // Catch: java.lang.Throwable -> Le java.lang.Exception -> L73
            int r0 = r11.getItemCount()     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            if (r0 <= 0) goto L56
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r11.getItemAtIndex(r0)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            r8 = r0
            goto L57
        L50:
            r0 = move-exception
            r10 = r0
            r3 = r11
            goto L6d
        L54:
            r3 = r11
            goto L73
        L56:
            r8 = r3
        L57:
            com.apple.android.music.player.Q r5 = r10.f46226d     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            Uj.d r0 = r5.f46110g     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            com.apple.android.music.player.T$a r4 = new com.apple.android.music.player.T$a     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            M6.d$b r6 = r10.f46227e     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            java.lang.Long r7 = r10.f46228f     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            r10 = 3
            Nj.C1699g.c(r0, r3, r3, r4, r10)     // Catch: java.lang.Throwable -> L50 java.lang.Exception -> L54
            r11.release()
            goto L78
        L6d:
            if (r3 == 0) goto L72
            r3.release()
        L72:
            throw r10
        L73:
            if (r3 == 0) goto L78
            r3.release()
        L78:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
