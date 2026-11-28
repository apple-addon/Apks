package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements p509z3.F, com.apple.android.music.playback.controller.MediaPlayerController.Listener, com.apple.android.music.player.C3946m0.c, com.apple.android.music.playback.player.TimedTextOutput {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f46103k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.player.C3946m0 f46104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f46105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f46106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.player.Z0 f46107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p509z3.W f46108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B3.c f46109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uj.C2505d f46110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uj.C2505d f46111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Uj.C2505d f46112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p509z3.C7059w f46113j;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setPlayWhenReady$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class A extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46114a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46115b;

        public A(com.apple.android.music.player.Q r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.A> r3) {
                r0 = this;
                r0.f46114a = r1
                r0.f46115b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$A r2 = new com.apple.android.music.player.Q$A
                com.apple.android.music.player.Q r0 = r1.f46114a
                boolean r1 = r1.f46115b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$A r0 = (com.apple.android.music.player.Q.A) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                com.apple.android.music.player.Q r4 = r3.f46114a
                java.util.ArrayList r4 = r4.f46106c
                java.util.Iterator r4 = r4.iterator()
            Ld:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L20
                java.lang.Object r0 = r4.next()
                z3.F$c r0 = (z3.F.c) r0
                r1 = 1
                boolean r2 = r3.f46115b
                r0.onPlayWhenReadyChanged(r2, r1)
                goto Ld
            L20:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setRepeatMode$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46117b;

        public B(com.apple.android.music.player.Q r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.B> r3) {
                r0 = this;
                r0.f46116a = r1
                r0.f46117b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$B r2 = new com.apple.android.music.player.Q$B
                com.apple.android.music.player.Q r0 = r1.f46116a
                int r1 = r1.f46117b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$B r0 = (com.apple.android.music.player.Q.B) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.Q r3 = r2.f46116a
                java.util.ArrayList r3 = r3.f46106c
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r3.next()
                z3.F$c r0 = (z3.F.c) r0
                int r1 = r2.f46117b
                r0.onRepeatModeChanged(r1)
                goto Ld
            L1f:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setShuffleModeEnabled$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46119b;

        public C(com.apple.android.music.player.Q r1, boolean r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.C> r3) {
                r0 = this;
                r0.f46118a = r1
                r0.f46119b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$C r2 = new com.apple.android.music.player.Q$C
                com.apple.android.music.player.Q r0 = r1.f46118a
                boolean r1 = r1.f46119b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$C r0 = (com.apple.android.music.player.Q.C) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.Q r3 = r2.f46118a
                java.util.ArrayList r3 = r3.f46106c
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r3.next()
                z3.F$c r0 = (z3.F.c) r0
                boolean r1 = r2.f46119b
                r0.onShuffleModeEnabledChanged(r1)
                goto Ld
            L1f:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$skipToNext$2", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class D extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p509z3.C7059w f46121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46122c;

        public D(com.apple.android.music.player.Q r1, p509z3.C7059w r2, int r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.D> r4) {
                r0 = this;
                r0.f46120a = r1
                r0.f46121b = r2
                r0.f46122c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.Q$D r3 = new com.apple.android.music.player.Q$D
                z3.w r0 = r2.f46121b
                int r1 = r2.f46122c
                com.apple.android.music.player.Q r2 = r2.f46120a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$D r0 = (com.apple.android.music.player.Q.D) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                com.apple.android.music.player.Q r5 = r4.f46120a
                java.util.ArrayList r0 = r5.f46106c
                java.util.Iterator r0 = r0.iterator()
            Ld:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L2c
                java.lang.Object r1 = r0.next()
                z3.F$c r1 = (z3.F.c) r1
                com.apple.android.music.player.Z0 r2 = r5.f46107d
                r3 = 0
                r1.onTimelineChanged(r2, r3)
                z3.w r2 = r4.f46121b
                z3.y r2 = r2.f86992d
                r1.onMediaMetadataChanged(r2)
                int r2 = r4.f46122c
                r1.onPlaybackStateChanged(r2)
                goto Ld
            L2c:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class E extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                java.util.Objects.toString(r1)
                java.util.Objects.toString(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$stop$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class F extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46123a;

        public F(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.F> r2) {
                r0 = this;
                r0.f46123a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$F r1 = new com.apple.android.music.player.Q$F
                com.apple.android.music.player.Q r0 = r0.f46123a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$F r0 = (com.apple.android.music.player.Q.F) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.Q r2 = r2.f46123a
                java.util.ArrayList r2 = r2.f46106c
                java.util.Iterator r2 = r2.iterator()
            Ld:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L22
                java.lang.Object r3 = r2.next()
                z3.F$c r3 = (z3.F.c) r3
                r0 = 1
                r3.onPlaybackStateChanged(r0)
                r1 = 0
                r3.onPlayWhenReadyChanged(r1, r0)
                goto Ld
            L22:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C3876a {
        public static final int a(int r2, boolean r3) {
                r0 = 1
                if (r2 == 0) goto Le
                r1 = 2
                if (r2 == r0) goto L9
                if (r2 == r1) goto Lc
                goto Le
            L9:
                if (r3 == 0) goto Lc
                return r1
            Lc:
                r2 = 3
                return r2
            Le:
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$clearMediaItems$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3877b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46124a;

        public C3877b(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.C3877b> r2) {
                r0 = this;
                r0.f46124a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$b r1 = new com.apple.android.music.player.Q$b
                com.apple.android.music.player.Q r0 = r0.f46124a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$b r0 = (com.apple.android.music.player.Q.C3877b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                com.apple.android.music.player.Q r3 = r3.f46124a
                java.util.ArrayList r4 = r3.f46106c
                java.util.Iterator r4 = r4.iterator()
            Ld:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L2a
                java.lang.Object r0 = r4.next()
                z3.F$c r0 = (z3.F.c) r0
                com.apple.android.music.player.Z0 r1 = r3.f46107d
                r2 = 0
                r0.onTimelineChanged(r1, r2)
                r1 = 0
                r2 = 3
                r0.onMediaItemTransition(r1, r2)
                z3.y r1 = p509z3.y.f87122L
                r0.onMediaMetadataChanged(r1)
                goto Ld
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onAvailableTracksChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3878c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> f46126b;

        public C3878c(com.apple.android.music.player.Q r1, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.C3878c> r3) {
                r0 = this;
                r0.f46125a = r1
                r0.f46126b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$c r2 = new com.apple.android.music.player.Q$c
                com.apple.android.music.player.Q r0 = r1.f46125a
                java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r1 = r1.f46126b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$c r0 = (com.apple.android.music.player.Q.C3878c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                android.os.Bundle r7 = new android.os.Bundle
                r7.<init>()
                java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r0 = r6.f46126b
                r1 = r0
                java.util.Collection r1 = (java.util.Collection) r1
                r2 = 0
                com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r3 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo[r2]
                java.lang.Object[] r1 = r1.toArray(r3)
                com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r1 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo[]) r1
                com.apple.android.music.playback.PlaybackExtras.putAvailableTracks(r7, r1)
                com.apple.android.music.player.Q r6 = r6.f46125a
                com.apple.android.music.player.m0 r1 = r6.f46104a
                J4.A1$b r1 = r1.f46986b
                if (r1 == 0) goto L2f
                J4.r4 r3 = new J4.r4
                java.lang.String r4 = "com.apple.android.music.playback.event.EVENT_TRACKS_CHANGED"
                android.os.Bundle r5 = android.os.Bundle.EMPTY
                r3.<init>(r4, r5)
                r1.a(r3, r7)
            L2f:
                com.apple.android.music.player.m0 r6 = r6.f46104a
                android.os.Bundle r7 = new android.os.Bundle
                r7.<init>()
                java.util.Collection r0 = (java.util.Collection) r0
                com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r1 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo[r2]
                java.lang.Object[] r0 = r0.toArray(r1)
                com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r0 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo[]) r0
                com.apple.android.music.playback.PlaybackExtras.putAvailableTracks(r7, r0)
                r6.j(r7)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onBufferingStateChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3879d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46129c;

        public C3879d(com.apple.android.music.playback.controller.MediaPlayerController r1, boolean r2, com.apple.android.music.player.Q r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.C3879d> r4) {
                r0 = this;
                r0.f46127a = r1
                r0.f46128b = r2
                r0.f46129c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.Q$d r3 = new com.apple.android.music.player.Q$d
                boolean r0 = r2.f46128b
                com.apple.android.music.player.Q r1 = r2.f46129c
                com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46127a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$d r0 = (com.apple.android.music.player.Q.C3879d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                com.apple.android.music.playback.controller.MediaPlayerController r5 = r4.f46127a
                r5.getPlaybackState()
                boolean r0 = r4.f46128b
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L11
                goto L21
            L11:
                int r0 = r5.getPlaybackState()
                if (r0 == r2) goto L20
                int r5 = r5.getPlaybackState()
                if (r5 != r1) goto L1e
                goto L20
            L1e:
                r1 = r2
                goto L21
            L20:
                r1 = 3
            L21:
                com.apple.android.music.player.Q r4 = r4.f46129c
                java.util.ArrayList r5 = r4.f46106c
                java.util.Iterator r5 = r5.iterator()
            L29:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L40
                java.lang.Object r0 = r5.next()
                z3.F$c r0 = (z3.F.c) r0
                r0.onPlaybackStateChanged(r1)
                boolean r3 = r4.getPlayWhenReady()
                r0.onPlayWhenReadyChanged(r3, r2)
                goto L29
            L40:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onCurrentItemChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3880e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.model.PlayerQueueItem f46130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.model.PlayerQueueItem f46131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46132c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46133d;

        public C3880e(com.apple.android.music.playback.model.PlayerQueueItem r1, com.apple.android.music.playback.model.PlayerQueueItem r2, com.apple.android.music.player.Q r3, com.apple.android.music.playback.controller.MediaPlayerController r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.C3880e> r5) {
                r0 = this;
                r0.f46130a = r1
                r0.f46131b = r2
                r0.f46132c = r3
                r0.f46133d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.Q$e r0 = new com.apple.android.music.player.Q$e
                com.apple.android.music.player.Q r3 = r6.f46132c
                com.apple.android.music.playback.controller.MediaPlayerController r4 = r6.f46133d
                com.apple.android.music.playback.model.PlayerQueueItem r1 = r6.f46130a
                com.apple.android.music.playback.model.PlayerQueueItem r2 = r6.f46131b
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
                com.apple.android.music.player.Q$e r0 = (com.apple.android.music.player.Q.C3880e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r13)
                com.apple.android.music.playback.model.PlayerQueueItem r13 = r12.f46130a
                if (r13 == 0) goto L12
                com.apple.android.music.playback.model.PlayerMediaItem r0 = r13.getItem()
                if (r0 == 0) goto L12
                r0.getTitle()
            L12:
                com.apple.android.music.playback.model.PlayerQueueItem r0 = r12.f46131b
                if (r0 == 0) goto L1f
                com.apple.android.music.playback.model.PlayerMediaItem r1 = r0.getItem()
                if (r1 == 0) goto L1f
                r1.getTitle()
            L1f:
                if (r13 == 0) goto L2a
                long r1 = r13.getPlaybackQueueId()
                java.lang.Long r3 = new java.lang.Long
                r3.<init>(r1)
            L2a:
                if (r0 == 0) goto L35
                long r1 = r0.getPlaybackQueueId()
                java.lang.Long r3 = new java.lang.Long
                r3.<init>(r1)
            L35:
                com.apple.android.music.player.Q r7 = r12.f46132c
                com.apple.android.music.player.m0 r1 = r7.f46104a
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>()
                r1.j(r2)
                z3.W r1 = p509z3.W.f86688d
                r7.f46108e = r1
                r1 = 0
                if (r0 == 0) goto L138
                com.apple.android.music.player.P r2 = com.apple.android.music.player.P.f46089a
                com.apple.android.music.playback.controller.MediaPlayerController r12 = r12.f46133d
                r2.getClass()
                z3.w r12 = com.apple.android.music.player.P.e(r12, r0)
                r2 = 0
                if (r12 == 0) goto L5d
                z3.y r3 = r12.f86992d
                if (r3 == 0) goto L5d
                java.lang.CharSequence r3 = r3.f87169a
                goto L5e
            L5d:
                r3 = r2
            L5e:
                if (r12 == 0) goto L63
                r12.hashCode()
            L63:
                r4 = -999(0xfffffffffffffc19, float:NaN)
                if (r12 == 0) goto L7a
                z3.y r5 = r12.f86992d
                if (r5 == 0) goto L7a
                android.os.Bundle r5 = r5.f87167J
                if (r5 == 0) goto L7a
                java.lang.String r6 = "com.apple.android.music.playback.metadata.LIKE_STATE"
                int r5 = r5.getInt(r6, r4)
                java.lang.Integer r6 = new java.lang.Integer
                r6.<init>(r5)
            L7a:
                if (r12 == 0) goto L8f
                z3.y r5 = r12.f86992d
                if (r5 == 0) goto L8f
                android.os.Bundle r5 = r5.f87167J
                if (r5 == 0) goto L8f
                java.lang.String r6 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
                int r4 = r5.getInt(r6, r4)
                java.lang.Integer r5 = new java.lang.Integer
                r5.<init>(r4)
            L8f:
                java.util.Objects.toString(r3)
                if (r12 == 0) goto L138
                r7.P(r12, r1)
                z3.w r12 = r7.f46113j
                if (r12 == 0) goto La2
                z3.y r12 = r12.f86992d
                if (r12 == 0) goto La2
                android.os.Bundle r12 = r12.f87167J
                goto La3
            La2:
                r12 = r2
            La3:
                if (r12 == 0) goto Lb0
                java.lang.String r3 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
                long r3 = r12.getLong(r3)
                java.lang.Long r3 = java.lang.Long.valueOf(r3)
                goto Lb1
            Lb0:
                r3 = r2
            Lb1:
                if (r12 == 0) goto Lba
                java.lang.String r4 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
                java.lang.String r4 = r12.getString(r4)
                goto Lbb
            Lba:
                r4 = r2
            Lbb:
                if (r12 == 0) goto L124
                r5 = 0
                if (r3 != 0) goto Lc3
            Lc1:
                r8 = r5
                goto Lce
            Lc3:
                long r8 = r3.longValue()
                int r12 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r12 != 0) goto Lc1
                if (r4 != 0) goto Lc1
                goto L124
            Lce:
                com.apple.android.medialibrary.library.MediaLibrary r5 = com.apple.android.medialibrary.library.a.d0()
                if (r5 != 0) goto Ld5
                goto L124
            Ld5:
                if (r3 != 0) goto Ld8
                goto Le0
            Ld8:
                long r10 = r3.longValue()
                int r12 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
                if (r12 == 0) goto Le2
            Le0:
                r12 = r3
                goto Lee
            Le2:
                if (r4 == 0) goto Led
                long r10 = java.lang.Long.parseLong(r4)
                java.lang.Long r12 = java.lang.Long.valueOf(r10)
                goto Lee
            Led:
                r12 = r2
            Lee:
                if (r12 != 0) goto Lf1
                goto L124
            Lf1:
                if (r3 != 0) goto Lf4
                goto Lfc
            Lf4:
                long r3 = r3.longValue()
                int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
                if (r3 == 0) goto L100
            Lfc:
                M6.d$b r3 = M6.d.b.ID_TYPE_PID
            Lfe:
                r8 = r3
                goto L103
            L100:
                M6.d$b r3 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
                goto Lfe
            L103:
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
                long r9 = r12.longValue()
                M6.d r6 = new M6.d
                r6.<init>(r3, r8, r9)
                r3 = r5
                com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
                boolean r3 = r3.isReady()
                if (r3 == 0) goto L124
                com.apple.android.music.player.T r4 = new com.apple.android.music.player.T
                r10 = 0
                r9 = r12
                r4.<init>(r5, r6, r7, r8, r9, r10)
                r12 = 3
                Uj.d r3 = r7.f46112i
                Nj.C1699g.c(r3, r2, r2, r4, r12)
            L124:
                if (r13 == 0) goto L133
                long r2 = r13.getPlaybackQueueId()
                long r4 = r0.getPlaybackQueueId()
                int r12 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r12 != 0) goto L133
                goto L138
            L133:
                com.apple.android.music.player.m0 r12 = r7.f46104a
                r12.g()
            L138:
                android.os.Bundle r12 = android.os.Bundle.EMPTY
                J4.A1$a r2 = new J4.A1$a
                r3 = 1
                r2.<init>(r12, r3, r1, r1)
                if (r0 != 0) goto L144
                if (r13 == 0) goto L145
            L144:
                r1 = r3
            L145:
                com.apple.android.music.player.m0 r12 = r7.f46104a
                J4.A1$b r12 = r12.f46986b
                if (r12 == 0) goto L14e
                r12.f(r1, r2)
            L14e:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.Q$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onMediaPlayerControllerChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class C3881f extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46134a;

        public C3881f(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.C3881f> r2) {
                r0 = this;
                r0.f46134a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$f r1 = new com.apple.android.music.player.Q$f
                com.apple.android.music.player.Q r0 = r0.f46134a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$f r0 = (com.apple.android.music.player.Q.C3881f) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.Q r2 = r2.f46134a
                java.util.ArrayList r3 = r2.f46106c
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L21
                java.lang.Object r0 = r3.next()
                z3.F$c r0 = (z3.F.c) r0
                z3.o r1 = r2.Q()
                r0.onDeviceInfoChanged(r1)
                goto Ld
            L21:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onMetadataUpdated$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.model.PlayerQueueItem f46135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46137c;

        public g(com.apple.android.music.playback.model.PlayerQueueItem r1, com.apple.android.music.player.Q r2, com.apple.android.music.playback.controller.MediaPlayerController r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.g> r4) {
                r0 = this;
                r0.f46135a = r1
                r0.f46136b = r2
                r0.f46137c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.Q$g r3 = new com.apple.android.music.player.Q$g
                com.apple.android.music.player.Q r0 = r2.f46136b
                com.apple.android.music.playback.controller.MediaPlayerController r1 = r2.f46137c
                com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.f46135a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$g r0 = (com.apple.android.music.player.Q.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                com.apple.android.music.playback.model.PlayerQueueItem r5 = r4.f46135a
                r5.getPlaybackQueueId()
                com.apple.android.music.player.Q r0 = r4.f46136b
                z3.w r1 = r0.f46113j
                r2 = 0
                if (r1 == 0) goto L29
                z3.w$b r1 = r1.a()
                com.apple.android.music.player.P r3 = com.apple.android.music.player.P.f46089a
                com.apple.android.music.playback.controller.MediaPlayerController r4 = r4.f46137c
                r3.getClass()
                z3.y r4 = com.apple.android.music.player.P.f(r4, r5)
                r1.f87011k = r4
                z3.w r4 = r1.a()
                r0.P(r4, r2)
            L29:
                android.os.Bundle r4 = android.os.Bundle.EMPTY
                J4.A1$a r5 = new J4.A1$a
                r1 = 1
                r5.<init>(r4, r1, r2, r2)
                com.apple.android.music.player.m0 r4 = r0.f46104a
                J4.A1$b r4 = r4.f46986b
                if (r4 == 0) goto L3a
                r4.f(r1, r5)
            L3a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackAudioVariantChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.player.PlaybackFormat f46140c;

        public h(com.apple.android.music.player.Q r1, int r2, com.apple.android.music.playback.player.PlaybackFormat r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.h> r4) {
                r0 = this;
                r0.f46138a = r1
                r0.f46139b = r2
                r0.f46140c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.Q$h r3 = new com.apple.android.music.player.Q$h
                int r0 = r2.f46139b
                com.apple.android.music.playback.player.PlaybackFormat r1 = r2.f46140c
                com.apple.android.music.player.Q r2 = r2.f46138a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$h r0 = (com.apple.android.music.player.Q.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                android.os.Bundle r5 = new android.os.Bundle
                r5.<init>()
                java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT"
                int r1 = r4.f46139b
                r5.putInt(r0, r1)
                com.apple.android.music.playback.player.PlaybackFormat r0 = r4.f46140c
                com.apple.android.music.playback.PlaybackExtras.putPlaybackFormat(r5, r0)
                com.apple.android.music.player.Q r4 = r4.f46138a
                com.apple.android.music.player.m0 r0 = r4.f46104a
                J4.A1$b r0 = r0.f46986b
                if (r0 == 0) goto L2a
                J4.r4 r1 = new J4.r4
                java.lang.String r2 = "com.apple.android.music.playback.event.EVENT_AUDIO_VARIANT_CHANGED"
                android.os.Bundle r3 = android.os.Bundle.EMPTY
                r1.<init>(r2, r3)
                r0.a(r1, r5)
            L2a:
                com.apple.android.music.player.m0 r4 = r4.f46104a
                r4.j(r5)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackError$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46141a;

        public i(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.i> r2) {
                r0 = this;
                r0.f46141a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$i r1 = new com.apple.android.music.player.Q$i
                com.apple.android.music.player.Q r0 = r0.f46141a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$i r0 = (com.apple.android.music.player.Q.i) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.Q r2 = r2.f46141a
                com.apple.android.music.player.m0 r2 = r2.f46104a
                J4.A1$b r2 = r2.f46986b
                if (r2 == 0) goto L19
                J4.r4 r3 = new J4.r4
                android.os.Bundle r0 = android.os.Bundle.EMPTY
                java.lang.String r1 = "com.apple.android.music.playback.event.EVENT_OVERWRITE_CAST_REMOTE_QUEUE"
                r3.<init>(r1, r0)
                r2.a(r3, r0)
            L19:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackError$2", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class j extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.model.MediaPlayerException f46142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46143b;

        public j(com.apple.android.music.playback.model.MediaPlayerException r1, com.apple.android.music.player.Q r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.j> r3) {
                r0 = this;
                r0.f46142a = r1
                r0.f46143b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$j r2 = new com.apple.android.music.player.Q$j
                com.apple.android.music.playback.model.MediaPlayerException r0 = r1.f46142a
                com.apple.android.music.player.Q r1 = r1.f46143b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$j r0 = (com.apple.android.music.player.Q.j) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r14)
                com.apple.android.music.playback.model.MediaPlayerException r14 = r13.f46142a
                r14.getType()
                java.lang.Throwable r0 = r14.getCause()
                r14.getMessage()
                java.util.Map r1 = r14.getExtraParams()
                java.util.Objects.toString(r0)
                java.util.Objects.toString(r1)
                java.lang.Throwable r0 = r14.getCause()
                boolean r1 = r0 instanceof com.apple.android.music.playback.model.PlaybackQueueReplaceException
                com.apple.android.music.player.Q r13 = r13.f46143b
                if (r1 == 0) goto L50
                com.apple.android.music.player.m0 r1 = r13.f46104a
                J4.A1$b r1 = r1.f46986b
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>()
                com.apple.android.music.playback.model.PlaybackQueueReplaceException r0 = (com.apple.android.music.playback.model.PlaybackQueueReplaceException) r0
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider r3 = r0.getQueueItemProvider()
                java.lang.String r4 = "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER"
                r2.putParcelable(r4, r3)
                java.lang.String r3 = "com.apple.android.music.playback.event.EXTRA_QUEUE_REPLACE_REMAINING_COUNT"
                int r0 = r0.getRemainingItemCount()
                r2.putInt(r3, r0)
                if (r1 == 0) goto L50
                J4.r4 r0 = new J4.r4
                java.lang.String r3 = "com.apple.android.music.playback.event.EVENT_QUEUE_REPLACE_EXCEPTION"
                android.os.Bundle r4 = android.os.Bundle.EMPTY
                r0.<init>(r3, r4)
                r1.a(r0, r2)
            L50:
                int r0 = r14.getType()
                r1 = 14
                if (r0 != r1) goto L8a
                z3.w r0 = r13.f46113j
                if (r0 == 0) goto L8a
                z3.y r0 = r0.f86992d
                if (r0 == 0) goto L8a
                android.os.Bundle r0 = r0.f87167J
                if (r0 == 0) goto L8a
                java.lang.String r2 = "com.apple.android.music.playback.metadata.IS_LIVE_RADIO_STATION"
                r3 = 0
                boolean r0 = r0.getBoolean(r2, r3)
                r2 = 1
                if (r0 != r2) goto L8a
                com.apple.android.music.playback.model.MediaPlayerException r0 = new com.apple.android.music.playback.model.MediaPlayerException
                int r2 = r14.getType()
                com.apple.android.music.playback.util.FailedActionException r3 = new com.apple.android.music.playback.util.FailedActionException
                java.lang.String r4 = r14.getMessage()
                if (r4 != 0) goto L7e
                java.lang.String r4 = "Radio station playback failed"
            L7e:
                java.lang.Throwable r5 = r14.getCause()
                r3.<init>(r4, r5)
                r0.<init>(r2, r3)
                r8 = r0
                goto L8b
            L8a:
                r8 = r14
            L8b:
                z3.D r6 = new z3.D
                android.os.Bundle r10 = android.os.Bundle.EMPTY
                long r11 = android.os.SystemClock.elapsedRealtime()
                java.lang.String r7 = "com.apple.android.music.playback.event.PLAYBACK_ERROR"
                r9 = 1000(0x3e8, float:1.401E-42)
                r6.<init>(r7, r8, r9, r10, r11)
                java.util.ArrayList r0 = r13.f46106c
                java.util.Iterator r2 = r0.iterator()
            La0:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto Lb0
                java.lang.Object r3 = r2.next()
                z3.F$c r3 = (z3.F.c) r3
                r3.onPlayerError(r6)
                goto La0
            Lb0:
                int r14 = r14.getType()
                if (r14 != r1) goto Ld9
                com.apple.android.music.player.m0 r14 = r13.f46104a
                com.apple.android.music.playback.controller.MediaPlayerController r14 = r14.f46992h
                com.apple.android.music.playback.model.PlayerQueueItem r14 = r14.getCurrentItem()
                if (r14 != 0) goto Ld9
                r14 = 0
                r13.f46113j = r14
                java.util.Iterator r13 = r0.iterator()
            Lc7:
                boolean r14 = r13.hasNext()
                if (r14 == 0) goto Ld9
                java.lang.Object r14 = r13.next()
                z3.F$c r14 = (z3.F.c) r14
                z3.y r0 = p509z3.y.f87122L
                r14.onMediaMetadataChanged(r0)
                goto Lc7
            Ld9:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackModeChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackModeContainer f46145b;

        public k(com.apple.android.music.player.Q r1, com.apple.android.music.playback.queue.PlaybackModeContainer r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.k> r3) {
                r0 = this;
                r0.f46144a = r1
                r0.f46145b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$k r2 = new com.apple.android.music.player.Q$k
                com.apple.android.music.player.Q r0 = r1.f46144a
                com.apple.android.music.playback.queue.PlaybackModeContainer r1 = r1.f46145b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$k r0 = (com.apple.android.music.player.Q.k) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r11)
                com.apple.android.music.player.Q r11 = r10.f46144a
                java.util.ArrayList r0 = r11.f46106c
                java.util.Iterator r0 = r0.iterator()
            Ld:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto Lb1
                java.lang.Object r1 = r0.next()
                z3.F$c r1 = (z3.F.c) r1
                r2 = 1
                r3 = 0
                com.apple.android.music.playback.queue.PlaybackModeContainer r4 = r10.f46145b
                if (r4 == 0) goto L31
                boolean r5 = r4.didShuffleModeChange()
                if (r5 != r2) goto L31
                int r5 = r4.getShuffleMode()
                if (r5 != r2) goto L2d
                r5 = r2
                goto L2e
            L2d:
                r5 = r3
            L2e:
                r1.onShuffleModeEnabledChanged(r5)
            L31:
                if (r4 == 0) goto L4b
                boolean r5 = r4.didRepeatModeChanged()
                if (r5 != r2) goto L4b
                int r5 = r4.getRepeatMode()
                if (r5 == 0) goto L47
                if (r5 == r2) goto L45
                r6 = 2
                if (r5 == r6) goto L48
                goto L47
            L45:
                r6 = r2
                goto L48
            L47:
                r6 = r3
            L48:
                r1.onRepeatModeChanged(r6)
            L4b:
                if (r4 == 0) goto Ld
                boolean r5 = r4.didContinuousPlaybackModeChanged()
                if (r5 != r2) goto Ld
                int r4 = r4.getContinuousPlaybackMode()
                if (r4 != r2) goto Ld
                com.apple.android.music.player.m0 r2 = r11.f46104a
                com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
                com.apple.android.music.playback.model.PlayerQueueItem r2 = r2.getCurrentItem()
                if (r2 != 0) goto L64
                goto Ld
            L64:
                com.apple.android.music.player.Z0 r4 = new com.apple.android.music.player.Z0
                r4.<init>()
                java.util.List r2 = Bd.c.l(r2)
                java.util.Collection r2 = (java.util.Collection) r2
                com.apple.android.music.player.m0 r5 = r11.f46104a
                com.apple.android.music.playback.controller.MediaPlayerController r6 = r5.f46992h
                java.util.List r6 = r6.getQueueItems()
                java.lang.String r7 = "getQueueItems(...)"
                kotlin.jvm.internal.l.f(r6, r7)
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.ArrayList r2 = p042bi.v.u0(r6, r2)
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.Iterator r2 = r2.iterator()
            L8b:
                boolean r7 = r2.hasNext()
                if (r7 == 0) goto La8
                java.lang.Object r7 = r2.next()
                com.apple.android.music.playback.model.PlayerQueueItem r7 = (com.apple.android.music.playback.model.PlayerQueueItem) r7
                com.apple.android.music.player.P r8 = com.apple.android.music.player.P.f46089a
                com.apple.android.music.playback.controller.MediaPlayerController r9 = r5.f46992h
                r8.getClass()
                z3.w r7 = com.apple.android.music.player.P.e(r9, r7)
                if (r7 == 0) goto L8b
                r6.add(r7)
                goto L8b
            La8:
                r4.f46317e = r6
                r11.f46107d = r4
                r1.onTimelineChanged(r4, r3)
                goto Ld
            Lb1:
                com.apple.android.music.player.m0 r10 = r11.f46104a
                r10.g()
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackQueueChanged$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class l extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.model.PlayerQueueItem f46147b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> f46148c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46149d;

        public l(com.apple.android.music.player.Q r1, com.apple.android.music.playback.model.PlayerQueueItem r2, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r3, com.apple.android.music.playback.controller.MediaPlayerController r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.l> r5) {
                r0 = this;
                r0.f46146a = r1
                r0.f46147b = r2
                r0.f46148c = r3
                r0.f46149d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.Q$l r0 = new com.apple.android.music.player.Q$l
                java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r3 = r6.f46148c
                com.apple.android.music.playback.controller.MediaPlayerController r4 = r6.f46149d
                com.apple.android.music.player.Q r1 = r6.f46146a
                com.apple.android.music.playback.model.PlayerQueueItem r2 = r6.f46147b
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
                com.apple.android.music.player.Q$l r0 = (com.apple.android.music.player.Q.l) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r6)
                com.apple.android.music.player.Z0 r6 = new com.apple.android.music.player.Z0
                r6.<init>()
                com.apple.android.music.playback.model.PlayerQueueItem r0 = r5.f46147b
                java.util.List r0 = Bd.c.l(r0)
                java.util.Collection r0 = (java.util.Collection) r0
                java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r1 = r5.f46148c
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.ArrayList r0 = p042bi.v.u0(r1, r0)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.util.Iterator r0 = r0.iterator()
            L23:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L40
                java.lang.Object r2 = r0.next()
                com.apple.android.music.playback.model.PlayerQueueItem r2 = (com.apple.android.music.playback.model.PlayerQueueItem) r2
                com.apple.android.music.player.P r3 = com.apple.android.music.player.P.f46089a
                com.apple.android.music.playback.controller.MediaPlayerController r4 = r5.f46149d
                r3.getClass()
                z3.w r2 = com.apple.android.music.player.P.e(r4, r2)
                if (r2 == 0) goto L23
                r1.add(r2)
                goto L23
            L40:
                r6.f46317e = r1
                com.apple.android.music.player.Q r5 = r5.f46146a
                r5.f46107d = r6
                java.util.ArrayList r6 = r5.f46106c
                java.util.Iterator r6 = r6.iterator()
            L4c:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L5f
                java.lang.Object r0 = r6.next()
                z3.F$c r0 = (z3.F.c) r0
                com.apple.android.music.player.Z0 r1 = r5.f46107d
                r2 = 0
                r0.onTimelineChanged(r1, r2)
                goto L4c
            L5f:
                com.apple.android.music.player.m0 r6 = r5.f46104a
                r6.g()
                com.apple.android.music.player.m0 r5 = r5.f46104a
                android.os.Bundle r6 = new android.os.Bundle
                r6.<init>()
                r5.j(r6)
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackStateChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46150a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46151b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46152c;

        public m(com.apple.android.music.player.Q r1, int r2, com.apple.android.music.playback.controller.MediaPlayerController r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.m> r4) {
                r0 = this;
                r0.f46150a = r1
                r0.f46151b = r2
                r0.f46152c = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.Q$m r3 = new com.apple.android.music.player.Q$m
                int r0 = r2.f46151b
                com.apple.android.music.playback.controller.MediaPlayerController r1 = r2.f46152c
                com.apple.android.music.player.Q r2 = r2.f46150a
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$m r0 = (com.apple.android.music.player.Q.m) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                com.apple.android.music.player.Q r5 = r4.f46150a
                java.util.ArrayList r0 = r5.f46106c
                java.util.Iterator r0 = r0.iterator()
            Ld:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L34
                java.lang.Object r1 = r0.next()
                z3.F$c r1 = (z3.F.c) r1
                r5.isPlaying()
                com.apple.android.music.playback.controller.MediaPlayerController r2 = r4.f46152c
                boolean r2 = r2.isBuffering()
                int r3 = r4.f46151b
                int r2 = com.apple.android.music.player.Q.C3876a.a(r3, r2)
                r1.onPlaybackStateChanged(r2)
                boolean r2 = r5.getPlayWhenReady()
                r3 = 1
                r1.onPlayWhenReadyChanged(r2, r3)
                goto Ld
            L34:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlaybackStateUpdated$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46154b;

        public n(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.player.Q r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f46153a = r2
                r0.f46154b = r1
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$n r2 = new com.apple.android.music.player.Q$n
                com.apple.android.music.player.Q r0 = r1.f46153a
                com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46154b
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$n r0 = (com.apple.android.music.player.Q.n) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                com.apple.android.music.player.Q r4 = r3.f46153a
                java.util.ArrayList r4 = r4.f46106c
                java.util.Iterator r4 = r4.iterator()
            Ld:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L2b
                java.lang.Object r0 = r4.next()
                z3.F$c r0 = (z3.F.c) r0
                com.apple.android.music.playback.controller.MediaPlayerController r1 = r3.f46154b
                int r2 = r1.getPlaybackState()
                boolean r1 = r1.isBuffering()
                int r1 = com.apple.android.music.player.Q.C3876a.a(r2, r1)
                r0.onPlaybackStateChanged(r1)
                goto Ld
            L2b:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onPlayerStateRestored$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46155a;

        public o(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.o> r2) {
                r0 = this;
                r0.f46155a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$o r1 = new com.apple.android.music.player.Q$o
                com.apple.android.music.player.Q r0 = r0.f46155a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$o r0 = (com.apple.android.music.player.Q.o) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                com.apple.android.music.player.Q r1 = r1.f46155a
                java.util.ArrayList r1 = r1.f46106c
                java.util.Iterator r1 = r1.iterator()
            Ld:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L1e
                java.lang.Object r2 = r1.next()
                z3.F$c r2 = (z3.F.c) r2
                r0 = 3
                r2.onPlaybackStateChanged(r0)
                goto Ld
            L1e:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onReadyToAddContinuousProvider$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class p extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p509z3.y f46156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext f46157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46159d;

        public p(p509z3.y r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r2, com.apple.android.music.player.Q r3, com.apple.android.music.playback.controller.MediaPlayerController r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.p> r5) {
                r0 = this;
                r0.f46156a = r1
                r0.f46157b = r2
                r0.f46158c = r3
                r0.f46159d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.Q$p r0 = new com.apple.android.music.player.Q$p
                com.apple.android.music.player.Q r3 = r6.f46158c
                com.apple.android.music.playback.controller.MediaPlayerController r4 = r6.f46159d
                z3.y r1 = r6.f46156a
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r2 = r6.f46157b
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
                com.apple.android.music.player.Q$p r0 = (com.apple.android.music.player.Q.p) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                com.apple.android.music.playback.queue.PlaybackQueueItemProvider$CancellationContext r0 = r3.f46157b
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                z3.y r4 = r3.f46156a     // Catch: java.lang.Throwable -> L25 java.util.concurrent.CancellationException -> L2d
                com.apple.android.music.model.PlaybackItem r4 = com.apple.android.music.player.P.b(r4)     // Catch: java.lang.Throwable -> L25 java.util.concurrent.CancellationException -> L2d
                com.apple.android.music.player.U r1 = new com.apple.android.music.player.U
                com.apple.android.music.player.Q r2 = r3.f46158c
                com.apple.android.music.playback.controller.MediaPlayerController r3 = r3.f46159d
                r1.<init>(r0, r2, r4, r3)
                com.apple.android.music.player.S r3 = new com.apple.android.music.player.S
                r4 = 0
                r3.<init>(r1, r0, r4)
                r0 = 3
                Uj.d r1 = r2.f46112i
                Nj.C1699g.c(r1, r4, r4, r3, r0)
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L25:
                if (r0 == 0) goto L2a
                r0.cancel()
            L2a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
            L2d:
                r3 = move-exception
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onRemoteSessionFullyLoaded$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class q extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.controller.MediaPlayerController f46160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46161b;

        public q(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.player.Q r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.q> r3) {
                r0 = this;
                r0.f46160a = r1
                r0.f46161b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$q r2 = new com.apple.android.music.player.Q$q
                com.apple.android.music.playback.controller.MediaPlayerController r0 = r1.f46160a
                com.apple.android.music.player.Q r1 = r1.f46161b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$q r0 = (com.apple.android.music.player.Q.q) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r4)
                com.apple.android.music.playback.controller.MediaPlayerController r4 = r3.f46160a
                boolean r0 = r4 instanceof Y9.f
                r1 = 0
                if (r0 == 0) goto Lf
                Y9.f r4 = (Y9.f) r4
                goto L10
            Lf:
                r4 = r1
            L10:
                if (r4 == 0) goto L20
                pa.e r4 = r4.f26825f
                if (r4 == 0) goto L1e
                sa.f r4 = r4.f68229e
                pa.a r4 = r4.f75514j
                if (r4 == 0) goto L1e
                java.lang.String r1 = r4.f68202h
            L1e:
                if (r1 != 0) goto L22
            L20:
                java.lang.String r1 = ""
            L22:
                android.os.Bundle r4 = new android.os.Bundle
                r4.<init>()
                java.lang.String r0 = "com.apple.android.music.EXTRA_REMOTE_PARTY_CONNECTED"
                r2 = 1
                r4.putBoolean(r0, r2)
                java.lang.String r0 = "com.apple.android.music.EXTRA_REMOTE_PARTY_ROUTE_TYPE"
                r4.putString(r0, r1)
                java.lang.String r0 = "com.apple.android.music.IS_REMOTE_PLAYBACK"
                r4.putBoolean(r0, r2)
                com.apple.android.music.player.Q r3 = r3.f46161b
                com.apple.android.music.player.m0 r0 = r3.f46104a
                r0.j(r4)
                java.util.ArrayList r4 = r3.f46106c
                java.util.Iterator r4 = r4.iterator()
            L44:
                boolean r0 = r4.hasNext()
                if (r0 == 0) goto L59
                java.lang.Object r0 = r4.next()
                z3.F$c r0 = (z3.F.c) r0
                boolean r1 = r3.getPlayWhenReady()
                r2 = 4
                r0.onPlayWhenReadyChanged(r1, r2)
                goto L44
            L59:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onTimedText$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class r extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B3.c f46163b;

        public r(com.apple.android.music.player.Q r1, B3.c r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.r> r3) {
                r0 = this;
                r0.f46162a = r1
                r0.f46163b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.player.Q$r r2 = new com.apple.android.music.player.Q$r
                com.apple.android.music.player.Q r0 = r1.f46162a
                B3.c r1 = r1.f46163b
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$r r0 = (com.apple.android.music.player.Q.r) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.Q r3 = r2.f46162a
                java.util.ArrayList r3 = r3.f46106c
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L1f
                java.lang.Object r0 = r3.next()
                z3.F$c r0 = (z3.F.c) r0
                B3.c r1 = r2.f46163b
                r0.onCues(r1)
                goto Ld
            L1f:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$onVideoSizeChanged$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class s extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f46164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46167d;

        public s(float r1, com.apple.android.music.player.Q r2, int r3, int r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.s> r5) {
                r0 = this;
                r0.f46164a = r1
                r0.f46165b = r2
                r0.f46166c = r3
                r0.f46167d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.Q$s r0 = new com.apple.android.music.player.Q$s
                int r3 = r6.f46166c
                int r4 = r6.f46167d
                float r1 = r6.f46164a
                com.apple.android.music.player.Q r2 = r6.f46165b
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
                com.apple.android.music.player.Q$s r0 = (com.apple.android.music.player.Q.s) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                float r5 = r4.f46164a
                double r0 = (double) r5
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L33
                z3.W r0 = new z3.W
                int r1 = r4.f46166c
                int r2 = r4.f46167d
                r0.<init>(r5, r1, r2)
                com.apple.android.music.player.Q r4 = r4.f46165b
                r4.f46108e = r0
                java.util.ArrayList r5 = r4.f46106c
                java.util.Iterator r5 = r5.iterator()
            L21:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L33
                java.lang.Object r0 = r5.next()
                z3.F$c r0 = (z3.F.c) r0
                z3.W r1 = r4.f46108e
                r0.onVideoSizeChanged(r1)
                goto L21
            L33:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$pause$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class t extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46168a;

        public t(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.t> r2) {
                r0 = this;
                r0.f46168a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$t r1 = new com.apple.android.music.player.Q$t
                com.apple.android.music.player.Q r0 = r0.f46168a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$t r0 = (com.apple.android.music.player.Q.t) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r3) {
                r2 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r3)
                com.apple.android.music.player.Q r2 = r2.f46168a
                java.util.ArrayList r2 = r2.f46106c
                java.util.Iterator r2 = r2.iterator()
            Ld:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L1f
                java.lang.Object r3 = r2.next()
                z3.F$c r3 = (z3.F.c) r3
                r0 = 0
                r1 = 1
                r3.onPlayWhenReadyChanged(r0, r1)
                goto Ld
            L1f:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$play$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class u extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46169a;

        public u(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.u> r2) {
                r0 = this;
                r0.f46169a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$u r1 = new com.apple.android.music.player.Q$u
                com.apple.android.music.player.Q r0 = r0.f46169a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$u r0 = (com.apple.android.music.player.Q.u) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                com.apple.android.music.player.Q r1 = r1.f46169a
                java.util.ArrayList r1 = r1.f46106c
                java.util.Iterator r1 = r1.iterator()
            Ld:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L1e
                java.lang.Object r2 = r1.next()
                z3.F$c r2 = (z3.F.c) r2
                r0 = 1
                r2.onPlayWhenReadyChanged(r0, r0)
                goto Ld
            L1e:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$replaceMediaItem$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class v extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Z0 f46172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p509z3.C7059w f46173d;

        public v(com.apple.android.music.player.Q r1, boolean r2, com.apple.android.music.player.Z0 r3, p509z3.C7059w r4, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.v> r5) {
                r0 = this;
                r0.f46170a = r1
                r0.f46171b = r2
                r0.f46172c = r3
                r0.f46173d = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                com.apple.android.music.player.Q$v r0 = new com.apple.android.music.player.Q$v
                com.apple.android.music.player.Z0 r3 = r6.f46172c
                z3.w r4 = r6.f46173d
                com.apple.android.music.player.Q r1 = r6.f46170a
                boolean r2 = r6.f46171b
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
                com.apple.android.music.player.Q$v r0 = (com.apple.android.music.player.Q.v) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r5)
                com.apple.android.music.player.Q r5 = r4.f46170a
                java.util.ArrayList r0 = r5.f46106c
                r0.size()
                java.util.ArrayList r0 = r5.f46106c
                java.util.Iterator r0 = r0.iterator()
            L12:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L30
                java.lang.Object r1 = r0.next()
                z3.F$c r1 = (z3.F.c) r1
                boolean r2 = r4.f46171b
                if (r2 == 0) goto L28
                r2 = 0
                com.apple.android.music.player.Z0 r3 = r4.f46172c
                r1.onTimelineChanged(r3, r2)
            L28:
                z3.w r2 = r4.f46173d
                z3.y r2 = r2.f86992d
                r1.onMediaMetadataChanged(r2)
                goto L12
            L30:
                com.apple.android.music.player.m0 r4 = r5.f46104a
                r4.g()
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$seekTo$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class w extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46174a;

        public w(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.w> r2) {
                r0 = this;
                r0.f46174a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$w r1 = new com.apple.android.music.player.Q$w
                com.apple.android.music.player.Q r0 = r0.f46174a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$w r0 = (com.apple.android.music.player.Q.w) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                com.apple.android.music.player.Q r1 = r1.f46174a
                int r2 = r1.getPlaybackState()
                java.util.ArrayList r1 = r1.f46106c
                java.util.Iterator r1 = r1.iterator()
            L11:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L21
                java.lang.Object r0 = r1.next()
                z3.F$c r0 = (z3.F.c) r0
                r0.onPlaybackStateChanged(r2)
                goto L11
            L21:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$seekToPrevious$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
    public static final class x extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46175a;

        public x(com.apple.android.music.player.Q r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.x> r2) {
                r0 = this;
                r0.f46175a = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player.Q$x r1 = new com.apple.android.music.player.Q$x
                com.apple.android.music.player.Q r0 = r0.f46175a
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$x r0 = (com.apple.android.music.player.Q.x) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                com.apple.android.music.player.Q r1 = r1.f46175a
                int r2 = r1.getPlaybackState()
                java.util.ArrayList r1 = r1.f46106c
                java.util.Iterator r1 = r1.iterator()
            L11:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L21
                java.lang.Object r0 = r1.next()
                z3.F$c r0 = (z3.F.c) r0
                r0.onPlaybackStateChanged(r2)
                goto L11
            L21:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceMuted$1$1", f = "MediaPlaybackManager.kt", l = {853}, m = "invokeSuspend")
    public static final class y extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController f46177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f46178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46179d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceMuted$1$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.player.Q f46180a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f46181b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ boolean f46182c;

            public a(com.apple.android.music.player.Q r1, int r2, boolean r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.y.a> r4) {
                    r0 = this;
                    r0.f46180a = r1
                    r0.f46181b = r2
                    r0.f46182c = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                    r2 = this;
                    com.apple.android.music.player.Q$y$a r3 = new com.apple.android.music.player.Q$y$a
                    int r0 = r2.f46181b
                    boolean r1 = r2.f46182c
                    com.apple.android.music.player.Q r2 = r2.f46180a
                    r3.<init>(r2, r0, r1, r4)
                    return r3
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.player.Q$y$a r0 = (com.apple.android.music.player.Q.y.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                    r3 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r4)
                    com.apple.android.music.player.Q r4 = r3.f46180a
                    java.util.ArrayList r4 = r4.f46106c
                    java.util.Iterator r4 = r4.iterator()
                Ld:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto L21
                    java.lang.Object r0 = r4.next()
                    z3.F$c r0 = (z3.F.c) r0
                    int r1 = r3.f46181b
                    boolean r2 = r3.f46182c
                    r0.onDeviceVolumeChanged(r1, r2)
                    goto Ld
                L21:
                    kotlin.Unit r3 = kotlin.Unit.f62964a
                    return r3
            }
        }

        public y(com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1, boolean r2, com.apple.android.music.player.Q r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.y> r4) {
                r0 = this;
                r0.f46177b = r1
                r0.f46178c = r2
                r0.f46179d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.Q$y r3 = new com.apple.android.music.player.Q$y
                boolean r0 = r2.f46178c
                com.apple.android.music.player.Q r1 = r2.f46179d
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2 = r2.f46177b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$y r0 = (com.apple.android.music.player.Q.y) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f46176a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L38
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r8 = r7.f46177b
                boolean r1 = r7.f46178c
                r8.setMute(r1)
                int r8 = r8.getVolume()
                com.apple.android.music.player.Q r3 = r7.f46179d
                com.apple.android.music.player.m0 r4 = r3.f46104a
                Oj.d r4 = r4.f47007y
                com.apple.android.music.player.Q$y$a r5 = new com.apple.android.music.player.Q$y$a
                r6 = 0
                r5.<init>(r3, r8, r1, r6)
                r7.f46176a = r2
                java.lang.Object r7 = Nj.C1699g.f(r4, r5, r7)
                if (r7 != r0) goto L38
                return r0
            L38:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceVolume$1$1", f = "MediaPlaybackManager.kt", l = {811}, m = "invokeSuspend")
    public static final class z extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController f46185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.Q f46186d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.player.MediaPlaybackManager$setDeviceVolume$1$1$1", f = "MediaPlaybackManager.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.player.Q f46187a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f46188b;

            public a(com.apple.android.music.player.Q r1, int r2, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.z.a> r3) {
                    r0 = this;
                    r0.f46187a = r1
                    r0.f46188b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.player.Q$z$a r2 = new com.apple.android.music.player.Q$z$a
                    com.apple.android.music.player.Q r0 = r1.f46187a
                    int r1 = r1.f46188b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.player.Q$z$a r0 = (com.apple.android.music.player.Q.z.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    r4 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r5)
                    com.apple.android.music.player.Q r5 = r4.f46187a
                    java.util.ArrayList r0 = r5.f46106c
                    java.util.Iterator r0 = r0.iterator()
                Ld:
                    boolean r1 = r0.hasNext()
                    if (r1 == 0) goto L23
                    java.lang.Object r1 = r0.next()
                    z3.F$c r1 = (z3.F.c) r1
                    boolean r2 = r5.d0()
                    int r3 = r4.f46188b
                    r1.onDeviceVolumeChanged(r3, r2)
                    goto Ld
                L23:
                    kotlin.Unit r4 = kotlin.Unit.f62964a
                    return r4
            }
        }

        public z(int r1, com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r2, com.apple.android.music.player.Q r3, kotlin.coroutines.Continuation<? super com.apple.android.music.player.Q.z> r4) {
                r0 = this;
                r0.f46184b = r1
                r0.f46185c = r2
                r0.f46186d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.player.Q$z r3 = new com.apple.android.music.player.Q$z
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = r2.f46185c
                com.apple.android.music.player.Q r1 = r2.f46186d
                int r2 = r2.f46184b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player.Q$z r0 = (com.apple.android.music.player.Q.z) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f46183a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L4f
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                ui.f r7 = new ui.f
                r1 = 0
                r3 = 20
                r7.<init>(r1, r3, r2)
                int r1 = r6.f46184b
                int r7 = p425ui.j.i(r1, r7)
                com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1 = r6.f46185c
                int r3 = r1.getVolume()
                if (r3 == r7) goto L4f
                float r3 = (float) r7
                r4 = 1101004800(0x41a00000, float:20.0)
                float r3 = r3 / r4
                java.lang.Float r4 = new java.lang.Float
                r4.<init>(r3)
                r1.setVolume(r4)
                com.apple.android.music.player.Q r1 = r6.f46186d
                com.apple.android.music.player.m0 r3 = r1.f46104a
                Oj.d r3 = r3.f47007y
                com.apple.android.music.player.Q$z$a r4 = new com.apple.android.music.player.Q$z$a
                r5 = 0
                r4.<init>(r1, r7, r5)
                r6.f46183a = r2
                java.lang.Object r6 = Nj.C1699g.f(r3, r4, r6)
                if (r6 != r0) goto L4f
                return r0
            L4f:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            return
    }

    public Q(com.apple.android.music.player.C3946m0 r3, android.os.Handler r4) {
            r2 = this;
            java.lang.String r0 = "sessionManager"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "serviceHandler"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>()
            r2.f46104a = r3
            r2.f46105b = r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f46106c = r0
            com.apple.android.music.player.Z0 r0 = new com.apple.android.music.player.Z0
            r0.<init>()
            r2.f46107d = r0
            z3.W r0 = p509z3.W.f86688d
            r2.f46108e = r0
            B3.c r0 = B3.c.f869d
            java.lang.String r1 = "EMPTY_TIME_ZERO"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.f46109f = r0
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r3.f46992h
            r0.setTimedTextOutputHandler(r2, r4)
            Uj.d r3 = r3.f47008z
            r2.f46110g = r3
            Uj.d r3 = Nj.H.b()
            r2.f46111h = r3
            Nj.L0 r3 = Gj.p.c()
            java.util.concurrent.ExecutorService r4 = java.util.concurrent.Executors.newSingleThreadExecutor()
            java.lang.String r0 = "newSingleThreadExecutor(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            Nj.j0 r0 = new Nj.j0
            r0.<init>(r4)
            ei.e r3 = ei.e.a.C0675a.c(r3, r0)
            Nj.D$a r4 = Nj.D.a.f13561a
            com.apple.android.music.player.Q$E r0 = new com.apple.android.music.player.Q$E
            r0.<init>(r4)
            ei.e r3 = r3.plus(r0)
            Uj.d r3 = Nj.H.a(r3)
            r2.f46112i = r3
            return
    }

    @Override // p509z3.F
    public final p509z3.Q A() {
            r1 = this;
            z3.Q r1 = p509z3.Q.f86674b
            java.lang.String r0 = "EMPTY"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p509z3.F
    public final boolean B() {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            boolean r0 = r0.canSkipToNextItem()
            return r0
    }

    @Override // p509z3.F
    public final B3.c C() {
            r0 = this;
            B3.c r0 = r0.f46109f
            return r0
    }

    @Override // p509z3.F
    @p020ai.InterfaceC2824d
    public final void D(boolean r1) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void E(p509z3.y r1) {
            r0 = this;
            java.lang.String r0 = "mediaMetadata"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // p509z3.F
    public final void F() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    @p020ai.InterfaceC2824d
    public final void G() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final p509z3.P H() {
            r1 = this;
            z3.P r1 = p509z3.P.f86559J
            java.lang.String r0 = "DEFAULT"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p509z3.F
    public final void I() {
            r0 = this;
            r0.m0()
            return
    }

    @Override // p509z3.F
    public final int J() {
            r1 = this;
            com.apple.android.music.player.m0 r1 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            boolean r0 = r1 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r0 == 0) goto Lb
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            int r1 = r1.getVolume()
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final long K() {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
    }

    @Override // p509z3.F
    public final z3.F.a L() {
            r7 = this;
            android.util.SparseBooleanArray r7 = new android.util.SparseBooleanArray
            r7.<init>()
            int[] r0 = z3.F.a.C0915a.f86460b
            int r1 = r0.length
            r2 = 0
            r3 = r2
        La:
            r4 = 1
            if (r3 >= r1) goto L1a
            r5 = r0[r3]
            r6 = 0
            r6 = r6 ^ r4
            F3.m.y(r6)
            r7.append(r5, r4)
            int r3 = r3 + 1
            goto La
        L1a:
            z3.F$a r0 = new z3.F$a
            r1 = r2 ^ 1
            F3.m.y(r1)
            z3.q r1 = new z3.q
            r1.<init>(r7)
            r0.<init>(r1)
            return r0
    }

    @Override // p509z3.F
    public final void M(p509z3.P r1) {
            r0 = this;
            java.lang.String r0 = "parameters"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // p509z3.F
    public final long N() {
            r2 = this;
            r0 = 10
            return r0
    }

    @Override // p509z3.F
    public final p509z3.W O() {
            r0 = this;
            z3.W r0 = r0.f46108e
            return r0
    }

    @Override // p509z3.F
    public final void P(p509z3.C7059w r10, int r11) {
            r9 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.l.g(r10, r0)
            if (r11 != 0) goto L6a
            z3.w r11 = r9.f46113j
            if (r11 == 0) goto Le
            r11.hashCode()
        Le:
            r10.hashCode()
            z3.y r11 = r10.f86992d
            android.os.Bundle r0 = r11.f87167J
            r1 = -999(0xfffffffffffffc19, float:NaN)
            if (r0 == 0) goto L1e
            java.lang.String r2 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            r0.getInt(r2, r1)
        L1e:
            android.os.Bundle r11 = r11.f87167J
            if (r11 == 0) goto L27
            java.lang.String r0 = "com.apple.android.music.playback.metadata.IN_LIBRARY"
            r11.getInt(r0, r1)
        L27:
            r9.f46113j = r10
            com.apple.android.music.player.Z0 r11 = r9.f46107d
            java.util.List<z3.w> r11 = r11.f46317e
            java.util.Collection r11 = (java.util.Collection) r11
            boolean r11 = r11.isEmpty()
            if (r11 != 0) goto L57
            com.apple.android.music.player.Z0 r11 = new com.apple.android.music.player.Z0
            r11.<init>()
            java.util.List r0 = Bd.c.l(r10)
            java.util.Collection r0 = (java.util.Collection) r0
            com.apple.android.music.player.Z0 r1 = r9.f46107d
            java.util.List<z3.w> r1 = r1.f46317e
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 1
            java.util.List r1 = p042bi.v.V(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r0 = p042bi.v.u0(r1, r0)
            r11.f46317e = r0
            r9.f46107d = r11
        L55:
            r5 = r2
            goto L59
        L57:
            r2 = 0
            goto L55
        L59:
            com.apple.android.music.player.Z0 r6 = r9.f46107d
            com.apple.android.music.player.Q$v r3 = new com.apple.android.music.player.Q$v
            r8 = 0
            r4 = r9
            r7 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = 3
            Uj.d r10 = r4.f46110g
            r11 = 0
            Nj.C1699g.c(r10, r11, r11, r3, r9)
        L6a:
            return
    }

    @Override // p509z3.F
    public final p509z3.C7052o Q() {
            r2 = this;
            com.apple.android.music.player.m0 r2 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
            boolean r2 = r2 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            r0 = 0
            if (r2 == 0) goto L1a
            z3.o$a r2 = new z3.o$a
            r1 = 1
            r2.<init>(r1)
            r2.f86817b = r0
            r0 = 20
            r2.f86818c = r0
            z3.o r2 = r2.a()
            return r2
        L1a:
            z3.o$a r2 = new z3.o$a
            r2.<init>(r0)
            z3.o r2 = r2.a()
            return r2
    }

    @Override // p509z3.F
    public final void R(int r3, int r4) {
            r2 = this;
            com.apple.android.music.player.m0 r4 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r4.f46992h
            boolean r0 = r4 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r4 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r4
            goto Ld
        Lc:
            r4 = r1
        Ld:
            if (r4 == 0) goto L1a
            com.apple.android.music.player.Q$z r0 = new com.apple.android.music.player.Q$z
            r0.<init>(r3, r4, r2, r1)
            r3 = 3
            Uj.d r2 = r2.f46111h
            Nj.C1699g.c(r2, r1, r1, r0, r3)
        L1a:
            return
    }

    @Override // p509z3.F
    public final void S(p509z3.C7059w r1) {
            r0 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // p509z3.F
    public final void T(java.util.List<p509z3.C7059w> r1, int r2, long r3) {
            r0 = this;
            java.lang.String r0 = "mediaItems"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.size()
            return
    }

    @Override // p509z3.F
    public final long U() {
            r2 = this;
            r0 = 10
            return r0
    }

    @Override // p509z3.F
    public final void V(int r1, java.util.List<p509z3.C7059w> r2) {
            r0 = this;
            java.lang.String r0 = "mediaItems"
            kotlin.jvm.internal.l.g(r2, r0)
            return
    }

    @Override // p509z3.F
    public final void W(p509z3.C7059w r1, long r2) {
            r0 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // p509z3.F
    public final p509z3.y X() {
            r1 = this;
            z3.y r1 = p509z3.y.f87122L
            java.lang.String r0 = "EMPTY"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p509z3.F
    public final void Y(z3.F.c r3) {
            r2 = this;
            java.lang.Class r0 = r3.getClass()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            r0.i()
            java.util.ArrayList r2 = r2.f46106c
            r2.size()
            r2.add(r3)
            return
    }

    @Override // p509z3.F
    public final int Z() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final p509z3.D a() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final void a0(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void b(p509z3.E r1) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void b0(int r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final p509z3.C7059w c() {
            r2 = this;
            z3.w r0 = r2.f46113j
            if (r0 == 0) goto L15
            z3.y r1 = r0.f86992d
            if (r1 == 0) goto Lb
            java.lang.CharSequence r1 = r1.f87169a
            goto Lc
        Lb:
            r1 = 0
        Lc:
            r0.hashCode()
            java.util.Objects.toString(r1)
            z3.w r2 = r2.f46113j
            return r2
        L15:
            com.apple.android.music.player.P r0 = com.apple.android.music.player.P.f46089a
            com.apple.android.music.player.m0 r2 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r2.f46992h
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r1.getCurrentItem()
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
            r0.getClass()
            z3.w r2 = com.apple.android.music.player.P.e(r2, r1)
            return r2
    }

    @Override // p509z3.F
    public final void c0(java.util.List<p509z3.C7059w> r1) {
            r0 = this;
            java.lang.String r0 = "mediaItems"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.player.C3946m0.c
    public final void d(com.apple.android.music.playback.controller.MediaPlayerController r2, com.apple.android.music.playback.controller.MediaPlayerController r3) {
            r1 = this;
            java.lang.String r0 = "oldPlayerController"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "newPlayerController"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.removeListener(r1)
            r3.removeListener(r1)
            r3.addListener(r1)
            android.os.Handler r0 = r1.f46105b
            r3.setTimedTextOutputHandler(r1, r0)
            java.lang.Class r2 = r2.getClass()
            java.lang.Class r3 = r3.getClass()
            if (r2 == r3) goto L2e
            com.apple.android.music.player.Q$f r2 = new com.apple.android.music.player.Q$f
            r3 = 0
            r2.<init>(r1, r3)
            r0 = 3
            Uj.d r1 = r1.f46110g
            Nj.C1699g.c(r1, r3, r3, r2, r0)
        L2e:
            return
    }

    @Override // p509z3.F
    public final boolean d0() {
            r1 = this;
            com.apple.android.music.player.m0 r1 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            boolean r0 = r1 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r0 == 0) goto Lb
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r1 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            if (r1 == 0) goto L13
            boolean r1 = r1.isMute()
            return r1
        L13:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final boolean e() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p509z3.F
    @p020ai.InterfaceC2824d
    public final void e0(int r1) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final int f() {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            int r0 = r0.getPlaybackQueueItemCount()
            return r0
    }

    @Override // p509z3.F
    public final void f0(J4.i4.g r1) {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            if (r1 == 0) goto L9
            android.view.Surface r1 = r1.f8634a
            goto La
        L9:
            r1 = 0
        La:
            r0.setVideoOutputSurface(r1)
            return
    }

    @Override // com.apple.android.music.player.C3946m0.c
    public final void g(Y9.f r1) {
            r0 = this;
            r1.addListener(r0)
            return
    }

    @Override // p509z3.F
    public final void g0() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final android.os.Looper getApplicationLooper() {
            r1 = this;
            android.os.Handler r1 = r1.f46105b
            android.os.Looper r1 = r1.getLooper()
            java.lang.String r0 = "getLooper(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p509z3.F
    public final p509z3.C7043f getAudioAttributes() {
            r0 = this;
            z3.f r0 = p509z3.C7043f.f86736i
            return r0
    }

    @Override // p509z3.F
    public final int getBufferedPercentage() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final long getBufferedPosition() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final long getContentBufferedPosition() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final long getContentDuration() {
            r2 = this;
            com.apple.android.music.player.m0 r2 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
            long r0 = r2.getDuration()
            return r0
    }

    @Override // p509z3.F
    public final long getContentPosition() {
            r2 = this;
            com.apple.android.music.player.m0 r2 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
            long r0 = r2.getCurrentPosition()
            return r0
    }

    @Override // p509z3.F
    public final int getCurrentAdGroupIndex() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // p509z3.F
    public final int getCurrentAdIndexInAdGroup() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // p509z3.F
    public final int getCurrentPeriodIndex() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final long getCurrentPosition() {
            r2 = this;
            com.apple.android.music.player.m0 r2 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
            long r0 = r2.getCurrentPosition()
            return r0
    }

    @Override // p509z3.F
    public final p509z3.M getCurrentTimeline() {
            r0 = this;
            com.apple.android.music.player.Z0 r0 = r0.f46107d
            return r0
    }

    @Override // p509z3.F
    public final long getDuration() {
            r2 = this;
            com.apple.android.music.player.m0 r2 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
            long r0 = r2.getDuration()
            return r0
    }

    @Override // p509z3.F
    public final boolean getPlayWhenReady() {
            r1 = this;
            com.apple.android.music.player.m0 r1 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            int r1 = r1.getPlaybackState()
            r0 = 1
            if (r1 != r0) goto Lc
            return r0
        Lc:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final p509z3.E getPlaybackParameters() {
            r1 = this;
            z3.E r1 = p509z3.E.f86451d
            java.lang.String r0 = "DEFAULT"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p509z3.F
    public final int getPlaybackState() {
            r1 = this;
            com.apple.android.music.player.m0 r1 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r1.f46992h
            int r0 = r0.getPlaybackState()
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            boolean r1 = r1.isBuffering()
            int r1 = com.apple.android.music.player.Q.C3876a.a(r0, r1)
            return r1
    }

    @Override // p509z3.F
    public final int getPlaybackSuppressionReason() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final int getRepeatMode() {
            r1 = this;
            com.apple.android.music.player.m0 r1 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            int r1 = r1.getRepeatMode()
            if (r1 == 0) goto L12
            r0 = 1
            if (r1 == r0) goto L11
            r0 = 2
            if (r1 == r0) goto L11
            goto L12
        L11:
            return r0
        L12:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final boolean getShuffleModeEnabled() {
            r1 = this;
            com.apple.android.music.player.m0 r1 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r1.f46992h
            int r1 = r1.getShuffleMode()
            r0 = 1
            if (r1 != r0) goto Lc
            return r0
        Lc:
            r1 = 0
            return r1
    }

    @Override // p509z3.F
    public final long getTotalBufferedDuration() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final float getVolume() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final boolean h(int r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // p509z3.F
    public final void h0() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final boolean i() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final p509z3.y i0() {
            r1 = this;
            z3.w r0 = r1.f46113j
            if (r0 == 0) goto Lb
            z3.y r0 = r0.f86992d
            if (r0 == 0) goto Lb
            java.lang.CharSequence r0 = r0.f87169a
            goto Lc
        Lb:
            r0 = 0
        Lc:
            java.util.Objects.toString(r0)
            z3.w r1 = r1.f46113j
            if (r1 == 0) goto L19
            z3.y r1 = r1.f86992d
            if (r1 != 0) goto L18
            goto L19
        L18:
            return r1
        L19:
            z3.y r1 = p509z3.y.f87122L
            java.lang.String r0 = "EMPTY"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // p509z3.F
    public final boolean isLoading() {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            boolean r0 = r0.isBuffering()
            return r0
    }

    @Override // p509z3.F
    public final boolean isPlaying() {
            r2 = this;
            com.apple.android.music.player.m0 r2 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r2.f46992h
            int r0 = r0.getPlaybackState()
            r1 = 1
            if (r0 != r1) goto L14
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46992h
            boolean r2 = r2.isBuffering()
            if (r2 != 0) goto L14
            goto L15
        L14:
            r1 = 0
        L15:
            return r1
    }

    @Override // p509z3.F
    public final boolean isPlayingAd() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p509z3.F
    public final void j(float r1) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void j0(java.util.List r1) {
            r0 = this;
            java.lang.String r0 = "mediaItems"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.size()
            return
    }

    @Override // p509z3.F
    public final boolean k() {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            boolean r0 = r0.canSeek()
            return r0
    }

    @Override // p509z3.F
    public final long k0() {
            r2 = this;
            r0 = 10
            return r0
    }

    @Override // p509z3.F
    public final void l() {
            r3 = this;
            r0 = 0
            r3.f46113j = r0
            com.apple.android.music.player.Z0 r1 = new com.apple.android.music.player.Z0
            r1.<init>()
            r3.f46107d = r1
            com.apple.android.music.player.Q$b r1 = new com.apple.android.music.player.Q$b
            r1.<init>(r3, r0)
            r2 = 3
            Uj.d r3 = r3.f46110g
            Nj.C1699g.c(r3, r0, r0, r1, r2)
            return
    }

    @Override // p509z3.F
    public final boolean l0() {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            boolean r0 = r0.isLiveStream()
            return r0
    }

    @Override // p509z3.F
    public final void m(z3.F.c r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r1 = r1.f46106c
            r1.remove(r2)
            return
    }

    public final void m0() {
            r4 = this;
            com.apple.android.music.player.Z0 r0 = r4.f46107d
            java.util.List<z3.w> r0 = r0.f46317e
            int r0 = r0.size()
            r1 = 1
            if (r0 <= r1) goto L3a
            com.apple.android.music.player.Z0 r0 = r4.f46107d
            java.util.List<z3.w> r0 = r0.f46317e
            java.lang.Object r0 = r0.get(r1)
            z3.w r0 = (p509z3.C7059w) r0
            r4.f46113j = r0
            com.apple.android.music.player.Z0 r2 = new com.apple.android.music.player.Z0
            r2.<init>()
            com.apple.android.music.player.Z0 r3 = r4.f46107d
            java.util.List<z3.w> r3 = r3.f46317e
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r1 = p042bi.v.V(r3, r1)
            r2.f46317e = r1
            r4.f46107d = r2
            int r1 = r4.getPlaybackState()
            com.apple.android.music.player.Q$D r2 = new com.apple.android.music.player.Q$D
            r3 = 0
            r2.<init>(r4, r0, r1, r3)
            r0 = 3
            Uj.d r1 = r4.f46110g
            Nj.C1699g.c(r1, r3, r3, r2, r0)
        L3a:
            com.apple.android.music.player.m0 r4 = r4.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r4 = r4.f46992h
            r4.skipToNextItem()
            return
    }

    @Override // p509z3.F
    public final void n() {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.skipToPreviousItem()
            return
    }

    @Override // p509z3.F
    public final void o(int r3, boolean r4) {
            r2 = this;
            com.apple.android.music.player.m0 r3 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r3.f46992h
            boolean r0 = r3 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            r1 = 0
            if (r0 == 0) goto Lc
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r3 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r3
            goto Ld
        Lc:
            r3 = r1
        Ld:
            if (r3 == 0) goto L1a
            com.apple.android.music.player.Q$y r0 = new com.apple.android.music.player.Q$y
            r0.<init>(r3, r4, r2, r1)
            r3 = 3
            Uj.d r2 = r2.f46111h
            Nj.C1699g.c(r2, r1, r1, r0, r3)
        L1a:
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onAvailableTracksChanged(com.apple.android.music.playback.controller.MediaPlayerController r2, java.util.Set<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r3) {
            r1 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "tracks"
            kotlin.jvm.internal.l.g(r3, r2)
            com.apple.android.music.player.Q$c r2 = new com.apple.android.music.player.Q$c
            r0 = 0
            r2.<init>(r1, r3, r0)
            r3 = 3
            Uj.d r1 = r1.f46110g
            Nj.C1699g.c(r1, r0, r0, r2, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onBufferingStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r3, boolean r4) {
            r2 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.player.Q$d r0 = new com.apple.android.music.player.Q$d
            r1 = 0
            r0.<init>(r3, r4, r2, r1)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onCurrentItemChanged(com.apple.android.music.playback.controller.MediaPlayerController r8, com.apple.android.music.playback.model.PlayerQueueItem r9, com.apple.android.music.playback.model.PlayerQueueItem r10) {
            r7 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.player.Q$e r1 = new com.apple.android.music.player.Q$e
            r6 = 0
            r4 = r7
            r5 = r8
            r2 = r9
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            Uj.d r7 = r4.f46110g
            r8 = 0
            r9 = 3
            Nj.C1699g.c(r7, r8, r8, r1, r9)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onItemEnded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "queueItem"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.getPlaybackQueueId()
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onMetadataUpdated(com.apple.android.music.playback.controller.MediaPlayerController r3, com.apple.android.music.playback.model.PlayerQueueItem r4) {
            r2 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "currentItem"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.player.Q$g r0 = new com.apple.android.music.player.Q$g
            r1 = 0
            r0.<init>(r4, r2, r3, r1)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformanceDownloadCompleteEvent(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = "eventData"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.DownloadCompleteEvent r0 = new com.apple.android.music.figarometrics.events.DownloadCompleteEvent
            r0.<init>(r1)
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlayBackStartEvent(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = "eventData"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.PlaybackStartEvent r0 = new com.apple.android.music.figarometrics.events.PlaybackStartEvent
            r0.<init>(r1)
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackErrorEvent(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = "eventData"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.PlaybackErrorEvent r0 = new com.apple.android.music.figarometrics.events.PlaybackErrorEvent
            r0.<init>(r1)
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPerformancePlaybackSessionEvent(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = "eventData"
            kotlin.jvm.internal.l.g(r1, r0)
            r1.toString()
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.PlaybackSessionEvent r0 = new com.apple.android.music.figarometrics.events.PlaybackSessionEvent
            r0.<init>(r1)
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackAudioVariantChanged(com.apple.android.music.playback.player.MediaPlayer r1, int r2, long r3, com.apple.android.music.playback.player.PlaybackFormat r5, com.apple.android.music.playback.player.PlaybackFormat r6) {
            r0 = this;
            java.lang.String r3 = "player"
            kotlin.jvm.internal.l.g(r1, r3)
            com.apple.android.music.player.Q$h r1 = new com.apple.android.music.player.Q$h
            r3 = 0
            r1.<init>(r0, r2, r6, r3)
            r2 = 3
            Uj.d r0 = r0.f46110g
            Nj.C1699g.c(r0, r3, r3, r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackError(com.apple.android.music.playback.controller.MediaPlayerController r7, com.apple.android.music.playback.model.MediaPlayerException r8) {
            r6 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r8, r0)
            r8.toString()
            int r0 = r8.getType()
            r1 = 7
            r2 = 0
            r3 = 3
            r4 = 0
            if (r0 == r1) goto L51
            r1 = 9
            Uj.d r5 = r6.f46110g
            if (r0 == r1) goto L44
            r7 = 12
            if (r0 == r7) goto L2a
            com.apple.android.music.player.Q$j r7 = new com.apple.android.music.player.Q$j
            r7.<init>(r8, r6, r4)
            Nj.C1699g.c(r5, r4, r4, r7, r3)
            return
        L2a:
            java.lang.Throwable r7 = r8.getCause()
            boolean r0 = r7 instanceof Y9.f.c
            if (r0 == 0) goto L40
            Y9.f$c r7 = (Y9.f.c) r7
            Y9.f$c$a r7 = r7.f26843a
            Y9.f$c$a r8 = Y9.f.c.a.RemoteEndDisconnected
            if (r7 != r8) goto L50
            com.apple.android.music.player.m0 r6 = r6.f46104a
            com.apple.android.music.player.C3946m0.i(r6, r2)
            return
        L40:
            r8.toString()
            return
        L44:
            boolean r7 = r7 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r7 == 0) goto L50
            com.apple.android.music.player.Q$i r7 = new com.apple.android.music.player.Q$i
            r7.<init>(r6, r4)
            Nj.C1699g.c(r5, r4, r4, r7, r3)
        L50:
            return
        L51:
            com.apple.android.music.player.m0 r7 = r6.f46104a
            com.apple.android.music.player.C3946m0.i(r7, r2)
            com.apple.android.music.player.m0 r6 = r6.f46104a
            r6.getClass()
            com.apple.android.music.player.n0 r7 = new com.apple.android.music.player.n0
            r7.<init>(r6, r2, r4)
            Uj.d r6 = r6.f47006x
            Nj.C1699g.c(r6, r4, r4, r7, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r2, com.apple.android.music.playback.queue.PlaybackModeContainer r3) {
            r1 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 == 0) goto La
            r3.getContinuousPlaybackMode()
        La:
            if (r3 == 0) goto Lf
            r3.getShuffleMode()
        Lf:
            if (r3 == 0) goto L14
            r3.getRepeatMode()
        L14:
            com.apple.android.music.player.Q$k r2 = new com.apple.android.music.player.Q$k
            r0 = 0
            r2.<init>(r1, r3, r0)
            r3 = 3
            Uj.d r1 = r1.f46110g
            Nj.C1699g.c(r1, r0, r0, r2, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueChanged(com.apple.android.music.playback.controller.MediaPlayerController r8, java.util.List<com.apple.android.music.playback.model.PlayerQueueItem> r9) {
            r7 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "playbackQueueItems"
            kotlin.jvm.internal.l.g(r9, r0)
            r9.size()
            com.apple.android.music.playback.model.PlayerQueueItem r3 = r8.getCurrentItem()
            if (r3 == 0) goto L23
            com.apple.android.music.player.Q$l r1 = new com.apple.android.music.player.Q$l
            r6 = 0
            r2 = r7
            r5 = r8
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7 = 3
            Uj.d r8 = r2.f46110g
            r9 = 0
            Nj.C1699g.c(r8, r9, r9, r1, r7)
        L23:
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackQueueItemsAdded(com.apple.android.music.playback.controller.MediaPlayerController r4, com.apple.android.music.playback.queue.PlaybackQueueItemsAdded r5) {
            r3 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "playbackQueueItemsAdded"
            kotlin.jvm.internal.l.g(r5, r0)
            r5.getNumOfItems()
            android.os.Bundle r0 = new android.os.Bundle
            r1 = 5
            r0.<init>(r1)
            java.lang.String r1 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_TYPE"
            int r2 = r5.getInsertionType()
            r0.putInt(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_CONTAINER_TYPE"
            int r2 = r5.getContainerType()
            r0.putInt(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_ITEM_TYPE"
            int r2 = r5.getItemType()
            r0.putInt(r1, r2)
            java.lang.String r1 = "com.apple.android.music.playback.event.EXTRA_QUEUE_INSERTION_NOTIFICATION_MODE"
            int r5 = r5.getInsertionNotificationMode()
            r0.putInt(r1, r5)
            java.lang.String r5 = "com.apple.android.music.playback.event.EVENT_EXTRA_QUEUE_ENABLE_CONTINUOUS_PLAYBACK"
            int r4 = r4.getContinuousPlaybackState()
            r0.putInt(r5, r4)
            com.apple.android.music.player.m0 r3 = r3.f46104a
            J4.A1$b r3 = r3.f46986b
            if (r3 == 0) goto L52
            J4.r4 r4 = new J4.r4
            java.lang.String r5 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
            android.os.Bundle r1 = android.os.Bundle.EMPTY
            r4.<init>(r5, r1)
            r3.a(r4, r0)
        L52:
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackRepeatModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackShuffleModeChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2) {
            r0 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r3, int r4, int r5) {
            r2 = this;
            java.lang.String r4 = "playerController"
            kotlin.jvm.internal.l.g(r3, r4)
            r4 = 1
            r0 = 0
            if (r5 != r4) goto L17
            ja.c r4 = p202ja.C5107c.f60731a
            r4.getClass()
            ja.E0 r4 = p202ja.C5107c.f()
            O2.e$a<java.lang.String> r1 = p202ja.C5107c.f60709E
            r4.h(r1, r0)
        L17:
            com.apple.android.music.player.Q$m r4 = new com.apple.android.music.player.Q$m
            r4.<init>(r2, r5, r3, r0)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r0, r0, r4, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateUpdated(com.apple.android.music.playback.controller.MediaPlayerController r3) {
            r2 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.getPlaybackState()
            r3.getContinuousPlaybackState()
            com.apple.android.music.player.Q$n r0 = new com.apple.android.music.player.Q$n
            r1 = 0
            r0.<init>(r3, r2, r1)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlayerStateRestored(com.apple.android.music.playback.controller.MediaPlayerController r3) {
            r2 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.player.Q$o r3 = new com.apple.android.music.player.Q$o
            r0 = 0
            r3.<init>(r2, r0)
            r1 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onReadyToAddContinuousProvider(com.apple.android.music.playback.controller.MediaPlayerController r9, com.apple.android.music.playback.queue.PlaybackQueueItemProvider.CancellationContext r10) {
            r8 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r9, r0)
            r9.getCurrentContainerType()
            com.apple.android.music.player.P r0 = com.apple.android.music.player.P.f46089a
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r9.getCurrentItem()
            r0.getClass()
            z3.w r0 = com.apple.android.music.player.P.e(r9, r1)
            if (r0 != 0) goto L1a
            z3.w r1 = r8.f46113j
            goto L1b
        L1a:
            r1 = r0
        L1b:
            r8.f46113j = r1
            r1 = 0
            if (r0 == 0) goto L27
            z3.y r2 = r0.f86992d
            if (r2 == 0) goto L27
            java.lang.CharSequence r2 = r2.f87169a
            goto L28
        L27:
            r2 = r1
        L28:
            if (r0 == 0) goto L2d
            r0.hashCode()
        L2d:
            z3.w r0 = r8.f46113j
            if (r0 == 0) goto L38
            z3.y r3 = r0.f86992d
            if (r3 == 0) goto L38
            java.lang.CharSequence r3 = r3.f87169a
            goto L39
        L38:
            r3 = r1
        L39:
            if (r0 == 0) goto L3e
            r0.hashCode()
        L3e:
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r3)
            z3.w r0 = r8.f46113j
            if (r0 == 0) goto L4c
            z3.y r0 = r0.f86992d
            r3 = r0
            goto L4d
        L4c:
            r3 = r1
        L4d:
            if (r3 != 0) goto L55
            if (r10 == 0) goto L6c
            r10.cancel()
            return
        L55:
            boolean r0 = r9 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r0 == 0) goto L5d
            r0 = r9
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r0
            goto L5e
        L5d:
            r0 = r1
        L5e:
            if (r0 == 0) goto L6d
            boolean r0 = r0.isAssistantQueue()
            r2 = 1
            if (r0 != r2) goto L6d
            if (r10 == 0) goto L6c
            r10.cancel()
        L6c:
            return
        L6d:
            com.apple.android.music.player.Q$p r2 = new com.apple.android.music.player.Q$p
            r7 = 0
            r5 = r8
            r6 = r9
            r4 = r10
            r2.<init>(r3, r4, r5, r6, r7)
            r8 = 3
            Uj.d r9 = r5.f46111h
            Nj.C1699g.c(r9, r1, r1, r2, r8)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onRemoteSessionFullyLoaded(com.apple.android.music.playback.controller.MediaPlayerController r3) {
            r2 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.player.Q$q r0 = new com.apple.android.music.player.Q$q
            r1 = 0
            r0.<init>(r3, r2, r1)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onRemoteSessionJoined(com.apple.android.music.playback.controller.MediaPlayerController r3) {
            r2 = this;
            java.lang.String r0 = "controller"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3 instanceof Y9.f
            r1 = 0
            if (r0 == 0) goto Ld
            Y9.f r3 = (Y9.f) r3
            goto Le
        Ld:
            r3 = r1
        Le:
            if (r3 == 0) goto L20
            com.apple.android.music.player.m0 r2 = r2.f46104a
            r2.getClass()
            com.apple.android.music.player.u0 r0 = new com.apple.android.music.player.u0
            r0.<init>(r2, r3, r1)
            r3 = 3
            Uj.d r2 = r2.f47008z
            Nj.C1699g.c(r2, r1, r1, r0, r3)
        L20:
            return
    }

    @Override // com.apple.android.music.playback.player.TimedTextOutput
    public final void onTimedText(java.util.List<com.apple.android.music.playback.model.PlayerTimedTextItem> r12) {
            r11 = this;
            java.lang.String r0 = "textItems"
            kotlin.jvm.internal.l.g(r12, r0)
            B3.c r0 = new B3.c
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r12 = r12.iterator()
        L12:
            boolean r2 = r12.hasNext()
            r3 = 0
            if (r2 == 0) goto Lde
            java.lang.Object r2 = r12.next()
            com.apple.android.music.playback.model.PlayerTimedTextItem r2 = (com.apple.android.music.playback.model.PlayerTimedTextItem) r2
            B3.a$a r4 = new B3.a$a
            r4.<init>()
            java.lang.CharSequence r5 = r2.getText()
            if (r5 == 0) goto L2f
            r4.f851a = r5
            r4.f852b = r3
            goto L39
        L2f:
            android.graphics.Bitmap r5 = r2.getImage()
            if (r5 == 0) goto Ld7
            r4.f852b = r5
            r4.f851a = r3
        L39:
            boolean r3 = r2.hasBackgroundColor()
            r5 = 1
            if (r3 == 0) goto L48
            int r3 = r2.getBackgroundColor()
            r4.f864o = r3
            r4.f863n = r5
        L48:
            android.text.Layout$Alignment r3 = r2.getTextAlignment()
            if (r3 != 0) goto L50
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_CENTER
        L50:
            r4.f853c = r3
            float r3 = r2.getImageHeight()
            r4.f862m = r3
            float r3 = r2.getSize()
            r4.l = r3
            float r3 = r2.getPosition()
            r4.f858h = r3
            int r3 = r2.getAnchorType()
            java.lang.String r6 = "Unrecognized PlayerTimedTextItem.AnchorType: "
            r7 = 0
            r8 = 2
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == r9) goto L8a
            if (r3 == 0) goto L88
            if (r3 == r5) goto L86
            if (r3 != r8) goto L78
            r3 = r8
            goto L8b
        L78:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            int r12 = r2.getAnchorType()
            java.lang.String r12 = F9.c.a(r12, r6)
            r11.<init>(r12)
            throw r11
        L86:
            r3 = r5
            goto L8b
        L88:
            r3 = r7
            goto L8b
        L8a:
            r3 = r9
        L8b:
            r4.f857g = r3
            float r3 = r2.getLinePosition()
            int r10 = r2.getLineType()
            if (r10 == r9) goto Laf
            if (r10 == 0) goto Lad
            if (r10 != r5) goto L9d
            r10 = r5
            goto Lb0
        L9d:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            int r12 = r2.getLineType()
            java.lang.String r0 = "Unrecognized PlayerTimedTextItem.LineType: "
            java.lang.String r12 = F9.c.a(r12, r0)
            r11.<init>(r12)
            throw r11
        Lad:
            r10 = r7
            goto Lb0
        Laf:
            r10 = r9
        Lb0:
            r4.f855e = r3
            r4.f856f = r10
            int r3 = r2.getLineAnchorType()
            if (r3 == r9) goto Ld1
            if (r3 == 0) goto Ld0
            if (r3 == r5) goto Ld1
            if (r3 != r8) goto Lc2
            r5 = r8
            goto Ld1
        Lc2:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            int r12 = r2.getLineAnchorType()
            java.lang.String r12 = F9.c.a(r12, r6)
            r11.<init>(r12)
            throw r11
        Ld0:
            r5 = r7
        Ld1:
            r4.f859i = r5
            B3.a r3 = r4.a()
        Ld7:
            if (r3 == 0) goto L12
            r1.add(r3)
            goto L12
        Lde:
            r4 = 0
            r0.<init>(r4, r1)
            r11.f46109f = r0
            com.apple.android.music.player.Q$r r12 = new com.apple.android.music.player.Q$r
            r12.<init>(r11, r0, r3)
            r0 = 3
            Uj.d r11 = r11.f46110g
            Nj.C1699g.c(r11, r3, r3, r12, r0)
            return
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onVideoSizeChanged(com.apple.android.music.playback.controller.MediaPlayerController r8, int r9, int r10, float r11) {
            r7 = this;
            java.lang.String r0 = "playerController"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.player.Q$s r1 = new com.apple.android.music.player.Q$s
            r6 = 0
            r3 = r7
            r4 = r9
            r5 = r10
            r2 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            Uj.d r7 = r3.f46110g
            r8 = 0
            r9 = 3
            Nj.C1699g.c(r7, r8, r8, r1, r9)
            return
    }

    @Override // p509z3.F
    @p020ai.InterfaceC2824d
    public final void p() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void pause() {
            r3 = this;
            com.apple.android.music.player.m0 r0 = r3.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.pause()
            com.apple.android.music.player.Q$t r0 = new com.apple.android.music.player.Q$t
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Uj.d r3 = r3.f46110g
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // p509z3.F
    public final void play() {
            r3 = this;
            com.apple.android.music.player.m0 r0 = r3.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.play()
            com.apple.android.music.player.Q$u r0 = new com.apple.android.music.player.Q$u
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Uj.d r3 = r3.f46110g
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // p509z3.F
    public final void prepare() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void q(int r6) {
            r5 = this;
            com.apple.android.music.player.m0 r0 = r5.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            boolean r1 = r0 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r1 == 0) goto Lb
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L23
            int r0 = r0.getVolume()
            r1 = 1
            int r0 = r0 + r1
            ui.f r2 = new ui.f
            r3 = 0
            r4 = 20
            r2.<init>(r3, r4, r1)
            int r0 = p425ui.j.i(r0, r2)
            r5.R(r0, r6)
        L23:
            return
    }

    @Override // p509z3.F
    public final void r(p509z3.C7059w r1) {
            r0 = this;
            java.lang.String r0 = "mediaItem"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // p509z3.F
    public final void s(int r1, int r2, java.util.List<p509z3.C7059w> r3) {
            r0 = this;
            java.lang.String r0 = "mediaItems"
            kotlin.jvm.internal.l.g(r3, r0)
            return
    }

    @Override // p509z3.F
    public final void seekTo(int r1, long r2) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void seekTo(long r2) {
            r1 = this;
            com.apple.android.music.player.m0 r0 = r1.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.seekToPosition(r2)
            com.apple.android.music.player.Q$w r2 = new com.apple.android.music.player.Q$w
            r3 = 0
            r2.<init>(r1, r3)
            r0 = 3
            Uj.d r1 = r1.f46110g
            Nj.C1699g.c(r1, r3, r3, r2, r0)
            return
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void seekToDefaultPosition(int r4) {
            r3 = this;
            com.apple.android.music.player.m0 r0 = r3.f46104a
            if (r4 != 0) goto Lc
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r0.f46992h
            r1 = 0
            r3.seekToPosition(r1)
            goto L34
        Lc:
            com.apple.android.music.player.Z0 r3 = r3.f46107d
            java.util.List<z3.w> r3 = r3.f46317e
            java.lang.Object r3 = p042bi.v.e0(r4, r3)
            z3.w r3 = (p509z3.C7059w) r3
            r1 = -1
            if (r3 == 0) goto L29
            z3.y r3 = r3.f86992d
            if (r3 == 0) goto L29
            android.os.Bundle r3 = r3.f87167J
            if (r3 == 0) goto L29
            java.lang.String r4 = "com.apple.android.music.playback.metadata.ITEM_QUEUE_ID"
            long r3 = r3.getLong(r4, r1)
            goto L2a
        L29:
            r3 = r1
        L2a:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L2f
            return
        L2f:
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r0.f46992h
            r1.skipToQueueItemWithId(r3)
        L34:
            com.apple.android.music.playback.controller.MediaPlayerController r3 = r0.f46992h
            r3.play()
            return
    }

    @Override // p509z3.F
    public final void setPlayWhenReady(boolean r3) {
            r2 = this;
            com.apple.android.music.player.m0 r0 = r2.f46104a
            if (r3 == 0) goto La
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.play()
            goto Lf
        La:
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.pause()
        Lf:
            com.apple.android.music.player.Q$A r0 = new com.apple.android.music.player.Q$A
            r1 = 0
            r0.<init>(r2, r3, r1)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    @Override // p509z3.F
    public final void setRepeatMode(int r3) {
            r2 = this;
            com.apple.android.music.player.m0 r0 = r2.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            if (r3 == 0) goto Lc
            r1 = 1
            if (r3 == r1) goto Ld
            r1 = 2
            if (r3 == r1) goto Ld
        Lc:
            r1 = 0
        Ld:
            r0.setRepeatMode(r1)
            com.apple.android.music.player.Q$B r0 = new com.apple.android.music.player.Q$B
            r1 = 0
            r0.<init>(r2, r3, r1)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    @Override // p509z3.F
    public final void setShuffleModeEnabled(boolean r3) {
            r2 = this;
            com.apple.android.music.player.m0 r0 = r2.f46104a
            if (r3 == 0) goto Lb
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r1 = 1
            r0.setShuffleMode(r1)
            goto L11
        Lb:
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r1 = 0
            r0.setShuffleMode(r1)
        L11:
            com.apple.android.music.player.Q$C r0 = new com.apple.android.music.player.Q$C
            r1 = 0
            r0.<init>(r2, r3, r1)
            r3 = 3
            Uj.d r2 = r2.f46110g
            Nj.C1699g.c(r2, r1, r1, r0, r3)
            return
    }

    @Override // p509z3.F
    public final void setVideoSurface(android.view.Surface r1) {
            r0 = this;
            com.apple.android.music.player.m0 r0 = r0.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.setVideoOutputSurface(r1)
            return
    }

    @Override // p509z3.F
    public final void setVolume(float r1) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void stop() {
            r3 = this;
            com.apple.android.music.player.m0 r0 = r3.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.stop()
            com.apple.android.music.player.Q$F r0 = new com.apple.android.music.player.Q$F
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Uj.d r3 = r3.f46110g
            Nj.C1699g.c(r3, r1, r1, r0, r2)
            return
    }

    @Override // p509z3.F
    public final void t(int r1) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void u(p509z3.C7043f r1, boolean r2) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void v(int r1, int r2) {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void w() {
            r5 = this;
            com.apple.android.music.player.m0 r0 = r5.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r0.f46992h
            long r1 = r1.getCurrentPosition()
            r3 = 4000(0xfa0, double:1.9763E-320)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L1d
            com.apple.android.music.playback.controller.MediaPlayerController r1 = r0.f46992h
            boolean r1 = r1.canSkipToPreviousItem()
            if (r1 != 0) goto L17
            goto L1d
        L17:
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r0.skipToPreviousItem()
            goto L24
        L1d:
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            r1 = 0
            r0.seekToPosition(r1)
        L24:
            com.apple.android.music.player.Q$x r0 = new com.apple.android.music.player.Q$x
            r1 = 0
            r0.<init>(r5, r1)
            r2 = 3
            Uj.d r5 = r5.f46110g
            Nj.C1699g.c(r5, r1, r1, r0, r2)
            return
    }

    @Override // p509z3.F
    public final void x() {
            r0 = this;
            return
    }

    @Override // p509z3.F
    public final void y() {
            r0 = this;
            r0.m0()
            return
    }

    @Override // p509z3.F
    public final void z(int r6) {
            r5 = this;
            com.apple.android.music.player.m0 r0 = r5.f46104a
            com.apple.android.music.playback.controller.MediaPlayerController r0 = r0.f46992h
            boolean r1 = r0 instanceof com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController
            if (r1 == 0) goto Lb
            com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController r0 = (com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L23
            int r0 = r0.getVolume()
            r1 = 1
            int r0 = r0 - r1
            ui.f r2 = new ui.f
            r3 = 0
            r4 = 20
            r2.<init>(r3, r4, r1)
            int r0 = p425ui.j.i(r0, r2)
            r5.R(r0, r6)
        L23:
            return
    }
}
