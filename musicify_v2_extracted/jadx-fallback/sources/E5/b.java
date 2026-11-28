package E5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p152h.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f3194a;

    public b(int r1) {
            r0 = this;
            switch(r1) {
                case 5: goto Le;
                default: goto L3;
            }
        L3:
            r0.<init>()
            Ve.F r1 = new Ve.F
            r1.<init>()
            r0.f3194a = r1
            return
        Le:
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3194a = r1
            return
    }

    public /* synthetic */ b(java.lang.Object r1) {
            r0 = this;
            r0.f3194a = r1
            r0.<init>()
            return
    }

    public void a(V0.W r2) {
            r1 = this;
            java.lang.Object r1 = r1.f3194a
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r2)
        L7:
            int r2 = r1.size()
            r0 = 3
            if (r2 <= r0) goto L13
            r2 = 0
            r1.remove(r2)
            goto L7
        L13:
            return
    }

    @Override // p152h.b
    public void c(java.lang.Object r7) {
            r6 = this;
            h.a r7 = (p152h.a) r7
            java.lang.Object r6 = r6.f3194a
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
            java.lang.String r5 = "Launch external link flow finished with error resultCode: "
            r2.<init>(r5)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            java.lang.String r2 = "INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS"
            r1.putString(r2, r7)
        L45:
            com.android.billingclient.api.d r7 = com.google.android.gms.internal.play_billing.C.e(r4, r0)
            int r7 = r7.f37672a
            android.os.ResultReceiver r0 = r6.f37619f0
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
}
