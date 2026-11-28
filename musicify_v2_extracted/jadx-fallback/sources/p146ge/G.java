package p146ge;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f58735c;

    public /* synthetic */ G(com.android.billingclient.api.b r2, com.android.billingclient.api.d r3) {
            r1 = this;
            r0 = 1
            r1.f58733a = r0
            r1.<init>()
            r1.f58734b = r2
            r1.f58735c = r3
            return
    }

    public G(p146ge.I r2, p146ge.J r3, p146ge.C4994c r4) {
            r1 = this;
            r0 = 0
            r1.f58733a = r0
            r1.<init>()
            r1.f58734b = r3
            r1.f58735c = r4
            java.util.Objects.requireNonNull(r2)
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f58733a
            switch(r0) {
                case 0: goto L25;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f58734b
            com.android.billingclient.api.b r0 = (com.android.billingclient.api.b) r0
            java.lang.Object r5 = r5.f58735c
            com.android.billingclient.api.d r5 = (com.android.billingclient.api.d) r5
            s6.a0 r1 = r0.f37638f
            s6.n r1 = r1.f75277b
            if (r1 == 0) goto L1c
            s6.a0 r0 = r0.f37638f
            s6.n r0 = r0.f75277b
            r1 = 0
            r0.onPurchasesUpdated(r5, r1)
            goto L24
        L1c:
            int r5 = com.google.android.gms.internal.play_billing.C.f53942a
            r5 = 5
            java.lang.String r0 = "BillingClient"
            android.util.Log.isLoggable(r0, r5)
        L24:
            return
        L25:
            java.lang.Object r0 = r5.f58734b
            ge.J r0 = (p146ge.J) r0
            java.lang.Object r5 = r5.f58735c
            ge.c r5 = (p146ge.C4994c) r5
            java.lang.String r5 = r5.f58773a
            java.lang.String r1 = r0.f58751m0
            boolean r1 = p146ge.C4992a.d(r5, r1)
            r2 = 0
            if (r1 != 0) goto L3c
            r0.f58751m0 = r5
            r5 = 1
            goto L3d
        L3c:
            r5 = r2
        L3d:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            boolean r3 = r0.f58753o0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3}
            java.lang.String r3 = "hasChanged=%b, mFirstApplicationStatusUpdate=%b"
            ge.b r4 = p146ge.J.f58742y0
            r4.a(r3, r1)
            ce.W r1 = r0.f58746h0
            if (r1 == 0) goto L5f
            if (r5 != 0) goto L5c
            boolean r5 = r0.f58753o0
            if (r5 == 0) goto L5f
        L5c:
            r1.onApplicationStatusChanged()
        L5f:
            r0.f58753o0 = r2
            return
    }
}
