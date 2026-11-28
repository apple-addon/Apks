package O6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements P.b, Ve.g, Ve.InterfaceC2603f, Ve.InterfaceC2601d, p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f14777a;

    public /* synthetic */ a() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.CountDownLatch r0 = new java.util.concurrent.CountDownLatch
            r1 = 1
            r0.<init>(r1)
            r2.f14777a = r0
            return
    }

    public /* synthetic */ a(java.lang.Object r1) {
            r0 = this;
            r0.f14777a = r1
            r0.<init>()
            return
    }

    @Override // P.b
    public java.lang.Object a(O.i1.a r8, java.lang.Float r9, java.lang.Float r10, K.C1522a r11, P.h r12) {
            r7 = this;
            float r2 = r9.floatValue()
            float r9 = r10.floatValue()
            r10 = 0
            r0 = 28
            I.n r3 = Gj.p.b(r10, r9, r0)
            float r10 = java.lang.Math.abs(r2)
            float r9 = java.lang.Math.signum(r9)
            float r1 = r9 * r10
            java.lang.Object r7 = r7.f14777a
            r4 = r7
            I.l0 r4 = (I.C1250l0) r4
            r0 = r8
            r5 = r11
            r6 = r12
            java.lang.Object r7 = P.n.b(r0, r1, r2, r3, r4, r5, r6)
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            if (r7 != r8) goto L2a
            return r7
        L2a:
            P.a r7 = (P.a) r7
            return r7
    }

    public void b() {
            r5 = this;
            android.os.SystemClock.elapsedRealtime()
            java.lang.Object r0 = r5.f14777a
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L6e
            java.lang.Object r1 = r0.next()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r2 = r5.f14777a
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            java.lang.Object r2 = r2.get(r1)
            O6.b r2 = (O6.b) r2
            java.lang.ref.WeakReference<com.apple.android.medialibrary.results.l> r2 = r2.f14778a
            java.lang.Object r2 = r2.get()
            com.apple.android.medialibrary.results.l r2 = (com.apple.android.medialibrary.results.l) r2
            if (r2 == 0) goto L66
            r2.hashCode()
            boolean r1 = r2.f37829e
            if (r1 != 0) goto Lf
            java.util.HashMap<java.lang.Integer, Z6.f$a> r1 = r2.f37827c
            java.util.Set r1 = r1.keySet()
            java.util.Iterator r1 = r1.iterator()
        L40:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lf
            java.lang.Object r3 = r1.next()
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            java.util.HashMap<java.lang.Integer, Z6.f$a> r4 = r2.f37827c
            java.lang.Object r3 = r4.get(r3)
            Z6.f$a r3 = (Z6.f.a) r3
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getCanonicalName()
            if (r3 == 0) goto L40
            boolean r3 = r3.isEmpty()
            goto L40
        L66:
            java.lang.Object r2 = r5.f14777a
            java.util.concurrent.ConcurrentHashMap r2 = (java.util.concurrent.ConcurrentHashMap) r2
            r2.remove(r1)
            goto Lf
        L6e:
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r7) {
            r6 = this;
            h.a r7 = (p152h.a) r7
            java.lang.Object r6 = r6.f14777a
            com.android.billingclient.api.ProxyBillingActivityV2 r6 = (com.android.billingclient.api.ProxyBillingActivityV2) r6
            r6.getClass()
            android.content.Intent r0 = r7.f58946b
            if (r0 != 0) goto Lf
            r1 = 0
            goto L13
        Lf:
            android.os.Bundle r1 = r0.getExtras()
        L13:
            r2 = -1
            r3 = 5
            java.lang.String r4 = "ProxyBillingActivityV2"
            int r7 = r7.f58945a
            if (r7 == r2) goto L45
            if (r1 != 0) goto L22
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
        L22:
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r4, r3)
            com.google.android.gms.internal.play_billing.A2 r2 = com.google.android.gms.internal.play_billing.A2.zzbv
            int r2 = r2.a()
            java.lang.String r5 = "INTERNAL_LOG_ERROR_REASON"
            r1.putInt(r5, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "External offer flow finished with error resultCode: "
            r2.<init>(r5)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            java.lang.String r2 = "INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS"
            r1.putString(r2, r7)
        L45:
            com.android.billingclient.api.d r7 = com.google.android.gms.internal.play_billing.C.e(r4, r0)
            int r7 = r7.f37672a
            android.os.ResultReceiver r0 = r6.f37618e0
            if (r0 == 0) goto L53
            r0.send(r7, r1)
            goto L56
        L53:
            android.util.Log.isLoggable(r4, r3)
        L56:
            if (r7 == 0) goto L5b
            android.util.Log.isLoggable(r4, r3)
        L5b:
            r6.finish()
            return
    }

    @Override // Ve.InterfaceC2601d
    public void onCanceled() {
            r0 = this;
            java.lang.Object r0 = r0.f14777a
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r1) {
            r0 = this;
            java.lang.Object r0 = r0.f14777a
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f14777a
            java.util.concurrent.CountDownLatch r0 = (java.util.concurrent.CountDownLatch) r0
            r0.countDown()
            return
    }
}
