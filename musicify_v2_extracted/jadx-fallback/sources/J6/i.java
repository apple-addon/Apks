package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9195d;

    public /* synthetic */ i(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f9192a = r4
            r0.f9193b = r1
            r0.f9194c = r2
            r0.f9195d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f9192a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f9194c
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl r0 = (com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl) r0
            java.lang.Object r1 = r3.f9195d
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            java.lang.Object r3 = r3.f9193b
            java.lang.String r3 = (java.lang.String) r3
            com.apple.android.music.playback.player.kotlinlease.lease.PlaybackLeaseManagerImpl.b(r3, r0, r1)
            return
        L15:
            java.lang.Object r0 = r3.f9193b
            J6.q r0 = (J6.q) r0
            r0.getClass()
            J6.o r1 = new J6.o
            java.lang.Object r2 = r3.f9194c
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            java.lang.Object r3 = r3.f9195d
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            r1.<init>(r0, r2, r3)
            java.util.concurrent.ExecutorService r3 = r0.f9228i
            r3.submit(r1)
            return
    }
}
