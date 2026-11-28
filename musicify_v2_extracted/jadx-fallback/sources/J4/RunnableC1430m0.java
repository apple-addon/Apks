package J4;

/* JADX INFO: renamed from: J4.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1430m0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8744b;

    public /* synthetic */ RunnableC1430m0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8743a = r2
            r0.f8744b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f8743a
            switch(r0) {
                case 0: goto L79;
                case 1: goto L71;
                case 2: goto L34;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f8744b
            xg.o r4 = (p481xg.o) r4
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r0 = r4.f83904g
            monitor-enter(r0)
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r1 = r4.f83904g     // Catch: java.lang.Throwable -> L24
            boolean r1 = r1.isMarked()     // Catch: java.lang.Throwable -> L24
            r2 = 0
            if (r1 == 0) goto L26
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r1 = r4.f83904g     // Catch: java.lang.Throwable -> L24
            java.lang.Object r1 = r1.getReference()     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L24
            java.util.concurrent.atomic.AtomicMarkableReference<java.lang.String> r3 = r4.f83904g     // Catch: java.lang.Throwable -> L24
            r3.set(r1, r2)     // Catch: java.lang.Throwable -> L24
            r2 = 1
            goto L27
        L24:
            r4 = move-exception
            goto L32
        L26:
            r1 = 0
        L27:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L31
            xg.h r0 = r4.f83898a
            java.lang.String r4 = r4.f83900c
            r0.h(r4, r1)
        L31:
            return
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r4
        L34:
            java.lang.Object r4 = r4.f8744b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r4 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r4
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r0 = r4.f46504w0
            r1 = 0
            java.lang.String r2 = "adapter"
            if (r0 == 0) goto L4f
            ea.a r3 = r4.f46501t0
            if (r3 == 0) goto L4b
            int r3 = r3.f57197n
            int r3 = r3 + 1
            r0.H0(r3)
            goto L4f
        L4b:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L4f:
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r0 = r4.f46504w0
            if (r0 == 0) goto L64
            ea.a r3 = r4.f46501t0
            if (r3 == 0) goto L60
            int r2 = r3.f57197n
            int r2 = r2 + 1
            r3 = 0
            r0.u1(r2, r3)
            goto L64
        L60:
            kotlin.jvm.internal.l.m(r2)
            throw r1
        L64:
            java.lang.Boolean r0 = r4.f46496o0
            if (r0 == 0) goto L70
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L70
            r4.f46496o0 = r1
        L70:
            return
        L71:
            r0 = 1
            java.lang.Object r4 = r4.f8744b
            R3.F r4 = (R3.F) r4
            r4.f16542n0 = r0
            return
        L79:
            java.lang.Object r4 = r4.f8744b
            J4.B r4 = (J4.B) r4
            r4.release()
            return
    }
}
