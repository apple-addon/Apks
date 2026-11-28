package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N0 implements p448w2.a<java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.model.PlayerMediaItem f46079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.playback.queue.PlaybackQueueItemProvider f46080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f46081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f46082d;

    public N0(com.apple.android.music.playback.model.PlayerMediaItem r1, com.apple.android.music.playback.queue.PlaybackQueueItemProvider r2, android.content.Context r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.f46079a = r1
            r0.f46080b = r2
            r0.f46081c = r3
            r0.f46082d = r4
            return
    }

    @Override // p448w2.a
    public final void accept(java.lang.Boolean r4) {
            r3 = this;
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            com.apple.android.music.playback.model.PlayerMediaItem r4 = r3.f46079a
            if (r4 != 0) goto La
            goto L20
        La:
            com.apple.android.music.player.L0 r0 = com.apple.android.music.player.L0.f45981a
            int r1 = r4.getType()
            r0.getClass()
            r0 = 2
            if (r1 != r0) goto L21
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r1 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r1 = r1.areMusicVideosAllowed()
            if (r1 != 0) goto L21
        L20:
            return
        L21:
            int r4 = r4.getType()
            int r1 = com.apple.android.music.common.C3494u0.f41785a
            r1 = 0
            switch(r4) {
                case 1: goto L39;
                case 2: goto L3a;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L30;
                case 6: goto L2d;
                default: goto L2b;
            }
        L2b:
            r0 = r1
            goto L3a
        L2d:
            r0 = 14
            goto L3a
        L30:
            r0 = 42
            goto L3a
        L33:
            r0 = 27
            goto L3a
        L36:
            r0 = 30
            goto L3a
        L39:
            r0 = 1
        L3a:
            boolean r4 = com.apple.android.music.common.r.T(r0)
            if (r4 == 0) goto L43
            M9.p.l()
        L43:
            com.apple.android.music.playback.queue.PlaybackQueueItemProvider r4 = r3.f46080b
            boolean r0 = r3.f46082d
            r2 = 24
            android.content.Context r3 = r3.f46081c
            com.apple.android.music.player.L0.E(r1, r2, r3, r4, r0)
            return
    }
}
