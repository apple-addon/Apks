package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3888d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f46352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f46354d;

    public /* synthetic */ RunnableC3888d(java.lang.Object r1, java.lang.String r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f46351a = r4
            r0.f46353c = r1
            r0.f46352b = r2
            r0.f46354d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f46351a
            switch(r0) {
                case 0: goto L17;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f46353c
            com.apple.android.music.replay.ReplayFragment r0 = (com.apple.android.music.replay.ReplayFragment) r0
            com.apple.android.music.replay.ReplayViewModel r0 = r0.d1()
            java.lang.String r1 = r3.f46352b
            java.lang.Object r3 = r3.f46354d
            java.lang.String r3 = (java.lang.String) r3
            r0.fetchPageData(r1, r3)
            return
        L17:
            java.lang.Object r0 = r3.f46353c
            com.apple.android.music.model.Song r0 = (com.apple.android.music.model.Song) r0
            java.util.Map r1 = r0.getEditorialVideos()
            if (r1 == 0) goto L77
            boolean r1 = r1.isEmpty()
            r2 = 1
            r1 = r1 ^ r2
            if (r1 != r2) goto L77
            com.apple.android.music.player.e$a r1 = com.apple.android.music.player.C3890e.f46363e
            if (r1 == 0) goto L30
            java.lang.String r1 = r1.f46370a
            goto L31
        L30:
            r1 = 0
        L31:
            java.lang.String r2 = r3.f46352b
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L6c
            java.util.Map r0 = r0.getEditorialVideos()
            java.lang.String r0 = com.apple.android.music.playback.util.SerializationUtils.serializeStringObjectMap(r0)
            java.lang.Object r3 = r3.f46354d
            z3.y r3 = (p509z3.y) r3
            z3.y$a r1 = r3.a()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            android.os.Bundle r3 = r3.f87167J
            if (r3 != 0) goto L57
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
        L57:
            r2.putAll(r3)
            java.lang.String r3 = "com.apple.android.music.playback.metadata.ALBUM_EDITORIAL_VIDEOS"
            r2.putString(r3, r0)
            r1.f87201I = r2
            z3.y r3 = new z3.y
            r3.<init>(r1)
            com.apple.android.music.player.e r0 = com.apple.android.music.player.C3890e.f46359a
            r0.D(r3)
            goto L77
        L6c:
            com.apple.android.music.player.e$a r3 = com.apple.android.music.player.C3890e.f46363e
            if (r3 == 0) goto L74
            r0.getTitle()
            goto L77
        L74:
            r0.getTitle()
        L77:
            return
    }
}
