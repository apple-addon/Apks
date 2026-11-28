package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1749c;

    public /* synthetic */ f0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1747a = r2
            r0.f1748b = r1
            r0.f1749c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Object r0 = r4.f1749c
            java.lang.Object r1 = r4.f1748b
            int r4 = r4.f1747a
            switch(r4) {
                case 0: goto L36;
                case 1: goto L23;
                default: goto L9;
            }
        L9:
            com.apple.android.music.mli.MLIViewModel r1 = (com.apple.android.music.mli.MLIViewModel) r1
            int r4 = r1.getCallLog()
            int r4 = r4 + 1
            r1.setCallLog(r4)
            com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
            r1.getCallLog()
            com.apple.android.music.mli.MLIViewModel.access$getTAG$cp()
            com.apple.android.music.mli.MLIViewModel$a r0 = (com.apple.android.music.mli.MLIViewModel.a) r0
            com.apple.android.music.mli.MLIViewModel.access$startMli(r1, r0)
            return
        L23:
            K3.q r1 = (K3.C1614q) r1
            r1.getClass()
            int r4 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r4 = r1.f10419b
            androidx.media3.exoplayer.c r4 = r4.f31752a
            J3.a r4 = r4.f31743s
            java.lang.String r0 = (java.lang.String) r0
            r4.f(r0)
            return
        L36:
            C3.i0 r1 = (C3.i0) r1
            C3.i0$a r4 = r1.f1761a
            r4.getClass()
            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
            boolean r1 = r0.get()
            if (r1 == 0) goto L55
            java.lang.Thread r1 = new java.lang.Thread
            C3.h0 r2 = new C3.h0
            r3 = 0
            r2.<init>(r4, r3, r0)
            java.lang.String r4 = "ExoPlayer:WakeLockManager"
            r1.<init>(r2, r4)
            r1.start()
        L55:
            return
    }
}
