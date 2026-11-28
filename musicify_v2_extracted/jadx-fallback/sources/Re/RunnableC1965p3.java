package Re;

/* JADX INFO: renamed from: Re.p3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1965p3 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18058c;

    public RunnableC1965p3(Re.ServiceConnectionC1955n3 r2, p206je.C5155b r3) {
            r1 = this;
            r0 = 0
            r1.f18056a = r0
            r1.<init>()
            r1.f18057b = r3
            r1.f18058c = r2
            return
    }

    public /* synthetic */ RunnableC1965p3(java.util.concurrent.Future r2, java.lang.Runnable r3) {
            r1 = this;
            r0 = 1
            r1.f18056a = r0
            r1.<init>()
            r1.f18057b = r2
            r1.f18058c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            java.lang.Object r0 = r4.f18058c
            java.lang.Object r1 = r4.f18057b
            int r4 = r4.f18056a
            switch(r4) {
                case 0: goto L2b;
                default: goto L9;
            }
        L9:
            java.util.concurrent.Future r1 = (java.util.concurrent.Future) r1
            boolean r4 = r1.isDone()
            if (r4 != 0) goto L2a
            boolean r4 = r1.isCancelled()
            if (r4 != 0) goto L2a
            r4 = 1
            r1.cancel(r4)
            int r4 = com.google.android.gms.internal.play_billing.C.f53942a
            r4 = 5
            java.lang.String r1 = "BillingClient"
            android.util.Log.isLoggable(r1, r4)
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 == 0) goto L2a
            r0.run()
        L2a:
            return
        L2b:
            Re.n3 r0 = (Re.ServiceConnectionC1955n3) r0
            Re.K2 r4 = r0.f18016c
            r2 = 0
            r4.f17447d = r2
            Re.R0 r4 = r4.f18141a
            Re.j r4 = r4.f17595g
            Re.S<java.lang.Boolean> r3 = Re.I.f17391o1
            boolean r4 = r4.r(r2, r3)
            if (r4 == 0) goto L47
            je.b r1 = (p206je.C5155b) r1
            int r4 = r1.f61141b
            r1 = 7777(0x1e61, float:1.0898E-41)
            if (r4 != r1) goto L47
            goto L4c
        L47:
            Re.K2 r4 = r0.f18016c
            r4.z()
        L4c:
            return
    }
}
