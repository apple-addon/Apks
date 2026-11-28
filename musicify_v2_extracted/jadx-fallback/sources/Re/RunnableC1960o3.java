package Re;

/* JADX INFO: renamed from: Re.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1960o3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18041c;

    public RunnableC1960o3(Re.ServiceConnectionC1955n3 r2, android.content.ComponentName r3) {
            r1 = this;
            r0 = 0
            r1.f18039a = r0
            r1.<init>()
            r1.f18040b = r3
            r1.f18041c = r2
            return
    }

    public /* synthetic */ RunnableC1960o3(com.android.billingclient.api.b r2, p377s6.InterfaceC6262f r3) {
            r1 = this;
            r0 = 1
            r1.f18039a = r0
            r1.<init>()
            r1.f18040b = r2
            r1.f18041c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f18039a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzx
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37738k
            r2 = 13
            java.lang.Object r3 = r4.f18040b
            com.android.billingclient.api.b r3 = (com.android.billingclient.api.b) r3
            r3.u(r2, r1, r0)
            r0 = 0
            java.lang.Object r4 = r4.f18041c
            s6.f r4 = (p377s6.InterfaceC6262f) r4
            r4.onBillingConfigResponse(r1, r0)
            return
        L1b:
            java.lang.Object r0 = r4.f18041c
            Re.n3 r0 = (Re.ServiceConnectionC1955n3) r0
            Re.K2 r0 = r0.f18016c
            r0.g()
            Re.U r1 = r0.f17447d
            if (r1 == 0) goto L40
            r1 = 0
            r0.f17447d = r1
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Disconnected from device MeasurementService"
            Re.o0 r1 = r1.f17987H
            java.lang.Object r4 = r4.f18040b
            android.content.ComponentName r4 = (android.content.ComponentName) r4
            r1.a(r4, r2)
            r0.g()
            r0.u()
        L40:
            return
    }
}
