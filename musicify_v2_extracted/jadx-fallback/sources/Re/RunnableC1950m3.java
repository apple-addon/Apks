package Re;

/* JADX INFO: renamed from: Re.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1950m3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18007c;

    public RunnableC1950m3(Re.ServiceConnectionC1955n3 r2, Re.U r3) {
            r1 = this;
            r0 = 0
            r1.f18005a = r0
            r1.<init>()
            r1.f18006b = r3
            r1.f18007c = r2
            return
    }

    public /* synthetic */ RunnableC1950m3(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f18005a = r2
            r0.f18006b = r1
            r0.f18007c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f18005a
            switch(r0) {
                case 0: goto L25;
                case 1: goto L19;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzx
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37738k
            r2 = 3
            java.lang.Object r3 = r4.f18006b
            com.android.billingclient.api.b r3 = (com.android.billingclient.api.b) r3
            r3.u(r2, r1, r0)
            java.lang.Object r4 = r4.f18007c
            s6.c r4 = (p377s6.InterfaceC6259c) r4
            r4.onAcknowledgePurchaseResponse(r1)
            return
        L19:
            java.lang.Object r0 = r4.f18006b
            androidx.lifecycle.u r0 = (androidx.lifecycle.AbstractC2922u) r0
            java.lang.Object r4 = r4.f18007c
            androidx.lifecycle.j0 r4 = (androidx.lifecycle.j0) r4
            r0.d(r4)
            return
        L25:
            java.lang.Object r0 = r4.f18007c
            Re.n3 r0 = (Re.ServiceConnectionC1955n3) r0
            monitor-enter(r0)
            java.lang.Object r1 = r4.f18007c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            r2 = 0
            r1.f18014a = r2     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r4.f18007c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            Re.K2 r1 = r1.f18016c     // Catch: java.lang.Throwable -> L64
            boolean r1 = r1.w()     // Catch: java.lang.Throwable -> L64
            if (r1 != 0) goto L66
            java.lang.Object r1 = r4.f18007c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            Re.K2 r1 = r1.f18016c     // Catch: java.lang.Throwable -> L64
            Re.m0 r1 = r1.j()     // Catch: java.lang.Throwable -> L64
            Re.o0 r1 = r1.f17987H     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = "Connected to service"
            r1.b(r2)     // Catch: java.lang.Throwable -> L64
            java.lang.Object r1 = r4.f18007c     // Catch: java.lang.Throwable -> L64
            Re.n3 r1 = (Re.ServiceConnectionC1955n3) r1     // Catch: java.lang.Throwable -> L64
            Re.K2 r1 = r1.f18016c     // Catch: java.lang.Throwable -> L64
            java.lang.Object r4 = r4.f18006b     // Catch: java.lang.Throwable -> L64
            Re.U r4 = (Re.U) r4     // Catch: java.lang.Throwable -> L64
            r1.g()     // Catch: java.lang.Throwable -> L64
            r1.f17447d = r4     // Catch: java.lang.Throwable -> L64
            r1.A()     // Catch: java.lang.Throwable -> L64
            r1.z()     // Catch: java.lang.Throwable -> L64
            goto L66
        L64:
            r4 = move-exception
            goto L68
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            return
        L68:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L64
            throw r4
    }
}
