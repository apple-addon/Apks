package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1756c;

    public /* synthetic */ h0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1754a = r2
            r0.f1755b = r1
            r0.f1756c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            int r0 = r6.f1754a
            switch(r0) {
                case 0: goto L8c;
                case 1: goto L75;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.f1755b
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment r0 = (com.apple.android.music.player.fragment.NewPlayerQueueViewFragment) r0
            com.apple.android.music.player.fragment.NewPlayerQueueViewFragment$onCreateView$3 r1 = r0.f46504w0
            if (r1 == 0) goto L74
            int r2 = r1.e1()
            ea.a r3 = r0.f46501t0
            r4 = 0
            java.lang.String r5 = "adapter"
            if (r3 == 0) goto L70
            int r3 = r3.f57197n
            if (r2 > r3) goto L36
            int r2 = r1.f1()
            ea.a r3 = r0.f46501t0
            if (r3 == 0) goto L32
            int r3 = r3.f57197n
            if (r2 < r3) goto L36
            android.view.View r1 = r1.E(r3)
            if (r1 == 0) goto L36
            r1.getTop()
            goto L36
        L32:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L36:
            java.lang.Object r6 = r6.f1756c
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r6, r2)
            r1.<init>(r2)
            java.util.Iterator r6 = r6.iterator()
        L49:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L5e
            java.lang.Object r2 = r6.next()
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            fa.d r3 = new fa.d
            r3.<init>(r2)
            r1.add(r3)
            goto L49
        L5e:
            com.apple.android.music.player.e1 r6 = r0.f46816a
            boolean r2 = r1.isEmpty()
            r2 = r2 ^ 1
            r6.f46413h0 = r2
            com.apple.android.music.player.queuefa.NewPlayerQueueViewModel r6 = r0.f2()
            r6.updateHistory(r1)
            goto L74
        L70:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L74:
            return
        L75:
            java.lang.Object r0 = r6.f1755b
            K3.q r0 = (K3.C1614q) r0
            r0.getClass()
            int r1 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r0 = r0.f10419b
            java.lang.Object r6 = r6.f1756c
            C4.f r6 = (C4.f) r6
            androidx.media3.exoplayer.c r0 = r0.f31752a
            J3.a r0 = r0.f31743s
            r0.p(r6)
            return
        L8c:
            java.lang.Object r0 = r6.f1755b
            C3.i0$a r0 = (C3.i0.a) r0
            java.lang.Object r6 = r6.f1756c
            java.util.concurrent.atomic.AtomicBoolean r6 = (java.util.concurrent.atomic.AtomicBoolean) r6
            monitor-enter(r0)
            boolean r6 = r6.get()     // Catch: java.lang.Throwable -> La3
            if (r6 == 0) goto La5
            android.os.PowerManager$WakeLock r6 = r0.f1767b     // Catch: java.lang.Throwable -> La3
            if (r6 == 0) goto La5
            r6.release()     // Catch: java.lang.Throwable -> La3
            goto La5
        La3:
            r6 = move-exception
            goto La7
        La5:
            monitor-exit(r0)
            return
        La7:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> La3
            throw r6
    }
}
