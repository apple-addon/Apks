package p377s6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends android.content.BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f75272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p377s6.a0 f75273c;

    public Z(p377s6.a0 r1, boolean r2) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f75273c = r1
            r0.<init>()
            r0.f75272b = r2
            return
    }

    public final synchronized void a(android.content.Context r4, android.content.IntentFilter r5) {
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.f75271a     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L7
            monitor-exit(r3)
            return
        L7:
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L19
            r1 = 33
            r2 = 1
            if (r0 < r1) goto L1b
            boolean r0 = r3.f75272b     // Catch: java.lang.Throwable -> L19
            if (r2 == r0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = 2
        L15:
            r4.registerReceiver(r3, r5, r0)     // Catch: java.lang.Throwable -> L19
            goto L1e
        L19:
            r4 = move-exception
            goto L22
        L1b:
            r4.registerReceiver(r3, r5)     // Catch: java.lang.Throwable -> L19
        L1e:
            r3.f75271a = r2     // Catch: java.lang.Throwable -> L19
            monitor-exit(r3)
            return
        L22:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            throw r4
    }

    public final synchronized void b(android.content.Context r2) {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f75271a     // Catch: java.lang.Throwable -> Ld
            if (r0 == 0) goto Lf
            r2.unregisterReceiver(r1)     // Catch: java.lang.Throwable -> Ld
            r2 = 0
            r1.f75271a = r2     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        Ld:
            r2 = move-exception
            goto L19
        Lf:
            java.lang.String r2 = "BillingBroadcastManager"
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a     // Catch: java.lang.Throwable -> Ld
            r0 = 5
            android.util.Log.isLoggable(r2, r0)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r1)
            return
        L19:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Ld
            throw r2
    }

    public final void c(android.os.Bundle r3, com.android.billingclient.api.d r4, int r5, com.google.android.gms.internal.play_billing.F2 r6, long r7, boolean r9) {
            r2 = this;
            java.lang.String r0 = "FAILURE_LOGGING_PAYLOAD"
            byte[] r1 = r3.getByteArray(r0)     // Catch: java.lang.Throwable -> L25
            s6.a0 r2 = r2.f75273c
            if (r1 == 0) goto L18
            s6.T r2 = r2.f75278c     // Catch: java.lang.Throwable -> L25
            byte[] r3 = r3.getByteArray(r0)     // Catch: java.lang.Throwable -> L25
            com.google.android.gms.internal.play_billing.u2 r3 = com.google.android.gms.internal.play_billing.C4822u2.x(r3)     // Catch: java.lang.Throwable -> L25
            r2.d(r3, r7, r9)     // Catch: java.lang.Throwable -> L25
            return
        L18:
            s6.T r2 = r2.f75278c     // Catch: java.lang.Throwable -> L25
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzw     // Catch: java.lang.Throwable -> L25
            r0 = 0
            com.google.android.gms.internal.play_billing.u2 r3 = p377s6.O.b(r3, r5, r4, r0, r6)     // Catch: java.lang.Throwable -> L25
            r2.d(r3, r7, r9)     // Catch: java.lang.Throwable -> L25
            return
        L25:
            int r2 = com.google.android.gms.internal.play_billing.C.f53942a
            r2 = 5
            java.lang.String r3 = "BillingBroadcastManager"
            android.util.Log.isLoggable(r3, r2)
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r21, android.content.Intent r22) {
            r20 = this;
            r0 = 1
            java.lang.String r1 = r22.getAction()
            int r2 = r1.hashCode()
            r3 = -1484087650(0xffffffffa78a9e9e, float:-3.8474667E-15)
            r4 = 2
            r5 = 0
            if (r2 == r3) goto L2f
            r3 = -337612916(0xffffffffebe06f8c, float:-5.426523E26)
            if (r2 == r3) goto L25
            r3 = 345207161(0x14937179, float:1.4887964E-26)
            if (r2 == r3) goto L1b
            goto L39
        L1b:
            java.lang.String r2 = "com.android.vending.billing.ALTERNATIVE_BILLING"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L39
            r1 = r4
            goto L3a
        L25:
            java.lang.String r2 = "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L39
            r1 = r0
            goto L3a
        L2f:
            java.lang.String r2 = "com.android.vending.billing.PURCHASES_UPDATED"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L39
            r1 = r5
            goto L3a
        L39:
            r1 = -1
        L3a:
            if (r1 == 0) goto L4a
            if (r1 == r0) goto L47
            if (r1 == r4) goto L44
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zza
        L42:
            r10 = r1
            goto L4d
        L44:
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zzd
            goto L42
        L47:
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zzc
            goto L42
        L4a:
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zzb
            goto L42
        L4d:
            com.google.android.gms.internal.play_billing.F2 r1 = com.google.android.gms.internal.play_billing.F2.zzc
            boolean r2 = r10.equals(r1)
            if (r2 != 0) goto L5d
            com.google.android.gms.internal.play_billing.F2 r2 = com.google.android.gms.internal.play_billing.F2.zzd
            boolean r2 = r10.equals(r2)
            if (r2 == 0) goto L5f
        L5d:
            r9 = r4
            goto L6c
        L5f:
            com.google.android.gms.internal.play_billing.F2 r2 = com.google.android.gms.internal.play_billing.F2.zzb
            boolean r2 = r10.equals(r2)
            if (r2 == 0) goto L6b
            r2 = 32
            r9 = r2
            goto L6c
        L6b:
            r9 = r0
        L6c:
            android.os.Bundle r7 = r22.getExtras()
            r2 = 0
            r6 = r20
            s6.a0 r3 = r6.f75273c
            r14 = 5
            java.lang.String r15 = "BillingBroadcastManager"
            if (r7 != 0) goto L94
            int r0 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r15, r14)
            s6.T r0 = r3.f75278c
            com.google.android.gms.internal.play_billing.A2 r1 = com.google.android.gms.internal.play_billing.A2.zzk
            com.android.billingclient.api.d r4 = com.android.billingclient.api.i.f37735h
            com.google.android.gms.internal.play_billing.u2 r1 = p377s6.O.b(r1, r9, r4, r2, r10)
            r0.a(r1)
            s6.n r0 = r3.f75277b
            if (r0 == 0) goto L14d
            r0.onPurchasesUpdated(r4, r2)
            return
        L94:
            if (r9 != r4) goto Led
            int r4 = com.google.android.gms.internal.play_billing.C.f53942a
            com.android.billingclient.api.d$a r4 = com.android.billingclient.api.d.a()
            android.os.Bundle r8 = r22.getExtras()
            int r8 = com.google.android.gms.internal.play_billing.C.a(r15, r8)
            r4.f37675a = r8
            android.os.Bundle r8 = r22.getExtras()
            if (r8 != 0) goto Lb1
            android.util.Log.isLoggable(r15, r14)
        Laf:
            r8 = r5
            goto Ldb
        Lb1:
            java.lang.String r11 = "SUB_RESPONSE_CODE"
            java.lang.Object r8 = r8.get(r11)
            if (r8 != 0) goto Lbf
            java.lang.String r8 = "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK"
            com.google.android.gms.internal.play_billing.C.g(r15, r8)
            goto Laf
        Lbf:
            boolean r11 = r8 instanceof java.lang.Integer
            if (r11 == 0) goto Lca
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            goto Ldb
        Lca:
            java.lang.Class r8 = r8.getClass()
            java.lang.String r8 = r8.getName()
            java.lang.String r11 = "Unexpected type for bundle sub response code: "
            r11.concat(r8)
            android.util.Log.isLoggable(r15, r14)
            goto Laf
        Ldb:
            r4.f37676b = r8
            android.os.Bundle r8 = r22.getExtras()
            java.lang.String r8 = com.google.android.gms.internal.play_billing.C.f(r15, r8)
            r4.f37677c = r8
            com.android.billingclient.api.d r4 = r4.a()
        Leb:
            r8 = r4
            goto Lf4
        Led:
            r4 = r22
            com.android.billingclient.api.d r4 = com.google.android.gms.internal.play_billing.C.e(r15, r4)
            goto Leb
        Lf4:
            java.lang.String r4 = "billingClientTransactionId"
            r11 = 0
            long r16 = r7.getLong(r4, r11)
            java.lang.String r4 = "wasServiceAutoReconnected"
            boolean r13 = r7.getBoolean(r4, r5)
            com.google.android.gms.internal.play_billing.F2 r4 = com.google.android.gms.internal.play_billing.F2.zzb
            boolean r4 = r10.equals(r4)
            if (r4 != 0) goto L110
            boolean r1 = r10.equals(r1)
            if (r1 == 0) goto L114
        L110:
            r14 = r11
            r11 = r16
            goto L14e
        L114:
            com.google.android.gms.internal.play_billing.F2 r0 = com.google.android.gms.internal.play_billing.F2.zzd
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L14d
            int r0 = r8.f37672a
            if (r0 == 0) goto L12f
            r11 = r16
            r6.c(r7, r8, r9, r10, r11, r13)
            s6.n r0 = r3.f75277b
            com.google.android.gms.internal.play_billing.A r1 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.J.f53966e
            r0.onPurchasesUpdated(r8, r1)
            return
        L12f:
            r6 = r16
            r3.getClass()
            android.util.Log.isLoggable(r15, r14)
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzbK
            com.android.billingclient.api.d r1 = com.android.billingclient.api.i.f37735h
            com.google.android.gms.internal.play_billing.u2 r0 = p377s6.O.b(r0, r9, r1, r2, r10)
            s6.T r2 = r3.f75278c
            r2.d(r0, r6, r13)
            com.google.android.gms.internal.play_billing.A r0 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r0 = com.google.android.gms.internal.play_billing.J.f53966e
            s6.n r2 = r3.f75277b
            r2.onPurchasesUpdated(r1, r0)
        L14d:
            return
        L14e:
            com.google.android.gms.internal.play_billing.H r1 = r3.f75282g
            java.lang.String r4 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r4 = r7.getStringArrayList(r4)
            java.lang.String r6 = "INAPP_DATA_SIGNATURE_LIST"
            java.util.ArrayList r6 = r7.getStringArrayList(r6)
            r21 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r2 = "BillingHelper"
            if (r4 == 0) goto L169
            if (r6 != 0) goto L16c
        L169:
            r18 = r14
            goto L1af
        L16c:
            int r5 = r4.size()
            r18 = r14
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "Found purchase list of "
            r14.<init>(r15)
            r14.append(r5)
            java.lang.String r5 = " items"
            r14.append(r5)
            java.lang.String r5 = r14.toString()
            com.google.android.gms.internal.play_billing.C.g(r2, r5)
            r5 = 0
        L189:
            int r2 = r4.size()
            if (r5 >= r2) goto L1ad
            int r2 = r6.size()
            if (r5 >= r2) goto L1ad
            java.lang.Object r2 = r4.get(r5)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r14 = r6.get(r5)
            java.lang.String r14 = (java.lang.String) r14
            s6.k r2 = com.google.android.gms.internal.play_billing.C.i(r2, r14, r1)
            if (r2 == 0) goto L1aa
            r0.add(r2)
        L1aa:
            int r5 = r5 + 1
            goto L189
        L1ad:
            r2 = r0
            goto L1cc
        L1af:
            java.lang.String r4 = "INAPP_PURCHASE_DATA"
            java.lang.String r4 = r7.getString(r4)
            java.lang.String r5 = "INAPP_DATA_SIGNATURE"
            java.lang.String r5 = r7.getString(r5)
            s6.k r1 = com.google.android.gms.internal.play_billing.C.i(r4, r5, r1)
            if (r1 != 0) goto L1c8
            java.lang.String r0 = "Couldn't find single purchase data as well."
            com.google.android.gms.internal.play_billing.C.g(r2, r0)
            r2 = 0
            goto L1cc
        L1c8:
            r0.add(r1)
            goto L1ad
        L1cc:
            int r0 = r8.f37672a
            if (r0 != 0) goto L22b
            com.google.android.gms.internal.play_billing.x2 r0 = p377s6.O.c(r9, r10)
            s6.T r1 = r3.f75278c
            r1.getClass()
            com.google.android.gms.internal.play_billing.l1 r4 = r0.l()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.w2 r4 = (com.google.android.gms.internal.play_billing.C4830w2) r4     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.V2 r0 = r0.v()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.l1 r0 = r0.l()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.R2 r0 = (com.google.android.gms.internal.play_billing.R2) r0     // Catch: java.lang.Throwable -> L225
            r0.e()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.p1 r5 = r0.f54127b     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.V2 r5 = (com.google.android.gms.internal.play_billing.V2) r5     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.V2.u(r5, r13)     // Catch: java.lang.Throwable -> L225
            r4.e()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.p1 r5 = r4.f54127b     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.x2 r5 = (com.google.android.gms.internal.play_billing.C4834x2) r5     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.p1 r0 = r0.b()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.V2 r0 = (com.google.android.gms.internal.play_billing.V2) r0     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.C4834x2.y(r5, r0)     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.p1 r0 = r4.b()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.x2 r0 = (com.google.android.gms.internal.play_billing.C4834x2) r0     // Catch: java.lang.Throwable -> L225
            int r4 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r4 != 0) goto L210
            com.google.android.gms.internal.play_billing.L2 r4 = r1.f75264b     // Catch: java.lang.Throwable -> L225
            goto L221
        L210:
            com.google.android.gms.internal.play_billing.L2 r4 = r1.f75264b     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.l1 r4 = r4.l()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.K2 r4 = (com.google.android.gms.internal.play_billing.K2) r4     // Catch: java.lang.Throwable -> L225
            r4.i(r11)     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.p1 r4 = r4.b()     // Catch: java.lang.Throwable -> L225
            com.google.android.gms.internal.play_billing.L2 r4 = (com.google.android.gms.internal.play_billing.L2) r4     // Catch: java.lang.Throwable -> L225
        L221:
            r1.j(r0, r4)     // Catch: java.lang.Throwable -> L225
            goto L230
        L225:
            java.lang.String r0 = "BillingLogger"
            com.google.android.gms.internal.play_billing.C.h(r0)
            goto L230
        L22b:
            r6 = r20
            r6.c(r7, r8, r9, r10, r11, r13)
        L230:
            s6.n r0 = r3.f75277b
            r0.onPurchasesUpdated(r8, r2)
            return
    }
}
