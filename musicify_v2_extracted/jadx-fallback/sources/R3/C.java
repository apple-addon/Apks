package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16502b;

    public /* synthetic */ C(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16501a = r2
            r0.f16502b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f16501a
            switch(r0) {
                case 0: goto L62;
                case 1: goto L51;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f16502b
            r0 = r4
            xg.o$a r0 = (xg.o.a) r0
            java.util.concurrent.atomic.AtomicReference<java.lang.Runnable> r4 = r0.f83906b
            r1 = 0
            r4.set(r1)
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r4 = r0.f83905a     // Catch: java.lang.Throwable -> L3b
            boolean r4 = r4.isMarked()     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L40
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r4 = r0.f83905a     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r4 = r4.getReference()     // Catch: java.lang.Throwable -> L3b
            xg.e r4 = (p481xg.e) r4     // Catch: java.lang.Throwable -> L3b
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L3b
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L3d
            java.util.HashMap r2 = r4.f83861a     // Catch: java.lang.Throwable -> L3d
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3d
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3b
            java.util.concurrent.atomic.AtomicMarkableReference<xg.e> r4 = r0.f83905a     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r2 = r4.getReference()     // Catch: java.lang.Throwable -> L3b
            xg.e r2 = (p481xg.e) r2     // Catch: java.lang.Throwable -> L3b
            r3 = 0
            r4.set(r2, r3)     // Catch: java.lang.Throwable -> L3b
            goto L40
        L3b:
            r4 = move-exception
            goto L4f
        L3d:
            r1 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3d
            throw r1     // Catch: java.lang.Throwable -> L3b
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L4e
            xg.o r4 = r0.f83908d
            xg.h r2 = r4.f83898a
            java.lang.String r4 = r4.f83900c
            boolean r0 = r0.f83907c
            r2.g(r4, r1, r0)
        L4e:
            return
        L4f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L3b
            throw r4
        L51:
            java.lang.Object r4 = r4.f16502b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r4 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r4
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r4 = r4.f46504w0
            if (r4 == 0) goto L5e
            android.os.Parcelable r0 = com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46483K0
            r4.v0(r0)
        L5e:
            r4 = 0
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment.f46483K0 = r4
            return
        L62:
            java.lang.Object r4 = r4.f16502b
            R3.F r4 = (R3.F) r4
            r4.p()
            return
    }
}
