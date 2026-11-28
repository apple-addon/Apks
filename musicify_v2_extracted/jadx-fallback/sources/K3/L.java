package K3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10188b;

    public /* synthetic */ L(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f10187a = r2
            r0.f10188b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f10187a
            switch(r0) {
                case 0: goto L4a;
                case 1: goto L1a;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f10188b
            com.apple.android.music.player.MediaPlaybackService r4 = (com.apple.android.music.player.MediaPlaybackService) r4
            J4.A1$b r0 = r4.f46076y
            if (r0 == 0) goto L16
            z3.F r0 = r0.c()
            if (r0 == 0) goto L16
            r0.pause()
        L16:
            r4.stopSelf()
            return
        L1a:
            java.lang.Object r4 = r4.f10188b
            Y3.j r4 = (Y3.j) r4
            android.view.Surface r0 = r4.f26666h
            if (r0 == 0) goto L38
            java.util.concurrent.CopyOnWriteArrayList<Y3.j$b> r1 = r4.f26659a
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r1.next()
            Y3.j$b r2 = (Y3.j.b) r2
            r2.c()
            goto L28
        L38:
            android.graphics.SurfaceTexture r1 = r4.f26665g
            if (r1 == 0) goto L3f
            r1.release()
        L3f:
            if (r0 == 0) goto L44
            r0.release()
        L44:
            r0 = 0
            r4.f26665g = r0
            r4.f26666h = r0
            return
        L4a:
            java.lang.Object r4 = r4.f10188b
            K3.M r4 = (K3.M) r4
            long r0 = r4.f10217a0
            r2 = 300000(0x493e0, double:1.482197E-318)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L62
            K3.Q$a r0 = r4.f10230n
            K3.Q r0 = r0.f10285a
            r1 = 1
            r0.f10280v1 = r1
            r0 = 0
            r4.f10217a0 = r0
        L62:
            return
    }
}
