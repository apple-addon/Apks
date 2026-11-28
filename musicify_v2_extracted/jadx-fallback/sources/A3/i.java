package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f195c;

    public /* synthetic */ i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f193a = r2
            r0.f194b = r1
            r0.f195c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r9 = this;
            int r0 = r9.f193a
            switch(r0) {
                case 0: goto L48;
                case 1: goto L3c;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r9.f194b
            f2.x r0 = (p113f2.x) r0
            int r1 = r0.f57821p
            java.lang.Object r9 = r9.f195c
            android.view.View[] r9 = (android.view.View[]) r9
            r2 = 0
            r3 = -1
            if (r1 == r3) goto L29
            int r1 = r9.length
            r4 = r2
        L15:
            if (r4 >= r1) goto L29
            r5 = r9[r4]
            int r6 = r0.f57821p
            long r7 = java.lang.System.nanoTime()
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r5.setTag(r6, r7)
            int r4 = r4 + 1
            goto L15
        L29:
            int r1 = r0.f57822q
            if (r1 == r3) goto L3b
            int r1 = r9.length
        L2e:
            if (r2 >= r1) goto L3b
            r3 = r9[r2]
            int r4 = r0.f57822q
            r5 = 0
            r3.setTag(r4, r5)
            int r2 = r2 + 1
            goto L2e
        L3b:
            return
        L3c:
            java.lang.Object r0 = r9.f194b
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r0 = (com.apple.android.music.player.mediarouter.cast.CastRemoteClient) r0
            java.lang.Object r9 = r9.f195c
            com.apple.android.music.playback.queue.MediaQueueItemsFactory$MediaQueueItems r9 = (com.apple.android.music.playback.queue.MediaQueueItemsFactory.MediaQueueItems) r9
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient.e(r0, r9)
            return
        L48:
            java.lang.String r0 = "audio"
            java.lang.Object r1 = r9.f194b
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Object r0 = r1.getSystemService(r0)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            A3.j.f196a = r0
            java.lang.Object r9 = r9.f195c
            C3.n r9 = (C3.C0996n) r9
            r9.d()
            return
    }
}
