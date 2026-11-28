package Re;

/* JADX INFO: renamed from: Re.d3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1905d3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.k4 f17802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f17803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Re.F f17804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ android.os.Bundle f17805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Re.K2 f17806e;

    public RunnableC1905d3(Re.K2 r1, Re.k4 r2, boolean r3, Re.F r4, android.os.Bundle r5) {
            r0 = this;
            r0.<init>()
            r0.f17802a = r2
            r0.f17803b = r3
            r0.f17804c = r4
            r0.f17805d = r5
            r0.f17806e = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            Re.K2 r0 = r6.f17806e
            Re.U r1 = r0.f17447d
            java.lang.String r2 = "Failed to send default event parameters to service"
            if (r1 != 0) goto L12
            Re.m0 r6 = r0.j()
            Re.o0 r6 = r6.f17991f
            r6.b(r2)
            return
        L12:
            Re.R0 r3 = r0.f18141a
            Re.j r3 = r3.f17595g
            Re.S<java.lang.Boolean> r4 = Re.I.f17385m1
            r5 = 0
            boolean r3 = r3.r(r5, r4)
            Re.k4 r4 = r6.f17802a
            if (r3 == 0) goto L2c
            boolean r2 = r6.f17803b
            if (r2 == 0) goto L26
            goto L28
        L26:
            Re.F r5 = r6.f17804c
        L28:
            r0.q(r1, r5, r4)
            return
        L2c:
            android.os.Bundle r6 = r6.f17805d     // Catch: android.os.RemoteException -> L35
            r1.mo6C(r4, r6)     // Catch: android.os.RemoteException -> L35
            r0.A()     // Catch: android.os.RemoteException -> L35
            return
        L35:
            r6 = move-exception
            Re.m0 r0 = r0.j()
            Re.o0 r0 = r0.f17991f
            r0.a(r6, r2)
            return
    }
}
