package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7888c;

    public /* synthetic */ K0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f7886a = r2
            r0.f7887b = r1
            r0.f7888c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f7886a
            switch(r0) {
                case 0: goto L1f;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f7888c
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r0
            q8.oa r0 = r0.f46499r0
            if (r0 == 0) goto L18
            java.lang.Object r2 = r2.f7887b
            com.apple.android.music.player.fragment.C r2 = (com.apple.android.music.player.fragment.C) r2
            androidx.recyclerview.widget.RecyclerView r0 = r0.f73139c0
            r1 = 0
            r2.c(r0, r1, r1)
            return
        L18:
            java.lang.String r2 = "queueSheetBinding"
            kotlin.jvm.internal.l.m(r2)
            r2 = 0
            throw r2
        L1f:
            java.lang.Object r0 = r2.f7888c
            android.media.metrics.TrackChangeEvent r0 = (android.media.metrics.TrackChangeEvent) r0
            java.lang.Object r2 = r2.f7887b
            J3.O0 r2 = (J3.O0) r2
            android.media.metrics.PlaybackSession r2 = r2.f7918d
            J3.D0.b(r2, r0)
            return
    }
}
