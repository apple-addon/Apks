package Re;

/* JADX INFO: renamed from: Re.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1940k3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReference f17925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f17929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17930f;

    public RunnableC1940k3(Re.K2 r1, java.util.concurrent.atomic.AtomicReference r2, java.lang.String r3, java.lang.String r4, Re.k4 r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f17925a = r2
            r0.f17926b = r3
            r0.f17927c = r4
            r0.f17928d = r5
            r0.f17929e = r6
            r0.f17930f = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            java.util.concurrent.atomic.AtomicReference r0 = r8.f17925a
            monitor-enter(r0)
            r1 = 0
            Re.K2 r2 = r8.f17930f     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            Re.U r3 = r2.f17447d     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            if (r3 != 0) goto L2d
            Re.m0 r2 = r2.j()     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            Re.o0 r2 = r2.f17991f     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r3 = "(legacy) Failed to get user properties; not connected to service"
            java.lang.String r4 = r8.f17926b     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r5 = r8.f17927c     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.d(r3, r1, r4, r5)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r2 = r8.f17925a     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.List r3 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.set(r3)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r8 = r8.f17925a     // Catch: java.lang.Throwable -> L27
            r8.notify()     // Catch: java.lang.Throwable -> L27
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L27:
            r8 = move-exception
            goto L82
        L29:
            r1 = move-exception
            goto L7c
        L2b:
            r2 = move-exception
            goto L5f
        L2d:
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            if (r2 == 0) goto L45
            Re.k4 r2 = r8.f17928d     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r4 = r8.f17925a     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r5 = r8.f17926b     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r6 = r8.f17927c     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            boolean r7 = r8.f17929e     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.List r2 = r3.E3(r5, r6, r7, r2)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r4.set(r2)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            goto L54
        L45:
            java.util.concurrent.atomic.AtomicReference r2 = r8.f17925a     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r4 = r8.f17926b     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.lang.String r5 = r8.f17927c     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            boolean r6 = r8.f17929e     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.List r3 = r3.b0(r1, r4, r5, r6)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.set(r3)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
        L54:
            Re.K2 r2 = r8.f17930f     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            r2.A()     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L2b
            java.util.concurrent.atomic.AtomicReference r8 = r8.f17925a     // Catch: java.lang.Throwable -> L27
            r8.notify()     // Catch: java.lang.Throwable -> L27
            goto L7a
        L5f:
            Re.K2 r3 = r8.f17930f     // Catch: java.lang.Throwable -> L29
            Re.m0 r3 = r3.j()     // Catch: java.lang.Throwable -> L29
            Re.o0 r3 = r3.f17991f     // Catch: java.lang.Throwable -> L29
            java.lang.String r4 = "(legacy) Failed to get user properties; remote exception"
            java.lang.String r5 = r8.f17926b     // Catch: java.lang.Throwable -> L29
            r3.d(r4, r1, r5, r2)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.atomic.AtomicReference r1 = r8.f17925a     // Catch: java.lang.Throwable -> L29
            java.util.List r2 = java.util.Collections.EMPTY_LIST     // Catch: java.lang.Throwable -> L29
            r1.set(r2)     // Catch: java.lang.Throwable -> L29
            java.util.concurrent.atomic.AtomicReference r8 = r8.f17925a     // Catch: java.lang.Throwable -> L27
            r8.notify()     // Catch: java.lang.Throwable -> L27
        L7a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            return
        L7c:
            java.util.concurrent.atomic.AtomicReference r8 = r8.f17925a     // Catch: java.lang.Throwable -> L27
            r8.notify()     // Catch: java.lang.Throwable -> L27
            throw r1     // Catch: java.lang.Throwable -> L27
        L82:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L27
            throw r8
    }
}
