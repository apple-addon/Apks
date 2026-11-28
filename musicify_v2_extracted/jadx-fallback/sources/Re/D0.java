package Re;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f17218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Re.C0 f17219b;

    public D0(Re.C0 r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f17219b = r1
            r0.f17218a = r2
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r4, android.os.IBinder r5) {
            r3 = this;
            Re.C0 r4 = r3.f17219b
            if (r5 != 0) goto L13
            Re.R0 r3 = r4.f17206a
            Re.m0 r3 = r3.f17600j
            Re.R0.h(r3)
            java.lang.String r4 = "Install Referrer connection returned with null binder"
            Re.o0 r3 = r3.f17994j
            r3.b(r4)
            return
        L13:
            int r0 = com.google.android.gms.internal.measurement.W.f53626f     // Catch: java.lang.RuntimeException -> L38
            java.lang.String r0 = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService"
            android.os.IInterface r1 = r5.queryLocalInterface(r0)     // Catch: java.lang.RuntimeException -> L38
            boolean r2 = r1 instanceof com.google.android.gms.internal.measurement.X     // Catch: java.lang.RuntimeException -> L38
            if (r2 == 0) goto L22
            com.google.android.gms.internal.measurement.X r1 = (com.google.android.gms.internal.measurement.X) r1     // Catch: java.lang.RuntimeException -> L38
            goto L27
        L22:
            com.google.android.gms.internal.measurement.Z r1 = new com.google.android.gms.internal.measurement.Z     // Catch: java.lang.RuntimeException -> L38
            r1.<init>(r5, r0)     // Catch: java.lang.RuntimeException -> L38
        L27:
            if (r1 != 0) goto L3a
            Re.R0 r3 = r4.f17206a     // Catch: java.lang.RuntimeException -> L38
            Re.m0 r3 = r3.f17600j     // Catch: java.lang.RuntimeException -> L38
            Re.R0.h(r3)     // Catch: java.lang.RuntimeException -> L38
            Re.o0 r3 = r3.f17994j     // Catch: java.lang.RuntimeException -> L38
            java.lang.String r5 = "Install Referrer Service implementation was not found"
            r3.b(r5)     // Catch: java.lang.RuntimeException -> L38
            return
        L38:
            r3 = move-exception
            goto L58
        L3a:
            Re.R0 r5 = r4.f17206a     // Catch: java.lang.RuntimeException -> L38
            Re.m0 r5 = r5.f17600j     // Catch: java.lang.RuntimeException -> L38
            Re.R0.h(r5)     // Catch: java.lang.RuntimeException -> L38
            Re.o0 r5 = r5.f17987H     // Catch: java.lang.RuntimeException -> L38
            java.lang.String r0 = "Install Referrer Service connected"
            r5.b(r0)     // Catch: java.lang.RuntimeException -> L38
            Re.R0 r5 = r4.f17206a     // Catch: java.lang.RuntimeException -> L38
            Re.O0 r5 = r5.f17601k     // Catch: java.lang.RuntimeException -> L38
            Re.R0.h(r5)     // Catch: java.lang.RuntimeException -> L38
            Re.z r0 = new Re.z     // Catch: java.lang.RuntimeException -> L38
            r0.<init>(r3, r1, r3)     // Catch: java.lang.RuntimeException -> L38
            r5.r(r0)     // Catch: java.lang.RuntimeException -> L38
            return
        L58:
            Re.R0 r4 = r4.f17206a
            Re.m0 r4 = r4.f17600j
            Re.R0.h(r4)
            java.lang.String r5 = "Exception occurred while calling Install Referrer API"
            Re.o0 r4 = r4.f17994j
            r4.a(r3, r5)
            return
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(android.content.ComponentName r1) {
            r0 = this;
            Re.C0 r0 = r0.f17219b
            Re.R0 r0 = r0.f17206a
            Re.m0 r0 = r0.f17600j
            Re.R0.h(r0)
            java.lang.String r1 = "Install Referrer Service disconnected"
            Re.o0 r0 = r0.f17987H
            r0.b(r1)
            return
    }
}
