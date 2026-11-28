package Re;

/* JADX INFO: renamed from: Re.i3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1930i3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17888e;

    public RunnableC1930i3(Re.K2 r1, java.util.concurrent.atomic.AtomicReference r2, java.lang.String r3, java.lang.String r4, Re.k4 r5) {
            r0 = this;
            r0.<init>()
            r0.f17884a = r2
            r0.f17885b = r3
            r0.f17886c = r4
            r0.f17887d = r5
            r0.f17888e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r7.f17884a
            monitor-enter(r0)
            r1 = 0
            Re.K2 r2 = r7.f17888e     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            Re.U r3 = r2.f17447d     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            if (r3 != 0) goto L2d
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r3 = "(legacy) Failed to get conditional properties; not connected to service"
            java.lang.String r4 = r7.f17885b     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r5 = r7.f17886c     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.d(r3, r1, r4, r5)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r2 = r7.f17884a     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.List r3 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.set(r3)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r7 = r7.f17884a     // Catch: java.lang.Throwable -> L27
            r7.notify()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L27:
            r7 = move-exception
            goto L7e
        L29:
            r1 = move-exception
            goto L78
        L2b:
            r2 = move-exception
            goto L5b
        L2d:
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            if (r2 == 0) goto L43
            Re.k4 r2 = r7.f17887d     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r4 = r7.f17884a     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r5 = r7.f17885b     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r6 = r7.f17886c     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.List r2 = r3.J3(r5, r6, r2)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r4.set(r2)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            goto L50
        L43:
            java.util.concurrent.atomic.AtomicReference r2 = r7.f17884a     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r4 = r7.f17885b     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r5 = r7.f17886c     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.List r3 = r3.E0(r1, r4, r5)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.set(r3)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
        L50:
            Re.K2 r2 = r7.f17888e     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.A()     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r7 = r7.f17884a     // Catch: java.lang.Throwable -> L27
            r7.notify()     // Catch: java.lang.Throwable -> L27
            goto L76
        L5b:
            Re.K2 r3 = r7.f17888e     // Catch: java.lang.Throwable -> L29
            Re.m0 r3 = r3.j()     // Catch: java.lang.Throwable -> L29
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L29
            java.lang.String r4 = "(legacy) Failed to get conditional properties; remote exception"
            java.lang.String r5 = r7.f17885b     // Catch: java.lang.Throwable -> L29
            r3.d(r4, r1, r5, r2)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.atomic.AtomicReference r1 = r7.f17884a     // Catch: java.lang.Throwable -> L29
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L29
            r1.set(r2)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.atomic.AtomicReference r7 = r7.f17884a     // Catch: java.lang.Throwable -> L27
            r7.notify()     // Catch: java.lang.Throwable -> L27
        L76:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L78:
            java.util.concurrent.atomic.AtomicReference r7 = r7.f17884a     // Catch: java.lang.Throwable -> L27
            r7.notify()     // Catch: java.lang.Throwable -> L27
            throw r1     // Catch: java.lang.Throwable -> L27
        L7e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r7
    }
}
