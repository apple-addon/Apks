package Re;

/* JADX INFO: renamed from: Re.l2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1944l2 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17975c;

    public RunnableC1944l2(Re.I1 r2, com.google.android.gms.internal.measurement.InterfaceC4665p0 r3) {
            r1 = this;
            r0 = 0
            r1.f17973a = r0
            r1.<init>()
            r1.f17974b = r3
            r1.f17975c = r2
            return
    }

    public /* synthetic */ RunnableC1944l2(p186ie.t r2, android.os.IBinder r3) {
            r1 = this;
            r0 = 1
            r1.f17973a = r0
            r1.<init>()
            r1.f17974b = r2
            r1.f17975c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            int r0 = r8.f17973a
            switch(r0) {
                case 0: goto L3e;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r8.f17974b
            ie.t r0 = (p186ie.t) r0
            java.lang.Object r8 = r8.f17975c
            android.os.IBinder r8 = (android.os.IBinder) r8
            monitor-enter(r0)
            if (r8 != 0) goto L19
            java.lang.String r8 = "Null service connection"
            r0.a(r8)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            goto L3b
        L17:
            r8 = move-exception
            goto L3c
        L19:
            ie.u r1 = new ie.u     // Catch: java.lang.Throwable -> L17 android.os.RemoteException -> L32
            r1.<init>(r8)     // Catch: java.lang.Throwable -> L17 android.os.RemoteException -> L32
            r0.f59825c = r1     // Catch: java.lang.Throwable -> L17 android.os.RemoteException -> L32
            r8 = 2
            r0.f59823a = r8     // Catch: java.lang.Throwable -> L17
            ie.z r8 = r0.f59828f     // Catch: java.lang.Throwable -> L17
            java.util.concurrent.ScheduledExecutorService r8 = r8.f59837b     // Catch: java.lang.Throwable -> L17
            ie.p r1 = new ie.p     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r1.<init>(r0, r2)     // Catch: java.lang.Throwable -> L17
            r8.execute(r1)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            goto L3b
        L32:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L17
            r0.a(r8)     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
        L3b:
            return
        L3c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r8
        L3e:
            java.lang.Object r0 = r8.f17975c
            Re.I1 r0 = (Re.I1) r0
            Re.B3 r1 = r0.l()
            Re.x0 r2 = r1.d()
            Re.y1 r2 = r2.s()
            Re.y1$a r3 = Re.C2007y1.a.zzb
            boolean r2 = r2.i(r3)
            r3 = 0
            if (r2 != 0) goto L64
            Re.m0 r1 = r1.j()
            java.lang.String r2 = "Analytics storage consent denied; will not get session id"
            Re.o0 r1 = r1.l
            r1.b(r2)
        L62:
            r1 = r3
            goto L98
        L64:
            Re.x0 r2 = r1.d()
            Re.R0 r4 = r1.f18141a
            se.a r4 = r4.f17572H
            r4.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            boolean r2 = r2.m(r4)
            if (r2 != 0) goto L62
            Re.x0 r2 = r1.d()
            Re.y0 r2 = r2.f18188T
            long r4 = r2.a()
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 != 0) goto L8a
            goto L62
        L8a:
            Re.x0 r1 = r1.d()
            Re.y0 r1 = r1.f18188T
            long r1 = r1.a()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
        L98:
            Re.R0 r0 = r0.f18141a
            java.lang.Object r8 = r8.f17974b
            com.google.android.gms.internal.measurement.p0 r8 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r8
            if (r1 == 0) goto Lad
            Re.o4 r0 = r0.f17602x
            Re.R0.g(r0)
            long r1 = r1.longValue()
            r0.G(r8, r1)
            goto Lbe
        Lad:
            r8.o(r3)     // Catch: android.os.RemoteException -> Lb1
            goto Lbe
        Lb1:
            r8 = move-exception
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            java.lang.String r1 = "getSessionId failed with exception"
            Re.o0 r0 = r0.f17991f
            r0.a(r8, r1)
        Lbe:
            return
    }
}
