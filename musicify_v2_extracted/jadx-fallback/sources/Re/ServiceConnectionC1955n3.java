package Re;

/* JADX INFO: renamed from: Re.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ServiceConnectionC1955n3 implements android.content.ServiceConnection, p283ne.AbstractC5527b.a, p283ne.AbstractC5527b.InterfaceC0779b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile boolean f18014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Re.C1922h0 f18015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f18016c;

    public ServiceConnectionC1955n3(Re.K2 r1) {
            r0 = this;
            r0.<init>()
            r0.f18016c = r1
            return
    }

    @Override // p283ne.AbstractC5527b.a
    public final void A(int r3) {
            r2 = this;
            java.lang.String r3 = "MeasurementServiceConnection.onConnectionSuspended"
            p283ne.C5538m.d(r3)
            Re.K2 r3 = r2.f18016c
            Re.m0 r0 = r3.j()
            java.lang.String r1 = "Service connection suspended"
            Re.o0 r0 = r0.f17997y
            r0.b(r1)
            Re.O0 r3 = r3.k()
            Re.q3 r0 = new Re.q3
            r0.<init>(r2)
            r3.r(r0)
            return
    }

    @Override // p283ne.AbstractC5527b.a
    public final void a(android.os.Bundle r4) {
            r3 = this;
            java.lang.String r4 = "MeasurementServiceConnection.onConnected"
            p283ne.C5538m.d(r4)
            monitor-enter(r3)
            Re.h0 r4 = r3.f18015b     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            p283ne.C5538m.h(r4)     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            Re.h0 r4 = r3.f18015b     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            android.os.IInterface r4 = r4.z()     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            Re.U r4 = (Re.U) r4     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            Re.K2 r0 = r3.f18016c     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            Re.O0 r0 = r0.k()     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            Re.T1 r1 = new Re.T1     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            r2 = 1
            r1.<init>(r3, r2, r4)     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            r0.r(r1)     // Catch: java.lang.Throwable -> L23 java.lang.Throwable -> L25
            goto L2b
        L23:
            r4 = move-exception
            goto L2d
        L25:
            r4 = 0
            r3.f18015b = r4     // Catch: java.lang.Throwable -> L23
            r4 = 0
            r3.f18014a = r4     // Catch: java.lang.Throwable -> L23
        L2b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L23
            return
        L2d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L23
            throw r4
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
            r3 = this;
            java.lang.String r4 = "MeasurementServiceConnection.onServiceConnected"
            p283ne.C5538m.d(r4)
            monitor-enter(r3)
            r4 = 0
            if (r5 != 0) goto L1d
            r3.f18014a = r4     // Catch: java.lang.Throwable -> L1a
            Re.K2 r4 = r3.f18016c     // Catch: java.lang.Throwable -> L1a
            Re.m0 r4 = r4.j()     // Catch: java.lang.Throwable -> L1a
            Re.o0 r4 = r4.f17991f     // Catch: java.lang.Throwable -> L1a
            java.lang.String r5 = "Service connected with null binder"
            r4.b(r5)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return
        L1a:
            r4 = move-exception
            goto L8b
        L1d:
            r0 = 0
            java.lang.String r1 = r5.getInterfaceDescriptor()     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            java.lang.String r2 = "com.google.android.gms.measurement.internal.IMeasurementService"
            boolean r2 = r2.equals(r1)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            if (r2 == 0) goto L4c
            java.lang.String r1 = "com.google.android.gms.measurement.internal.IMeasurementService"
            android.os.IInterface r1 = r5.queryLocalInterface(r1)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            boolean r2 = r1 instanceof Re.U     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            if (r2 == 0) goto L38
            Re.U r1 = (Re.U) r1     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
        L36:
            r0 = r1
            goto L3e
        L38:
            Re.W r1 = new Re.W     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            goto L36
        L3e:
            Re.K2 r5 = r3.f18016c     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            Re.m0 r5 = r5.j()     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            Re.o0 r5 = r5.f17987H     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            java.lang.String r1 = "Bound to IMeasurementService interface"
            r5.b(r1)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            goto L67
        L4c:
            Re.K2 r5 = r3.f18016c     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            Re.m0 r5 = r5.j()     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            java.lang.String r2 = "Got binder with a wrong descriptor"
            r5.a(r1, r2)     // Catch: java.lang.Throwable -> L1a android.os.RemoteException -> L5a
            goto L67
        L5a:
            Re.K2 r5 = r3.f18016c     // Catch: java.lang.Throwable -> L1a
            Re.m0 r5 = r5.j()     // Catch: java.lang.Throwable -> L1a
            Re.o0 r5 = r5.f17991f     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "Service connect failed to get IMeasurementService"
            r5.b(r1)     // Catch: java.lang.Throwable -> L1a
        L67:
            if (r0 != 0) goto L7b
            r3.f18014a = r4     // Catch: java.lang.Throwable -> L1a
            re.a r4 = p364re.a.b()     // Catch: java.lang.Throwable -> L1a java.lang.IllegalArgumentException -> L89
            Re.K2 r5 = r3.f18016c     // Catch: java.lang.Throwable -> L1a java.lang.IllegalArgumentException -> L89
            Re.R0 r0 = r5.f18141a     // Catch: java.lang.Throwable -> L1a java.lang.IllegalArgumentException -> L89
            android.content.Context r0 = r0.f17583a     // Catch: java.lang.Throwable -> L1a java.lang.IllegalArgumentException -> L89
            Re.n3 r5 = r5.f17446c     // Catch: java.lang.Throwable -> L1a java.lang.IllegalArgumentException -> L89
            r4.c(r0, r5)     // Catch: java.lang.Throwable -> L1a java.lang.IllegalArgumentException -> L89
            goto L89
        L7b:
            Re.K2 r4 = r3.f18016c     // Catch: java.lang.Throwable -> L1a
            Re.O0 r4 = r4.k()     // Catch: java.lang.Throwable -> L1a
            Re.m3 r5 = new Re.m3     // Catch: java.lang.Throwable -> L1a
            r5.<init>(r3, r0)     // Catch: java.lang.Throwable -> L1a
            r4.r(r5)     // Catch: java.lang.Throwable -> L1a
        L89:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return
        L8b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r4
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r4) {
            r3 = this;
            java.lang.String r0 = "MeasurementServiceConnection.onServiceDisconnected"
            p283ne.C5538m.d(r0)
            Re.K2 r0 = r3.f18016c
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Service disconnected"
            Re.o0 r1 = r1.f17997y
            r1.b(r2)
            Re.O0 r0 = r0.k()
            Re.o3 r1 = new Re.o3
            r1.<init>(r3, r4)
            r0.r(r1)
            return
    }

    @Override // p283ne.AbstractC5527b.InterfaceC0779b
    public final void s(p206je.C5155b r4) {
            r3 = this;
            java.lang.String r0 = "MeasurementServiceConnection.onConnectionFailed"
            p283ne.C5538m.d(r0)
            Re.K2 r0 = r3.f18016c
            Re.R0 r0 = r0.f18141a
            Re.m0 r0 = r0.f17600j
            r1 = 0
            if (r0 == 0) goto L13
            boolean r2 = r0.f18207b
            if (r2 == 0) goto L13
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 == 0) goto L1d
            Re.o0 r0 = r0.f17994j
            java.lang.String r2 = "Service connection failed"
            r0.a(r4, r2)
        L1d:
            monitor-enter(r3)
            r0 = 0
            r3.f18014a = r0     // Catch: java.lang.Throwable -> L33
            r3.f18015b = r1     // Catch: java.lang.Throwable -> L33
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            Re.K2 r0 = r3.f18016c
            Re.O0 r0 = r0.k()
            Re.p3 r1 = new Re.p3
            r1.<init>(r3, r4)
            r0.r(r1)
            return
        L33:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L33
            throw r4
    }
}
