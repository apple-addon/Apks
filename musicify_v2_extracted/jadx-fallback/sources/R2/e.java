package R2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16441d;

    public /* synthetic */ e(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f16438a = r4
            r0.f16439b = r1
            r0.f16440c = r2
            r0.f16441d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f16438a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f16439b
            qg.i r0 = (p345qg.i) r0
            qg.h r1 = new qg.h
            java.lang.Object r2 = r4.f16441d
            qg.j$a r2 = (qg.j.a) r2
            java.lang.Object r4 = r4.f16440c
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r1.<init>(r4, r2)
            java.util.concurrent.ExecutorService r4 = r0.f74358a
            r4.execute(r1)
            return
        L1c:
            java.lang.Object r0 = r4.f16439b
            androidx.emoji2.text.EmojiCompatInitializer$b r0 = (androidx.emoji2.text.EmojiCompatInitializer.b) r0
            java.lang.Object r1 = r4.f16440c
            androidx.emoji2.text.c$h r1 = (androidx.emoji2.text.c.h) r1
            java.lang.Object r4 = r4.f16441d
            java.util.concurrent.ThreadPoolExecutor r4 = (java.util.concurrent.ThreadPoolExecutor) r4
            r0.getClass()
            android.content.Context r0 = r0.f30816a     // Catch: java.lang.Throwable -> L48
            androidx.emoji2.text.e r0 = androidx.emoji2.text.a.a(r0)     // Catch: java.lang.Throwable -> L48
            if (r0 == 0) goto L4d
            androidx.emoji2.text.c$g r2 = r0.f30832a     // Catch: java.lang.Throwable -> L48
            androidx.emoji2.text.e$b r2 = (androidx.emoji2.text.e.b) r2     // Catch: java.lang.Throwable -> L48
            java.lang.Object r3 = r2.f30843d     // Catch: java.lang.Throwable -> L48
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L48
            r2.f30845f = r4     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4a
            androidx.emoji2.text.c$g r0 = r0.f30832a     // Catch: java.lang.Throwable -> L48
            androidx.emoji2.text.d r2 = new androidx.emoji2.text.d     // Catch: java.lang.Throwable -> L48
            r2.<init>(r1, r4)     // Catch: java.lang.Throwable -> L48
            r0.a(r2)     // Catch: java.lang.Throwable -> L48
            goto L5b
        L48:
            r0 = move-exception
            goto L55
        L4a:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4a
            throw r0     // Catch: java.lang.Throwable -> L48
        L4d:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L48
            java.lang.String r2 = "EmojiCompat font provider not available on this device."
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L48
            throw r0     // Catch: java.lang.Throwable -> L48
        L55:
            r1.a(r0)
            r4.shutdown()
        L5b:
            return
    }
}
