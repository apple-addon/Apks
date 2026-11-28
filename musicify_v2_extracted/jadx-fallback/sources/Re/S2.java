package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f17630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f17632d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4665p0 f17633e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17634f;

    public S2(Re.K2 r1, java.lang.String r2, java.lang.String r3, Re.k4 r4, boolean r5, com.google.android.gms.internal.measurement.InterfaceC4665p0 r6) {
            r0 = this;
            r0.<init>()
            r0.f17629a = r2
            r0.f17630b = r3
            r0.f17631c = r4
            r0.f17632d = r5
            r0.f17633e = r6
            r0.f17634f = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r7 = this;
            Re.k4 r0 = r7.f17631c
            java.lang.String r1 = r7.f17629a
            com.google.android.gms.internal.measurement.p0 r2 = r7.f17633e
            Re.K2 r3 = r7.f17634f
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            Re.U r5 = r3.f17447d     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            java.lang.String r6 = r7.f17630b
            if (r5 != 0) goto L2a
            Re.m0 r7 = r3.j()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            Re.o0 r7 = r7.f17991f     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            java.lang.String r0 = "Failed to get user properties; not connected to service"
            r7.c(r0, r1, r6)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            Re.o4 r7 = r3.e()
            r7.H(r2, r4)
            return
        L26:
            r7 = move-exception
            goto L52
        L28:
            r7 = move-exception
            goto L3f
        L2a:
            boolean r7 = r7.f17632d     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            java.util.List r7 = r5.E3(r1, r6, r7, r0)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            android.os.Bundle r4 = Re.o4.v(r7)     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            r3.A()     // Catch: java.lang.Throwable -> L26 android.os.RemoteException -> L28
            Re.o4 r7 = r3.e()
            r7.H(r2, r4)
            return
        L3f:
            Re.m0 r0 = r3.j()     // Catch: java.lang.Throwable -> L26
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L26
            java.lang.String r5 = "Failed to get user properties; remote exception"
            r0.c(r5, r1, r7)     // Catch: java.lang.Throwable -> L26
            Re.o4 r7 = r3.e()
            r7.H(r2, r4)
            return
        L52:
            Re.o4 r0 = r3.e()
            r0.H(r2, r4)
            throw r7
    }
}
