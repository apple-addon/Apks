package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45736c;

    public /* synthetic */ i(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f45734a = r2
            r0.f45735b = r1
            r0.f45736c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f45734a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r1.f45735b
            com.google.android.exoplayer2.offline.DownloadHelper r0 = (com.google.android.exoplayer2.offline.DownloadHelper) r0
            java.lang.Object r1 = r1.f45736c
            com.google.android.exoplayer2.offline.DownloadHelper$Callback r1 = (com.google.android.exoplayer2.offline.DownloadHelper.Callback) r1
            com.google.android.exoplayer2.offline.DownloadHelper.b(r0, r1)
            return
        L11:
            java.lang.Object r0 = r1.f45735b
            com.apple.android.music.playback.player.PlaybackEventControl r0 = (com.apple.android.music.playback.player.PlaybackEventControl) r0
            java.lang.Object r1 = r1.f45736c
            java.lang.String r1 = (java.lang.String) r1
            com.apple.android.music.playback.player.PlaybackEventControl.l(r0, r1)
            return
    }
}
