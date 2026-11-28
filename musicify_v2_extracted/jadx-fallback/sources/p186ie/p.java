package p186ie;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f59819b;

    public /* synthetic */ p(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f59818a = r2
            r0.f59819b = r1
            r0.<init>()
            return
    }

    public p(p245le.C5419y r2) {
            r1 = this;
            r0 = 1
            r1.f59818a = r0
            r1.<init>()
            java.util.Objects.requireNonNull(r2)
            r1.f59819b = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            int r0 = r7.f59818a
            switch(r0) {
                case 0: goto L21;
                case 1: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Object r7 = r7.f59819b
            android.view.View r7 = (android.view.View) r7
            android.view.ViewPropertyAnimator r7 = r7.animate()
            r0 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r7 = r7.alpha(r0)
            r0 = 250(0xfa, double:1.235E-321)
            r7.setDuration(r0)
            return
        L19:
            java.lang.Object r7 = r7.f59819b
            le.y r7 = (p245le.C5419y) r7
            r7.a()
            return
        L21:
            java.lang.Object r0 = r7.f59819b
            ie.t r0 = (p186ie.t) r0
            monitor-enter(r0)
            int r1 = r0.f59823a     // Catch: java.lang.Throwable -> L2d
            r2 = 2
            if (r1 == r2) goto L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            goto L3c
        L2d:
            r7 = move-exception
            goto Lcf
        L30:
            java.util.ArrayDeque r1 = r0.f59826d     // Catch: java.lang.Throwable -> L2d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L2d
            if (r1 == 0) goto L3d
            r0.c()     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
        L3c:
            return
        L3d:
            java.util.ArrayDeque r1 = r0.f59826d     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r1 = r1.poll()     // Catch: java.lang.Throwable -> L2d
            ie.w r1 = (p186ie.w) r1     // Catch: java.lang.Throwable -> L2d
            android.util.SparseArray r2 = r0.f59827e     // Catch: java.lang.Throwable -> L2d
            int r3 = r1.f59831a     // Catch: java.lang.Throwable -> L2d
            r2.put(r3, r1)     // Catch: java.lang.Throwable -> L2d
            ie.z r2 = r0.f59828f     // Catch: java.lang.Throwable -> L2d
            java.util.concurrent.ScheduledExecutorService r2 = r2.f59837b     // Catch: java.lang.Throwable -> L2d
            Re.n2 r3 = new Re.n2     // Catch: java.lang.Throwable -> L2d
            r3.<init>(r0, r1)     // Catch: java.lang.Throwable -> L2d
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L2d
            r5 = 30
            r2.schedule(r3, r5, r4)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            java.lang.String r2 = "MessengerIpcClient"
            r3 = 3
            boolean r2 = android.util.Log.isLoggable(r2, r3)
            if (r2 == 0) goto L6f
            java.lang.String r2 = java.lang.String.valueOf(r1)
            java.lang.String r3 = "Sending "
            r3.concat(r2)
        L6f:
            ie.z r2 = r0.f59828f
            android.os.Messenger r3 = r0.f59824b
            int r4 = r1.f59833c
            android.content.Context r2 = r2.f59836a
            android.os.Message r5 = android.os.Message.obtain()
            r5.what = r4
            int r4 = r1.f59831a
            r5.arg1 = r4
            r5.replyTo = r3
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            boolean r4 = r1.b()
            java.lang.String r6 = "oneWay"
            r3.putBoolean(r6, r4)
            java.lang.String r2 = r2.getPackageName()
            java.lang.String r4 = "pkg"
            r3.putString(r4, r2)
            android.os.Bundle r1 = r1.f59834d
            java.lang.String r2 = "data"
            r3.putBundle(r2, r1)
            r5.setData(r3)
            ie.u r1 = r0.f59825c     // Catch: android.os.RemoteException -> Lc5
            android.os.Messenger r2 = r1.f59829a     // Catch: android.os.RemoteException -> Lc5
            if (r2 == 0) goto Laf
            r2.send(r5)     // Catch: android.os.RemoteException -> Lc5
            goto L21
        Laf:
            ie.l r1 = r1.f59830b     // Catch: android.os.RemoteException -> Lc5
            if (r1 == 0) goto Lbd
            android.os.Messenger r1 = r1.f59807a     // Catch: android.os.RemoteException -> Lc5
            r1.getClass()     // Catch: android.os.RemoteException -> Lc5
            r1.send(r5)     // Catch: android.os.RemoteException -> Lc5
            goto L21
        Lbd:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: android.os.RemoteException -> Lc5
            java.lang.String r2 = "Both messengers are null"
            r1.<init>(r2)     // Catch: android.os.RemoteException -> Lc5
            throw r1     // Catch: android.os.RemoteException -> Lc5
        Lc5:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            r0.a(r1)
            goto L21
        Lcf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2d
            throw r7
    }
}
