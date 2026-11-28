package Re;

/* JADX INFO: renamed from: Re.l3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1945l3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4665p0 f17979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17980e;

    public RunnableC1945l3(Re.K2 r1, java.lang.String r2, java.lang.String r3, Re.k4 r4, com.google.android.gms.internal.measurement.InterfaceC4665p0 r5) {
            r0 = this;
            r0.<init>()
            r0.f17976a = r2
            r0.f17977b = r3
            r0.f17978c = r4
            r0.f17979d = r5
            r0.f17980e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.k4 r0 = r7.f17978c
            java.lang.String r1 = r7.f17977b
            java.lang.String r2 = r7.f17976a
            com.google.android.gms.internal.measurement.p0 r3 = r7.f17979d
            Re.K2 r7 = r7.f17980e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            Re.U r5 = r7.f17447d     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            if (r5 != 0) goto L2a
            Re.m0 r0 = r7.j()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            java.lang.String r5 = "Failed to get conditional properties; not connected to service"
            r0.c(r5, r2, r1)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            Re.o4 r7 = r7.e()
            r7.I(r3, r4)
            return
        L26:
            r0 = move-exception
            goto L50
        L28:
            r0 = move-exception
            goto L3d
        L2a:
            java.util.List r0 = r5.J3(r2, r1, r0)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            java.util.ArrayList r4 = Re.o4.c0(r0)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            r7.A()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            Re.o4 r7 = r7.e()
            r7.I(r3, r4)
            return
        L3d:
            Re.m0 r5 = r7.j()     // Catch: java.lang.Throwable -> L26
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L26
            java.lang.String r6 = "Failed to get conditional properties; remote exception"
            r5.d(r6, r2, r1, r0)     // Catch: java.lang.Throwable -> L26
            Re.o4 r7 = r7.e()
            r7.I(r3, r4)
            return
        L50:
            Re.o4 r7 = r7.e()
            r7.I(r3, r4)
            throw r0
    }
}
