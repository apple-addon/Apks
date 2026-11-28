package p443vg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p443vg.z f77858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Throwable f77859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.Map f77860c;

    public /* synthetic */ w(p443vg.z r1, java.lang.Throwable r2, java.util.Map r3) {
            r0 = this;
            r0.<init>()
            r0.f77858a = r1
            r0.f77859b = r2
            r0.f77860c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            vg.z r0 = r7.f77858a
            vg.u r0 = r0.f77872h
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            r0.getClass()
            long r1 = java.lang.System.currentTimeMillis()
            vg.D r4 = r0.f77850n
            if (r4 == 0) goto L1c
            java.util.concurrent.atomic.AtomicBoolean r4 = r4.f77756e
            boolean r4 = r4.get()
            if (r4 == 0) goto L1c
            return
        L1c:
            r4 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 / r4
            java.lang.String r4 = r0.e()
            if (r4 != 0) goto L26
            return
        L26:
            xg.c r5 = new xg.c
            java.util.Map r6 = r7.f77860c
            r5.<init>(r4, r1, r6)
            vg.S r1 = r0.f77849m
            r1.getClass()
            java.lang.String r0 = "FirebaseCrashlytics"
            r2 = 2
            android.util.Log.isLoggable(r0, r2)
            java.lang.Throwable r2 = r7.f77859b
            java.lang.String r4 = "error"
            r6 = 0
            r1.e(r2, r3, r4, r5, r6)
            return
    }
}
