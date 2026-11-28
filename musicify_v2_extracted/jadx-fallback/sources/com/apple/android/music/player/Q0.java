package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playItemCollectionWithShuffle$2", f = "PlayerHelper.kt", l = {236}, m = "invokeSuspend")
public final class Q0 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f46191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z6.f f46192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f46193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f46194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f46195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f46196h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p448w2.a<java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Z6.f f46197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f46199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.CollectionItemView f46200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f46201e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f46202f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<kotlin.Unit> f46203g;

        public a(Z6.f r1, boolean r2, boolean r3, com.apple.android.music.model.CollectionItemView r4, android.content.Context r5, java.lang.String r6, p308oi.a<kotlin.Unit> r7) {
                r0 = this;
                r0.<init>()
                r0.f46197a = r1
                r0.f46198b = r2
                r0.f46199c = r3
                r0.f46200d = r4
                r0.f46201e = r5
                r0.f46202f = r6
                r0.f46203g = r7
                return
        }

        @Override // p448w2.a
        public final void accept(java.lang.Boolean r14) {
                r13 = this;
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                Z6.f r0 = r13.f46197a
                if (r0 == 0) goto L9f
                int r1 = r0.getItemCount()
                if (r1 <= 0) goto L9f
                boolean r1 = r13.f46199c
                r2 = 0
                if (r1 == 0) goto L17
                r1 = r2
                goto L18
            L17:
                r1 = -1
            L18:
                boolean r3 = r0 instanceof p120f9.b
                android.content.Context r4 = r13.f46201e
                java.lang.String r5 = r13.f46202f
                com.apple.android.music.model.CollectionItemView r6 = r13.f46200d
                r7 = 0
                boolean r8 = r13.f46198b
                if (r3 != 0) goto L71
                boolean r3 = r0 instanceof p318p7.a
                if (r3 == 0) goto L3f
                r3 = r0
                p7.a r3 = (p318p7.a) r3
                r9 = 0
                android.os.Bundle r3 = r3.f68116b
                if (r3 == 0) goto L39
                java.lang.String r11 = "medialibrary_pid"
                long r11 = r3.getLong(r11, r9)
                goto L3a
            L39:
                r11 = r9
            L3a:
                int r3 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r3 == 0) goto L3f
                goto L71
            L3f:
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r3 = new com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder
                r3.<init>()
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r3 = r3.shuffleMode(r8)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r1 = r3.globalShuffleMode(r1)
                if (r8 == 0) goto L4f
                r6 = r7
            L4f:
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r1.dataSource(r0, r6)
                java.lang.String r1 = com.apple.android.music.player.L0.o(r4)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r1)
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.recommendationId(r5)
                com.apple.android.music.player.L0 r1 = com.apple.android.music.player.L0.f45981a
                r1.getClass()
                boolean r1 = com.apple.android.music.player.L0.p()
                com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider$Builder r0 = r0.isMirroringRemoteQueue(r1)
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
                goto L95
            L71:
                com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$Builder r3 = new com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$Builder
                r3.<init>()
                com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$Builder r3 = r3.shuffleMode(r8)
                com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$Builder r1 = r3.globalShuffleMode(r1)
                if (r8 == 0) goto L81
                r6 = r7
            L81:
                com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$Builder r0 = r1.dataSource(r0, r6)
                java.lang.String r1 = com.apple.android.music.player.L0.o(r4)
                com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$Builder r0 = r0.playActivityFeatureName(r1)
                com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider$Builder r0 = r0.recommendationId(r5)
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r0 = r0.build()
            L95:
                oi.a<kotlin.Unit> r13 = r13.f46203g
                r13.invoke()
                r13 = 24
                com.apple.android.music.player.L0.E(r2, r13, r4, r0, r14)
            L9f:
                return
        }
    }

    public Q0(com.apple.android.music.model.CollectionItemView r1, android.content.Context r2, Z6.f r3, boolean r4, boolean r5, java.lang.String r6, p308oi.a<kotlin.Unit> r7, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q0> r8) {
            r0 = this;
            r0.f46190b = r1
            r0.f46191c = r2
            r0.f46192d = r3
            r0.f46193e = r4
            r0.f46194f = r5
            r0.f46195g = r6
            r0.f46196h = r7
            r1 = 2
            r0.<init>(r1, r8)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r10, kotlin.coroutines.Continuation<?> r11) {
            r9 = this;
            com.apple.android.music.player.Q0 r0 = new com.apple.android.music.player.Q0
            oi.a<kotlin.Unit> r7 = r9.f46196h
            boolean r4 = r9.f46193e
            boolean r5 = r9.f46194f
            com.apple.android.music.model.CollectionItemView r1 = r9.f46190b
            android.content.Context r2 = r9.f46191c
            Z6.f r3 = r9.f46192d
            java.lang.String r6 = r9.f46195g
            r8 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.player.Q0 r0 = (com.apple.android.music.player.Q0) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f46189a
            com.apple.android.music.model.CollectionItemView r2 = r8.f46190b
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            p020ai.r.b(r9)
            goto L26
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L17:
            p020ai.r.b(r9)
            r8.f46189a = r3
            r9 = 0
            android.content.Context r1 = r8.f46191c
            java.lang.Object r9 = com.apple.android.music.utils.C4153i.b(r2, r1, r9, r3, r8)
            if (r9 != r0) goto L26
            return r0
        L26:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L5c
            com.apple.android.music.player.L0 r9 = com.apple.android.music.player.L0.f45981a
            r9.getClass()
            boolean r9 = com.apple.android.music.player.L0.g(r2)
            if (r9 == 0) goto L3c
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L3c:
            r9 = 0
            boolean r9 = com.apple.android.music.player.L0.e(r9, r2)
            if (r9 != 0) goto L46
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L46:
            com.apple.android.music.player.Q0$a r0 = new com.apple.android.music.player.Q0$a
            oi.a<kotlin.Unit> r7 = r8.f46196h
            Z6.f r1 = r8.f46192d
            boolean r2 = r8.f46193e
            boolean r3 = r8.f46194f
            com.apple.android.music.model.CollectionItemView r4 = r8.f46190b
            android.content.Context r5 = r8.f46191c
            java.lang.String r6 = r8.f46195g
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            com.apple.android.music.player.L0.d(r4, r5, r0)
        L5c:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
