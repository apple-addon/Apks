package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.billingclient.api.d f37752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p377s6.T f37754c;

    public k(p377s6.T r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f37753b = r0
            r1.f37754c = r2
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r8, android.content.Intent r9) {
            r7 = this;
            r8 = 5
            java.lang.String r0 = "ProxyBillingReceiver"
            if (r9 != 0) goto Lb
            int r7 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r0, r8)
            return
        Lb:
            java.lang.String r1 = r9.getAction()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = "Received intent action: "
            java.lang.String r1 = r2.concat(r1)
            com.google.android.gms.internal.play_billing.C.g(r0, r1)
            java.lang.String r1 = r9.getAction()
            java.lang.String r2 = "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION"
            boolean r1 = java.util.Objects.equals(r1, r2)
            java.lang.String r2 = "billingClientTransactionId"
            s6.T r3 = r7.f37754c
            r4 = 0
            if (r1 == 0) goto L6b
            java.lang.String r1 = "RESPONSE_CODE"
            boolean r6 = r9.hasExtra(r1)
            if (r6 != 0) goto L44
            android.util.Log.isLoggable(r0, r8)
            if (r3 == 0) goto Ldb
            long r7 = r9.getLongExtra(r2, r4)
            r9 = 0
            r3.f(r9, r7)
            return
        L44:
            com.android.billingclient.api.d$a r8 = com.android.billingclient.api.d.a()
            r0 = 0
            int r0 = r9.getIntExtra(r1, r0)
            r8.f37675a = r0
            java.lang.String r0 = "DEBUG_MESSAGE"
            java.lang.String r0 = r9.getStringExtra(r0)
            if (r0 != 0) goto L59
            java.lang.String r0 = ""
        L59:
            r8.f37677c = r0
            com.android.billingclient.api.d r8 = r8.a()
            r7.f37752a = r8
            if (r3 == 0) goto Ldb
            long r0 = r9.getLongExtra(r2, r4)
            r3.f(r8, r0)
            return
        L6b:
            java.lang.String r1 = r9.getAction()
            java.lang.String r6 = "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION"
            boolean r1 = java.util.Objects.equals(r1, r6)
            if (r1 == 0) goto Ldc
            r8 = 1
            r7.f37753b = r8
            if (r3 == 0) goto Ldb
            long r7 = r9.getLongExtra(r2, r4)
            com.google.android.gms.internal.play_billing.H2 r9 = com.google.android.gms.internal.play_billing.J2.t()     // Catch: java.lang.Throwable -> Ld6
            r9.e()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.p1 r0 = r9.f54127b     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.J2 r0 = (com.google.android.gms.internal.play_billing.J2) r0     // Catch: java.lang.Throwable -> Ld6
            r1 = 4
            com.google.android.gms.internal.play_billing.J2.y(r0, r1)     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.F2 r0 = com.google.android.gms.internal.play_billing.F2.zzf     // Catch: java.lang.Throwable -> Ld6
            r9.e()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.p1 r1 = r9.f54127b     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.J2 r1 = (com.google.android.gms.internal.play_billing.J2) r1     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.J2.u(r1, r0)     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.p1 r9 = r9.b()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.J2 r9 = (com.google.android.gms.internal.play_billing.J2) r9     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.W2 r0 = com.google.android.gms.internal.play_billing.X2.v()     // Catch: java.lang.Throwable -> Ld6
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 != 0) goto Lac
            com.google.android.gms.internal.play_billing.L2 r7 = r3.f75264b     // Catch: java.lang.Throwable -> Ld6
            goto Lbd
        Lac:
            com.google.android.gms.internal.play_billing.L2 r1 = r3.f75264b     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.l1 r1 = r1.l()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.K2 r1 = (com.google.android.gms.internal.play_billing.K2) r1     // Catch: java.lang.Throwable -> Ld6
            r1.i(r7)     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.p1 r7 = r1.b()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.L2 r7 = (com.google.android.gms.internal.play_billing.L2) r7     // Catch: java.lang.Throwable -> Ld6
        Lbd:
            r0.g(r7)     // Catch: java.lang.Throwable -> Ld6
            r0.e()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.p1 r7 = r0.f54127b     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.X2 r7 = (com.google.android.gms.internal.play_billing.X2) r7     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.X2.z(r7, r9)     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.p1 r7 = r0.b()     // Catch: java.lang.Throwable -> Ld6
            com.google.android.gms.internal.play_billing.X2 r7 = (com.google.android.gms.internal.play_billing.X2) r7     // Catch: java.lang.Throwable -> Ld6
            s6.U r8 = r3.f75265c     // Catch: java.lang.Throwable -> Ld6
            r8.a(r7)     // Catch: java.lang.Throwable -> Ld6
            return
        Ld6:
            java.lang.String r7 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r7)
        Ldb:
            return
        Ldc:
            java.lang.String r7 = r9.getAction()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.lang.String r9 = "Unexpected broadcast action: "
            r9.concat(r7)
            android.util.Log.isLoggable(r0, r8)
            return
    }
}
