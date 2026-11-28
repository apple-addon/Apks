package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@com.google.android.apps.common.proguard.UsedByReflection("PlatformActivityProxy")
public class ProxyBillingActivity extends android.app.Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.os.ResultReceiver f37602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f37606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37607f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.android.billingclient.api.k f37608g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p377s6.T f37609h;

    public ProxyBillingActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.gms.internal.play_billing.A2 a(int r0, android.content.Intent r1) {
            if (r1 != 0) goto L1c
            r1 = -1
            if (r0 == r1) goto L19
            if (r0 == 0) goto L16
            r1 = 3
            if (r0 == r1) goto L13
            r1 = 4
            if (r0 == r1) goto L10
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzbm
            return r0
        L10:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzbl
            return r0
        L13:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzbk
            return r0
        L16:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzbj
            return r0
        L19:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzbi
            return r0
        L1c:
            android.os.Bundle r1 = r1.getExtras()
            if (r1 != 0) goto L25
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzv
            return r0
        L25:
            r1 = 5
            if (r0 != r1) goto L2b
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzbI
            return r0
        L2b:
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zza
            return r0
    }

    public final android.content.Intent b(com.google.android.gms.internal.play_billing.A2 r8, long r9, boolean r11) {
            r7 = this;
            android.content.Intent r0 = r7.c()
            java.lang.String r1 = "FAILURE_LOGGING_PAYLOAD"
            r2 = 0
            r3 = 2
            java.lang.String r4 = "DEBUG_MESSAGE"
            java.lang.String r5 = "RESPONSE_CODE"
            if (r11 == 0) goto L4e
            com.android.billingclient.api.k r11 = r7.f37608g
            if (r11 == 0) goto L21
            com.android.billingclient.api.d r6 = r11.f37752a
            if (r6 == 0) goto L21
            int r8 = r6.f37672a
            r0.putExtra(r5, r8)
            java.lang.String r8 = r6.f37674c
            r0.putExtra(r4, r8)
            goto L72
        L21:
            if (r11 == 0) goto L4e
            boolean r11 = r11.f37753b
            if (r11 != 0) goto L4e
            r8 = 3
            r0.putExtra(r5, r8)
            java.lang.String r11 = "Play Store is blocked."
            r0.putExtra(r4, r11)
            com.android.billingclient.api.d$a r4 = com.android.billingclient.api.d.a()
            r4.f37675a = r8
            r4.f37677c = r11
            com.android.billingclient.api.d r8 = r4.a()
            com.google.android.gms.internal.play_billing.A2 r11 = com.google.android.gms.internal.play_billing.A2.zzbL
            int r4 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.F2 r4 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r8 = p377s6.O.b(r11, r3, r8, r2, r4)
            byte[] r8 = r8.b()
            r0.putExtra(r1, r8)
            goto L72
        L4e:
            r11 = 6
            r0.putExtra(r5, r11)
            java.lang.String r5 = "An internal error occurred."
            r0.putExtra(r4, r5)
            com.android.billingclient.api.d$a r4 = com.android.billingclient.api.d.a()
            r4.f37675a = r11
            r4.f37677c = r5
            com.android.billingclient.api.d r11 = r4.a()
            int r4 = p377s6.O.f75262a
            com.google.android.gms.internal.play_billing.F2 r4 = com.google.android.gms.internal.play_billing.F2.zza
            com.google.android.gms.internal.play_billing.u2 r8 = p377s6.O.b(r8, r3, r11, r2, r4)
            byte[] r8 = r8.b()
            r0.putExtra(r1, r8)
        L72:
            java.lang.String r8 = "INTENT_SOURCE"
            java.lang.String r11 = "LAUNCH_BILLING_FLOW"
            r0.putExtra(r8, r11)
            java.lang.String r8 = "billingClientTransactionId"
            r0.putExtra(r8, r9)
            boolean r7 = r7.f37607f
            java.lang.String r8 = "wasServiceAutoReconnected"
            r0.putExtra(r8, r7)
            return r0
    }

    public final android.content.Intent c() {
            r2 = this;
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"
            r0.<init>(r1)
            android.content.Context r2 = r2.getApplicationContext()
            java.lang.String r2 = r2.getPackageName()
            r0.setPackage(r2)
            return r0
    }

    @Override // android.app.Activity
    public final void onActivityResult(int r10, int r11, android.content.Intent r12) {
            r9 = this;
            super.onActivityResult(r10, r11, r12)
            r0 = 100
            r1 = 110(0x6e, float:1.54E-43)
            r2 = 0
            r3 = 5
            r4 = 1
            r5 = 0
            java.lang.String r6 = "ProxyBillingActivity"
            if (r10 == r0) goto L4d
            if (r10 != r1) goto L17
            if (r12 != 0) goto L15
        L13:
            r0 = r5
            goto L50
        L15:
            r0 = r4
            goto L50
        L17:
            r11 = 101(0x65, float:1.42E-43)
            if (r10 != r11) goto L46
            int r10 = com.google.android.gms.internal.play_billing.C.f53942a
            if (r12 != 0) goto L25
            android.util.Log.isLoggable(r6, r3)
            r12 = r2
        L23:
            r10 = r5
            goto L35
        L25:
            android.os.Bundle r10 = r12.getExtras()
            if (r10 != 0) goto L2f
            android.util.Log.isLoggable(r6, r3)
            goto L23
        L2f:
            java.lang.String r11 = "IN_APP_MESSAGE_RESPONSE_CODE"
            int r10 = r10.getInt(r11, r5)
        L35:
            android.os.ResultReceiver r11 = r9.f37602a
            if (r11 == 0) goto Ldb
            if (r12 != 0) goto L3d
            r12 = r2
            goto L41
        L3d:
            android.os.Bundle r12 = r12.getExtras()
        L41:
            r11.send(r10, r12)
            goto Ldb
        L46:
            int r10 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r6, r3)
            goto Ldb
        L4d:
            if (r12 != 0) goto L15
            goto L13
        L50:
            com.android.billingclient.api.d r7 = com.google.android.gms.internal.play_billing.C.e(r6, r12)
            int r7 = r7.f37672a
            r8 = -1
            if (r11 != r8) goto L5c
            if (r7 == 0) goto L60
            r11 = r8
        L5c:
            android.util.Log.isLoggable(r6, r3)
            r8 = r11
        L60:
            if (r4 == r0) goto L66
            android.util.Log.isLoggable(r6, r3)
            goto L6f
        L66:
            android.os.Bundle r11 = r12.getExtras()
            if (r11 != 0) goto L6f
            android.util.Log.isLoggable(r6, r3)
        L6f:
            com.google.android.gms.internal.play_billing.A2 r11 = a(r8, r12)
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zza
            boolean r11 = r11.equals(r0)
            if (r11 != 0) goto L8b
            com.google.android.gms.internal.play_billing.A2 r11 = a(r8, r12)
            long r6 = r9.f37606e
            if (r12 != 0) goto L85
            r12 = r4
            goto L86
        L85:
            r12 = r5
        L86:
            android.content.Intent r11 = r9.b(r11, r6, r12)
            goto Ld1
        L8b:
            android.os.Bundle r11 = r12.getExtras()
            java.lang.String r0 = "ALTERNATIVE_BILLING_USER_CHOICE_DATA"
            java.lang.String r11 = r11.getString(r0)
            java.lang.String r3 = "LAUNCH_BILLING_FLOW"
            java.lang.String r6 = "INTENT_SOURCE"
            if (r11 == 0) goto Lb5
            android.content.Intent r12 = new android.content.Intent
            java.lang.String r7 = "com.android.vending.billing.ALTERNATIVE_BILLING"
            r12.<init>(r7)
            android.content.Context r7 = r9.getApplicationContext()
            java.lang.String r7 = r7.getPackageName()
            r12.setPackage(r7)
            r12.putExtra(r0, r11)
            r12.putExtra(r6, r3)
            r11 = r12
            goto Lc3
        Lb5:
            android.content.Intent r11 = r9.c()
            android.os.Bundle r12 = r12.getExtras()
            r11.putExtras(r12)
            r11.putExtra(r6, r3)
        Lc3:
            long r6 = r9.f37606e
            java.lang.String r12 = "billingClientTransactionId"
            r11.putExtra(r12, r6)
            boolean r12 = r9.f37607f
            java.lang.String r0 = "wasServiceAutoReconnected"
            r11.putExtra(r0, r12)
        Ld1:
            if (r10 != r1) goto Ld8
            java.lang.String r10 = "IS_FIRST_PARTY_PURCHASE"
            r11.putExtra(r10, r4)
        Ld8:
            r9.sendBroadcast(r11)
        Ldb:
            r9.f37603b = r5
            com.android.billingclient.api.k r10 = r9.f37608g
            if (r10 == 0) goto Le3
            r10.f37752a = r2
        Le3:
            r9.finish()
            return
    }

    @Override // android.app.Activity
    public final void onCreate(android.os.Bundle r13) {
            r12 = this;
            super.onCreate(r13)
            r1 = 0
            if (r13 != 0) goto L19
            android.content.Intent r0 = r12.getIntent()
            if (r0 != 0) goto Le
            r0 = r1
            goto L1f
        Le:
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r2 = "IN_APP_MESSAGE_INTENT"
            boolean r0 = r0.hasExtra(r2)
            goto L1f
        L19:
            java.lang.String r0 = "in_app_message_result_receiver"
            boolean r0 = r13.containsKey(r0)
        L1f:
            r2 = 0
            r3 = 1
            if (r0 != 0) goto Lcc
            android.content.pm.PackageManager r0 = r12.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L32
            java.lang.String r4 = r12.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L32
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r4, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L32
            int r0 = r0.versionCode     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L32
            goto L38
        L32:
            java.lang.String r0 = "ProxyBillingActivity"
            com.google.android.gms.internal.play_billing.C.h(r0)
            r0 = -1
        L38:
            s6.T r4 = r12.f37609h
            if (r4 != 0) goto L66
            android.content.Context r4 = r12.getApplicationContext()
            com.google.android.gms.internal.play_billing.K2 r5 = com.google.android.gms.internal.play_billing.L2.D()
            java.lang.String r6 = r12.getPackageName()
            r5.l(r6)
            r5.n()
            r5.h(r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r5.g(r0)
            r5.j()
            com.google.android.gms.internal.play_billing.p1 r0 = r5.b()
            com.google.android.gms.internal.play_billing.L2 r0 = (com.google.android.gms.internal.play_billing.L2) r0
            s6.T r5 = new s6.T
            r5.<init>(r4, r0)
            r12.f37609h = r5
        L66:
            monitor-enter(r12)
            r4 = 2
            com.android.billingclient.api.k r0 = new com.android.billingclient.api.k     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            s6.T r5 = r12.f37609h     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            r12.f37608g = r0     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            android.content.IntentFilter r0 = new android.content.IntentFilter     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            java.lang.String r5 = "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION"
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            java.lang.String r5 = "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION"
            r0.addAction(r5)     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            com.android.billingclient.api.k r5 = r12.f37608g     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            java.lang.String r6 = "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST"
            p235l2.a.c(r12, r5, r0, r6, r4)     // Catch: java.lang.Throwable -> L86 java.lang.Throwable -> L89
            monitor-exit(r12)
            goto Lcc
        L86:
            r0 = move-exception
            r13 = r0
            goto Lca
        L89:
            r0 = move-exception
            r12.f37608g = r2     // Catch: java.lang.Throwable -> L86
            boolean r0 = r0 instanceof java.lang.NoSuchMethodError     // Catch: java.lang.Throwable -> L86
            if (r0 == 0) goto Laa
            s6.T r0 = r12.f37609h     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.b3 r5 = com.google.android.gms.internal.play_billing.d3.t()     // Catch: java.lang.Throwable -> L86
            r5.e()     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.p1 r6 = r5.f54127b     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.d3 r6 = (com.google.android.gms.internal.play_billing.d3) r6     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.d3.u(r6, r4)     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.p1 r4 = r5.b()     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.d3 r4 = (com.google.android.gms.internal.play_billing.d3) r4     // Catch: java.lang.Throwable -> L86
            r0.g(r4)     // Catch: java.lang.Throwable -> L86
            goto Lc3
        Laa:
            s6.T r0 = r12.f37609h     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.b3 r4 = com.google.android.gms.internal.play_billing.d3.t()     // Catch: java.lang.Throwable -> L86
            r4.e()     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.d3 r5 = (com.google.android.gms.internal.play_billing.d3) r5     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.d3.u(r5, r3)     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.p1 r4 = r4.b()     // Catch: java.lang.Throwable -> L86
            com.google.android.gms.internal.play_billing.d3 r4 = (com.google.android.gms.internal.play_billing.d3) r4     // Catch: java.lang.Throwable -> L86
            r0.g(r4)     // Catch: java.lang.Throwable -> L86
        Lc3:
            java.lang.String r0 = "ProxyBillingActivity"
            com.google.android.gms.internal.play_billing.C.h(r0)     // Catch: java.lang.Throwable -> L86
            monitor-exit(r12)
            goto Lcc
        Lca:
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L86
            throw r13
        Lcc:
            r0 = 100
            if (r13 != 0) goto L1d3
            java.lang.String r13 = "ProxyBillingActivity"
            java.lang.String r4 = "Launching Play Store billing flow"
            com.google.android.gms.internal.play_billing.C.g(r13, r4)
            r12.f37605d = r0
            android.content.Intent r13 = r12.getIntent()
            java.lang.String r0 = "BUY_INTENT"
            boolean r13 = r13.hasExtra(r0)
            if (r13 == 0) goto L110
            android.content.Intent r13 = r12.getIntent()
            java.lang.String r0 = "BUY_INTENT"
            android.os.Parcelable r13 = r13.getParcelableExtra(r0)
            android.app.PendingIntent r13 = (android.app.PendingIntent) r13
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "IS_FLOW_FROM_FIRST_PARTY_CLIENT"
            boolean r0 = r0.hasExtra(r4)
            if (r0 == 0) goto L13c
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "IS_FLOW_FROM_FIRST_PARTY_CLIENT"
            boolean r0 = r0.getBooleanExtra(r4, r1)
            if (r0 == 0) goto L13c
            r12.f37604c = r3
            r0 = 110(0x6e, float:1.54E-43)
            r12.f37605d = r0
            goto L13c
        L110:
            android.content.Intent r13 = r12.getIntent()
            java.lang.String r0 = "IN_APP_MESSAGE_INTENT"
            boolean r13 = r13.hasExtra(r0)
            if (r13 == 0) goto L13b
            android.content.Intent r13 = r12.getIntent()
            java.lang.String r0 = "IN_APP_MESSAGE_INTENT"
            android.os.Parcelable r13 = r13.getParcelableExtra(r0)
            android.app.PendingIntent r13 = (android.app.PendingIntent) r13
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "in_app_message_result_receiver"
            android.os.Parcelable r0 = r0.getParcelableExtra(r4)
            android.os.ResultReceiver r0 = (android.os.ResultReceiver) r0
            r12.f37602a = r0
            r0 = 101(0x65, float:1.42E-43)
            r12.f37605d = r0
            goto L13c
        L13b:
            r13 = r2
        L13c:
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "billingClientTransactionId"
            boolean r0 = r0.hasExtra(r4)
            if (r0 == 0) goto L156
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "billingClientTransactionId"
            r5 = 0
            long r4 = r0.getLongExtra(r4, r5)
            r12.f37606e = r4
        L156:
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "wasServiceAutoReconnected"
            boolean r0 = r0.hasExtra(r4)
            if (r0 == 0) goto L16e
            android.content.Intent r0 = r12.getIntent()
            java.lang.String r4 = "wasServiceAutoReconnected"
            boolean r0 = r0.getBooleanExtra(r4, r1)
            r12.f37607f = r0
        L16e:
            r12.f37603b = r3     // Catch: android.content.IntentSender.SendIntentException -> L184
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: android.content.IntentSender.SendIntentException -> L184
            r4 = 36
            if (r0 < r4) goto L186
            android.app.ActivityOptions r0 = android.app.ActivityOptions.makeBasic()     // Catch: android.content.IntentSender.SendIntentException -> L184
            android.app.ActivityOptions r0 = p233l0.X.a(r0)     // Catch: android.content.IntentSender.SendIntentException -> L184
            android.os.Bundle r0 = r0.toBundle()     // Catch: android.content.IntentSender.SendIntentException -> L184
        L182:
            r11 = r0
            goto L198
        L184:
            r4 = r12
            goto L1ac
        L186:
            r4 = 34
            if (r0 < r4) goto L197
            android.app.ActivityOptions r0 = android.app.ActivityOptions.makeBasic()     // Catch: android.content.IntentSender.SendIntentException -> L184
            android.app.ActivityOptions r0 = p132g0.w.a(r0)     // Catch: android.content.IntentSender.SendIntentException -> L184
            android.os.Bundle r0 = r0.toBundle()     // Catch: android.content.IntentSender.SendIntentException -> L184
            goto L182
        L197:
            r11 = r2
        L198:
            android.content.IntentSender r5 = r13.getIntentSender()     // Catch: android.content.IntentSender.SendIntentException -> L184
            int r6 = r12.f37605d     // Catch: android.content.IntentSender.SendIntentException -> L184
            android.content.Intent r7 = new android.content.Intent     // Catch: android.content.IntentSender.SendIntentException -> L184
            r7.<init>()     // Catch: android.content.IntentSender.SendIntentException -> L184
            r10 = 0
            r8 = 0
            r9 = 0
            r4 = r12
            r4.startIntentSenderForResult(r5, r6, r7, r8, r9, r10, r11)     // Catch: android.content.IntentSender.SendIntentException -> L1ac
            goto L225
        L1ac:
            java.lang.String r12 = "ProxyBillingActivity"
            com.google.android.gms.internal.play_billing.C.h(r12)
            android.os.ResultReceiver r12 = r4.f37602a
            if (r12 == 0) goto L1b9
            r12.send(r1, r2)
            goto L1cd
        L1b9:
            com.google.android.gms.internal.play_billing.A2 r12 = com.google.android.gms.internal.play_billing.A2.zzbG
            long r5 = r4.f37606e
            android.content.Intent r12 = r4.b(r12, r5, r1)
            boolean r13 = r4.f37604c
            if (r13 == 0) goto L1ca
            java.lang.String r13 = "IS_FIRST_PARTY_PURCHASE"
            r12.putExtra(r13, r3)
        L1ca:
            r4.sendBroadcast(r12)
        L1cd:
            r4.f37603b = r1
            r4.finish()
            return
        L1d3:
            r4 = r12
            java.lang.String r12 = "ProxyBillingActivity"
            java.lang.String r2 = "Launching Play Store billing flow from savedInstanceState"
            com.google.android.gms.internal.play_billing.C.g(r12, r2)
            java.lang.String r12 = "send_cancelled_broadcast_if_finished"
            boolean r12 = r13.getBoolean(r12, r1)
            r4.f37603b = r12
            java.lang.String r12 = "in_app_message_result_receiver"
            boolean r12 = r13.containsKey(r12)
            if (r12 == 0) goto L1f5
            java.lang.String r12 = "in_app_message_result_receiver"
            android.os.Parcelable r12 = r13.getParcelable(r12)
            android.os.ResultReceiver r12 = (android.os.ResultReceiver) r12
            r4.f37602a = r12
        L1f5:
            java.lang.String r12 = "IS_FLOW_FROM_FIRST_PARTY_CLIENT"
            boolean r12 = r13.getBoolean(r12, r1)
            r4.f37604c = r12
            java.lang.String r12 = "activity_code"
            int r12 = r13.getInt(r12, r0)
            r4.f37605d = r12
            java.lang.String r12 = "billingClientTransactionId"
            boolean r12 = r13.containsKey(r12)
            if (r12 == 0) goto L215
            java.lang.String r12 = "billingClientTransactionId"
            long r0 = r13.getLong(r12)
            r4.f37606e = r0
        L215:
            java.lang.String r12 = "wasServiceAutoReconnected"
            boolean r12 = r13.containsKey(r12)
            if (r12 == 0) goto L225
            java.lang.String r12 = "wasServiceAutoReconnected"
            boolean r12 = r13.getBoolean(r12)
            r4.f37607f = r12
        L225:
            return
    }

    @Override // android.app.Activity
    public final void onDestroy() {
            r6 = this;
            super.onDestroy()
            com.android.billingclient.api.k r0 = r6.f37608g
            if (r0 == 0) goto L13
            com.android.billingclient.api.d r1 = r0.f37752a
            r6.unregisterReceiver(r0)     // Catch: java.lang.RuntimeException -> Ld
            goto L14
        Ld:
            java.lang.String r0 = "ProxyBillingActivity"
            com.google.android.gms.internal.play_billing.C.h(r0)
            goto L14
        L13:
            r1 = 0
        L14:
            boolean r0 = r6.isFinishing()
            if (r0 != 0) goto L1b
            goto L61
        L1b:
            boolean r0 = r6.f37603b
            if (r0 == 0) goto L61
            android.content.Intent r0 = r6.c()
            r2 = 1
            java.lang.String r3 = "DEBUG_MESSAGE"
            java.lang.String r4 = "RESPONSE_CODE"
            if (r1 == 0) goto L35
            int r5 = r1.f37672a
            r0.putExtra(r4, r5)
            java.lang.String r1 = r1.f37674c
            r0.putExtra(r3, r1)
            goto L3d
        L35:
            r0.putExtra(r4, r2)
            java.lang.String r1 = "Billing dialog closed."
            r0.putExtra(r3, r1)
        L3d:
            boolean r1 = r6.f37604c
            if (r1 == 0) goto L46
            java.lang.String r1 = "IS_FIRST_PARTY_PURCHASE"
            r0.putExtra(r1, r2)
        L46:
            int r1 = r6.f37605d
            r2 = 110(0x6e, float:1.54E-43)
            if (r1 == r2) goto L50
            r2 = 100
            if (r1 != r2) goto L5e
        L50:
            java.lang.String r1 = "INTENT_SOURCE"
            java.lang.String r2 = "LAUNCH_BILLING_FLOW"
            r0.putExtra(r1, r2)
            long r1 = r6.f37606e
            java.lang.String r3 = "billingClientTransactionId"
            r0.putExtra(r3, r1)
        L5e:
            r6.sendBroadcast(r0)
        L61:
            return
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r4) {
            r3 = this;
            super.onSaveInstanceState(r4)
            android.os.ResultReceiver r0 = r3.f37602a
            if (r0 == 0) goto Lc
            java.lang.String r1 = "in_app_message_result_receiver"
            r4.putParcelable(r1, r0)
        Lc:
            boolean r0 = r3.f37603b
            java.lang.String r1 = "send_cancelled_broadcast_if_finished"
            r4.putBoolean(r1, r0)
            boolean r0 = r3.f37604c
            java.lang.String r1 = "IS_FLOW_FROM_FIRST_PARTY_CLIENT"
            r4.putBoolean(r1, r0)
            int r0 = r3.f37605d
            java.lang.String r1 = "activity_code"
            r4.putInt(r1, r0)
            long r0 = r3.f37606e
            java.lang.String r2 = "billingClientTransactionId"
            r4.putLong(r2, r0)
            boolean r3 = r3.f37607f
            java.lang.String r0 = "wasServiceAutoReconnected"
            r4.putBoolean(r0, r3)
            return
    }
}
