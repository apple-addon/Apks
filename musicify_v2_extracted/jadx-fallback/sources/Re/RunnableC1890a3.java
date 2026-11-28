package Re;

/* JADX INFO: renamed from: Re.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1890a3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC4665p0 f17701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17702c;

    public RunnableC1890a3(Re.K2 r1, Re.k4 r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) {
            r0 = this;
            r0.<init>()
            r0.f17700a = r2
            r0.f17701b = r3
            r0.f17702c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            Re.k4 r0 = r6.f17700a
            java.lang.String r1 = "Failed to get app instance id"
            com.google.android.gms.internal.measurement.p0 r2 = r6.f17701b
            Re.K2 r6 = r6.f17702c
            r3 = 0
            Re.x0 r4 = r6.d()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.y1 r4 = r4.s()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.y1$a r5 = Re.C2007y1.a.zzb     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            boolean r4 = r4.i(r5)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            if (r4 != 0) goto L40
            Re.m0 r0 = r6.j()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.o0 r0 = r0.l     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            java.lang.String r4 = "Analytics storage consent denied; will not get app instance id"
            r0.b(r4)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.I1 r0 = r6.h()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            r0.J(r3)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.x0 r0 = r6.d()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.A0 r0 = r0.f18202h     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            r0.b(r3)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.o4 r6 = r6.e()
            r6.M(r3, r2)
            return
        L3c:
            r0 = move-exception
            goto L87
        L3e:
            r0 = move-exception
            goto L76
        L40:
            Re.U r4 = r6.f17447d     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            if (r4 != 0) goto L55
            Re.m0 r0 = r6.j()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.o0 r0 = r0.f17991f     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            r0.b(r1)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.o4 r6 = r6.e()
            r6.M(r3, r2)
            return
        L55:
            java.lang.String r3 = r4.x0(r0)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            if (r3 == 0) goto L6b
            Re.I1 r0 = r6.h()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            r0.J(r3)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.x0 r0 = r6.d()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.A0 r0 = r0.f18202h     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            r0.b(r3)     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
        L6b:
            r6.A()     // Catch: java.lang.Throwable -> L3c android.os.RemoteException -> L3e
            Re.o4 r6 = r6.e()
            r6.M(r3, r2)
            return
        L76:
            Re.m0 r4 = r6.j()     // Catch: java.lang.Throwable -> L3c
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L3c
            r4.a(r0, r1)     // Catch: java.lang.Throwable -> L3c
            Re.o4 r6 = r6.e()
            r6.M(r3, r2)
            return
        L87:
            Re.o4 r6 = r6.e()
            r6.M(r3, r2)
            throw r0
    }
}
