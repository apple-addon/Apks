package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f17209c;

    public /* synthetic */ C1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f17207a = r2
            r0.f17208b = r3
            r0.f17209c = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            int r0 = r3.f17207a
            switch(r0) {
                case 0: goto L3e;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f17208b
            Re.k4 r0 = (Re.k4) r0
            java.lang.Object r3 = r3.f17209c
            Re.K2 r3 = (Re.K2) r3
            Re.U r1 = r3.f17447d
            if (r1 != 0) goto L1d
            Re.m0 r3 = r3.j()
            java.lang.String r0 = "Discarding data. Failed to send app launch"
            Re.o0 r3 = r3.f17991f
            r3.b(r0)
            goto L3d
        L1d:
            r1.Q(r0)     // Catch: android.os.RemoteException -> L31
            Re.R0 r2 = r3.f18141a     // Catch: android.os.RemoteException -> L31
            Re.e0 r2 = r2.p()     // Catch: android.os.RemoteException -> L31
            r2.s()     // Catch: android.os.RemoteException -> L31
            r2 = 0
            r3.q(r1, r2, r0)     // Catch: android.os.RemoteException -> L31
            r3.A()     // Catch: android.os.RemoteException -> L31
            goto L3d
        L31:
            r0 = move-exception
            Re.m0 r3 = r3.j()
            java.lang.String r1 = "Failed to send app launch to the service"
            Re.o0 r3 = r3.f17991f
            r3.a(r0, r1)
        L3d:
            return
        L3e:
            java.lang.Object r0 = r3.f17209c
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            Re.R0 r0 = r0.f54212f
            Re.K2 r0 = J3.C1344j.d(r0)
            r1 = 0
            Re.k4 r1 = r0.B(r1)
            Re.a3 r2 = new Re.a3
            java.lang.Object r3 = r3.f17208b
            com.google.android.gms.internal.measurement.p0 r3 = (com.google.android.gms.internal.measurement.InterfaceC4665p0) r3
            r2.<init>(r0, r1, r3)
            r0.t(r2)
            return
    }
}
