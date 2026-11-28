package J4;

/* JADX INFO: renamed from: J4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1374b implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8432b;

    public /* synthetic */ RunnableC1374b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8431a = r2
            r0.f8432b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            java.lang.Object r0 = r5.f8432b
            int r5 = r5.f8431a
            switch(r5) {
                case 0: goto L33;
                case 1: goto L2d;
                default: goto L7;
            }
        L7:
            androidx.compose.ui.platform.a r0 = (androidx.compose.ui.platform.a) r0
            java.lang.String r5 = "AndroidOwner:outOfFrameExecutor"
            android.os.Trace.beginSection(r5)
        Le:
            bi.l<oi.a<kotlin.Unit>> r5 = r0.f30056h     // Catch: java.lang.Throwable -> L28
            boolean r5 = r5.isEmpty()     // Catch: java.lang.Throwable -> L28
            if (r5 != 0) goto L22
            bi.l<oi.a<kotlin.Unit>> r5 = r0.f30056h     // Catch: java.lang.Throwable -> L28
            java.lang.Object r5 = r5.removeLast()     // Catch: java.lang.Throwable -> L28
            oi.a r5 = (p308oi.a) r5     // Catch: java.lang.Throwable -> L28
            r5.invoke()     // Catch: java.lang.Throwable -> L28
            goto Le
        L22:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L28
            android.os.Trace.endSection()
            return
        L28:
            r5 = move-exception
            android.os.Trace.endSection()
            throw r5
        L2d:
            N4.m$e r0 = (N4.m.e) r0
            r0.b()
            return
        L33:
            J4.d r0 = (J4.C1384d) r0
            r0.getClass()
            android.content.IntentFilter r5 = new android.content.IntentFilter
            java.lang.String r1 = "androidx.car.app.connection.action.CAR_CONNECTION_UPDATED"
            r5.<init>(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            J4.d$a r3 = r0.f8470d
            android.content.Context r4 = r0.f8467a
            if (r1 < r2) goto L4e
            r1 = 2
            r4.registerReceiver(r3, r5, r1)
            goto L51
        L4e:
            r4.registerReceiver(r3, r5)
        L51:
            r0.a()
            return
    }
}
