package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 extends com.apple.android.music.player.F0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f45929b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f45930a;

    @Override // com.apple.android.music.player.F0
    public final void a(com.apple.android.music.playback.controller.MediaPlayerController r1) {
            r0 = this;
            r1.removeListener(r0)
            r1.addListener(r0)
            return
    }

    public final void b(com.apple.android.music.playback.model.PlayerQueueItem r10) {
            r9 = this;
            r0 = 0
            long r1 = r9.f45930a
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto Lb
            r1 = 1
            goto Lc
        Lb:
            r1 = r0
        Lc:
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = r9.f45930a
            long r5 = r5 - r7
            if (r1 == 0) goto L121
            r1 = 5000(0x1388, double:2.4703E-320)
            int r9 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r9 <= 0) goto L121
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            r9.getPersistentId()
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            boolean r9 = r9.isLiveRadio()
            if (r9 != 0) goto L120
            r10.getPlaybackQueueId()
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            r9.getPersistentId()
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            r1 = 0
            if (r9 != 0) goto L3e
            goto L8b
        L3e:
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            long r5 = r9.getPersistentId()
            int r9 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r9 <= 0) goto L5d
            com.apple.android.medialibrary.library.MediaLibrary$e r9 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r1 = M6.d.b.ID_TYPE_PID
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r10.getItem()
            long r2 = r2.getPersistentId()
            M6.d r4 = new M6.d
            r4.<init>(r9, r1, r2)
        L5b:
            r1 = r4
            goto L8b
        L5d:
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            java.lang.String r9 = r9.getSubscriptionStoreId()
            if (r9 == 0) goto L8b
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            java.lang.String r9 = r9.getSubscriptionStoreId()
            int r9 = r9.length()
            if (r9 <= 0) goto L8b
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()     // Catch: java.lang.NumberFormatException -> L8b
            java.lang.String r9 = r9.getSubscriptionStoreId()     // Catch: java.lang.NumberFormatException -> L8b
            long r1 = java.lang.Long.parseLong(r9)     // Catch: java.lang.NumberFormatException -> L8b
            com.apple.android.medialibrary.library.MediaLibrary$e r9 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
            M6.d$b r3 = M6.d.b.ID_TYPE_SUBSCRIPTION_STORE_ID
            M6.d r4 = new M6.d
            r4.<init>(r9, r3, r1)
            goto L5b
        L8b:
            if (r1 != 0) goto L96
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            r9.getPersistentId()
            goto L120
        L96:
            com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
            if (r9 != 0) goto La5
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            r9.getPersistentId()
            goto L120
        La5:
            com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            boolean r10 = r9.isReady()
            if (r10 != 0) goto Lcb
            A6.b r10 = new A6.b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "addItemToHistoryPlaylist error, state = "
            r1.<init>(r2)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r9 = r9.f37779h
            r1.append(r9)
            java.lang.String r9 = r1.toString()
            r10.<init>(r9)
            Mh.h r9 = p522zh.m.e(r10)
            goto L118
        Lcb:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r10 = r9.f37778g
            I6.b r2 = new I6.b
            E5.b r3 = r9.f37776e
            java.lang.Object r3 = r3.f3194a
            java.util.concurrent.atomic.AtomicInteger r3 = (java.util.concurrent.atomic.AtomicInteger) r3
            int r3 = r3.getAndIncrement()
            java.lang.String r4 = "b"
            r2.<init>(r3, r4, r9)
            r2.f7277f = r10
            r2.f7278g = r1
            java.util.concurrent.ExecutorService r10 = I6.V.f7270e
            Oh.o r1 = Wh.a.f25060a
            Oh.d r1 = new Oh.d
            r1.<init>(r10)
            Mh.o r10 = r2.l(r1)
            G6.i r1 = new G6.i
            E6.a r3 = r9.f37775d
            r1.<init>(r2, r3)
            Mh.f r4 = new Mh.f
            r4.<init>(r10, r1)
            G6.h r10 = new G6.h
            r10.<init>(r2, r3)
            Mh.d r1 = new Mh.d
            r1.<init>(r4, r10)
            G6.j r10 = new G6.j
            r10.<init>(r2, r3)
            Mh.g r2 = new Mh.g
            r2.<init>(r1, r10)
            A6.g r10 = new A6.g
            r10.<init>(r9, r0)
            Mh.i r9 = r2.f(r10)
        L118:
            com.apple.android.music.player.A0 r10 = new com.apple.android.music.player.A0
            r10.<init>(r0)
            r9.b(r10)
        L120:
            return
        L121:
            com.apple.android.music.playback.model.PlayerMediaItem r9 = r10.getItem()
            r9.getPersistentId()
            return
    }

    @Override // com.apple.android.music.player.Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onCurrentItemChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, com.apple.android.music.playback.model.PlayerQueueItem r3) {
            r0 = this;
            if (r2 == 0) goto Lb
            r0.b(r2)
            long r1 = java.lang.System.currentTimeMillis()
            r0.f45930a = r1
        Lb:
            return
    }

    @Override // com.apple.android.music.player.Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onItemEnded(com.apple.android.music.playback.controller.MediaPlayerController r1, com.apple.android.music.playback.model.PlayerQueueItem r2, long r3) {
            r0 = this;
            r0.b(r2)
            long r1 = java.lang.System.currentTimeMillis()
            r0.f45930a = r1
            return
    }

    @Override // com.apple.android.music.player.Y, com.apple.android.music.playback.controller.MediaPlayerController.Listener
    public final void onPlaybackStateChanged(com.apple.android.music.playback.controller.MediaPlayerController r1, int r2, int r3) {
            r0 = this;
            r2 = 1
            if (r3 != r2) goto La
            long r1 = java.lang.System.currentTimeMillis()
            r0.f45930a = r1
            return
        La:
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r1.getCurrentItem()
            if (r1 == 0) goto L13
            r0.b(r1)
        L13:
            r1 = 0
            r0.f45930a = r1
            return
    }
}
