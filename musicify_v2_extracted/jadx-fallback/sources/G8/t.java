package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t implements Dh.e, C3.C1004w.a, G6.c, J4.C1391e1.c, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5122b;

    public /* synthetic */ t(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5121a = r2
            r0.f5122b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f5121a
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            switch(r0) {
                case 0: goto L1e;
                case 1: goto L11;
                default: goto L7;
            }
        L7:
            com.apple.android.music.utils.y$c r3 = com.apple.android.music.utils.C4184y.c.STATUS_UNKNOWN
            java.lang.Object r2 = r2.f5122b
            com.apple.android.music.utils.y r2 = (com.apple.android.music.utils.C4184y) r2
            r2.d(r3)
            return
        L11:
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r2 = r2.f5122b
            java.util.concurrent.Semaphore r2 = (java.util.concurrent.Semaphore) r2
            r2.release()
            return
        L1e:
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r3 = r3.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "removeDownloadablePlaylist query operation resulted in ERROR "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " "
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.Object r2 = r2.f5122b
            G8.x r2 = (G8.x) r2
            r2.k(r3)
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5122b
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            java.lang.Object r0 = r0.getValue()
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r1)
            return
    }

    @Override // J4.C1391e1.c
    public void e(J4.r r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f5122b
            J4.e1 r0 = (J4.C1391e1) r0
            J4.z1 r0 = r0.f8499c
            r1.e3(r0, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f5121a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 2: goto L11;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f5122b
            J4.m4 r1 = (J4.m4) r1
            int r1 = r1.f8790A
            r2.onPlaybackStateChanged(r1)
            return
        L11:
            java.lang.Object r1 = r1.f5122b
            I3.s0 r1 = (I3.s0) r1
            int r1 = r1.f7144e
            r2.onPlaybackStateChanged(r1)
            return
    }
}
