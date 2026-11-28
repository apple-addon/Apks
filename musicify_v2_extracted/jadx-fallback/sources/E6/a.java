package E6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f3198a;

    public a() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f3198a = r0
            return
    }

    public N5.C1670v a(U5.r r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r1 = r1.f3198a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.remove(r2)
            N5.v r1 = (N5.C1670v) r1
            return r1
    }

    public java.util.List b(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "workSpecId"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f3198a
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r1 = r4.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3c
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            U5.r r3 = (U5.r) r3
            java.lang.String r3 = r3.f22155a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 == 0) goto L16
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r0.put(r3, r2)
            goto L16
        L3c:
            java.util.Set r5 = r0.keySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L46:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L56
            java.lang.Object r1 = r5.next()
            U5.r r1 = (U5.r) r1
            r4.remove(r1)
            goto L46
        L56:
            java.util.Collection r4 = r0.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.List r4 = p042bi.v.M0(r4)
            return r4
    }

    @Override // p152h.b
    public void c(java.lang.Object r5) {
            r4 = this;
            h.a r5 = (p152h.a) r5
            java.lang.Object r4 = r4.f3198a
            com.android.billingclient.api.ProxyBillingActivityV2 r4 = (com.android.billingclient.api.ProxyBillingActivityV2) r4
            r4.getClass()
            android.content.Intent r0 = r5.f58946b
            java.lang.String r1 = "ProxyBillingActivityV2"
            com.android.billingclient.api.d r2 = com.google.android.gms.internal.play_billing.C.e(r1, r0)
            int r2 = r2.f37672a
            android.os.ResultReceiver r3 = r4.f37621h0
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

    public N5.C1670v d(U5.r r2) {
            r1 = this;
            java.lang.Object r1 = r1.f3198a
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r2)
            if (r0 != 0) goto L12
            N5.v r0 = new N5.v
            r0.<init>(r2)
            r1.put(r2, r0)
        L12:
            N5.v r0 = (N5.C1670v) r0
            return r0
    }
}
