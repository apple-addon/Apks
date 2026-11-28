package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K implements Re.n4, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f9928a;

    public K() {
            r1 = this;
            r1.<init>()
            K2.n0 r0 = K2.n0.f10063b
            Qj.y0 r0 = Qj.z0.a(r0)
            r1.f9928a = r0
            return
    }

    public /* synthetic */ K(java.lang.Object r1) {
            r0 = this;
            r0.f9928a = r1
            r0.<init>()
            return
    }

    public K2.k0 a() {
            r0 = this;
            java.lang.Object r0 = r0.f9928a
            Qj.y0 r0 = (Qj.y0) r0
            java.lang.Object r0 = r0.getValue()
            K2.k0 r0 = (K2.k0) r0
            return r0
    }

    public void b(K2.k0 r6) {
            r5 = this;
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.l.g(r6, r0)
        L5:
            java.lang.Object r0 = r5.f9928a
            Qj.y0 r0 = (Qj.y0) r0
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            K2.k0 r2 = (K2.k0) r2
            boolean r3 = r2 instanceof K2.a0
            if (r3 == 0) goto L16
            r3 = 1
            goto L1c
        L16:
            K2.n0 r3 = K2.n0.f10063b
            boolean r3 = kotlin.jvm.internal.l.c(r2, r3)
        L1c:
            if (r3 == 0) goto L1f
            goto L29
        L1f:
            boolean r3 = r2 instanceof K2.C1576d
            if (r3 == 0) goto L2b
            int r3 = r2.f10033a
            int r4 = r6.f10033a
            if (r4 <= r3) goto L2f
        L29:
            r2 = r6
            goto L2f
        L2b:
            boolean r3 = r2 instanceof K2.W
            if (r3 == 0) goto L36
        L2f:
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 == 0) goto L5
            return
        L36:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
    }

    @Override // p152h.b
    public void c(java.lang.Object r5) {
            r4 = this;
            h.a r5 = (p152h.a) r5
            java.lang.Object r4 = r4.f9928a
            com.android.billingclient.api.ProxyBillingActivityV2 r4 = (com.android.billingclient.api.ProxyBillingActivityV2) r4
            r4.getClass()
            android.content.Intent r0 = r5.f58946b
            java.lang.String r1 = "ProxyBillingActivityV2"
            com.android.billingclient.api.d r2 = com.google.android.gms.internal.play_billing.C.e(r1, r0)
            int r2 = r2.f37672a
            android.os.ResultReceiver r3 = r4.f37616c0
            if (r3 == 0) goto L22
            if (r0 != 0) goto L1b
            r0 = 0
            goto L1f
        L1b:
            android.os.Bundle r0 = r0.getExtras()
        L1f:
            r3.send(r2, r0)
        L22:
            r0 = -1
            int r5 = r5.f58945a
            if (r5 != r0) goto L29
            if (r2 == 0) goto L2d
        L29:
            r5 = 5
            android.util.Log.isLoggable(r1, r5)
        L2d:
            r4.finish()
            return
    }

    @Override // Re.n4
    public void p(java.lang.String r3, java.lang.String r4, android.os.Bundle r5) {
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            java.lang.Object r1 = r2.f9928a
            Re.c4 r1 = (Re.c4) r1
            if (r0 == 0) goto L1b
            Re.R0 r2 = r1.f17778x
            if (r2 == 0) goto L1a
            Re.m0 r2 = r2.f17600j
            Re.R0.h(r2)
            java.lang.String r3 = "AppId not known when logging event"
            Re.o0 r2 = r2.f17991f
            r2.a(r4, r3)
        L1a:
            return
        L1b:
            Re.O0 r0 = r1.k()
            Re.Y0 r1 = new Re.Y0
            r1.<init>(r2, r3, r4, r5)
            r0.r(r1)
            return
    }
}
