package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC4748c extends com.google.android.gms.internal.play_billing.BinderC4772i {
    @Override // com.google.android.gms.internal.play_billing.BinderC4772i
    public final boolean s(int r12, android.os.Parcel r13, android.os.Parcel r14) throws android.os.RemoteException {
            r11 = this;
            r14 = 0
            r0 = 1
            if (r12 != r0) goto L1dc
            android.os.Parcelable$Creator r12 = android.os.Bundle.CREATOR
            android.os.Parcelable r12 = com.google.android.gms.internal.play_billing.C4776j.a(r13)
            android.os.Bundle r12 = (android.os.Bundle) r12
            com.google.android.gms.internal.play_billing.BinderC4772i.A(r13)
            r1 = r11
            s6.E r1 = (p377s6.E) r1
            r11 = 5
            if (r12 != 0) goto L2f
            java.lang.String r12 = "BillingClient"
            int r13 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r12, r11)
            s6.D r2 = r1.f75239f
            java.lang.Boolean r11 = r1.f75240g
            int r7 = r1.f75241h
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37735h
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzbr
            boolean r5 = r11.booleanValue()
            r6 = 0
            r1.j1(r2, r3, r4, r5, r6, r7)
            return r0
        L2f:
            java.lang.String r13 = "RESPONSE_CODE"
            boolean r13 = r12.containsKey(r13)
            if (r13 != 0) goto L51
            java.lang.String r12 = "BillingClient"
            int r13 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r12, r11)
            s6.D r2 = r1.f75239f
            java.lang.Boolean r11 = r1.f75240g
            int r7 = r1.f75241h
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37735h
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzby
            boolean r5 = r11.booleanValue()
            r6 = 0
            r1.j1(r2, r3, r4, r5, r6, r7)
            return r0
        L51:
            java.lang.String r13 = "RESPONSE_CODE"
            int r13 = r12.getInt(r13)
            if (r13 == 0) goto L87
            s6.D r2 = r1.f75239f
            java.lang.String r11 = "RESPONSE_CODE"
            int r11 = r12.getInt(r11)
            java.lang.String r13 = "DEBUG_MESSAGE"
            java.lang.String r14 = ""
            java.lang.String r13 = r12.getString(r13, r14)
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.a(r11, r13)
            java.lang.Boolean r11 = r1.f75240g
            java.lang.String r13 = "RESPONSE_CODE"
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzbz
            boolean r5 = r11.booleanValue()
            int r11 = r12.getInt(r13)
            java.lang.String r12 = "Response code from Phonesky: "
            java.lang.String r6 = F9.c.a(r11, r12)
            int r7 = r1.f75241h
            r1.j1(r2, r3, r4, r5, r6, r7)
            return r0
        L87:
            java.lang.String r13 = "BILLING_API_VERSION_KEY"
            boolean r13 = r12.containsKey(r13)
            if (r13 != 0) goto La9
            java.lang.String r12 = "BillingClient"
            int r13 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r12, r11)
            s6.D r2 = r1.f75239f
            java.lang.Boolean r11 = r1.f75240g
            int r7 = r1.f75241h
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37735h
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzbx
            boolean r5 = r11.booleanValue()
            r6 = 0
            r1.j1(r2, r3, r4, r5, r6, r7)
            return r0
        La9:
            java.lang.String r13 = "BILLING_API_VERSION_KEY"
            int r13 = r12.getInt(r13)
            com.android.billingclient.api.b r2 = r1.f75242i
            com.android.billingclient.api.b.p(r2, r13)
            if (r13 < r11) goto Lb8
            r3 = r0
            goto Lb9
        Lb8:
            r3 = r14
        Lb9:
            r2.l = r3
            r3 = 3
            if (r13 < r3) goto Lc0
            r13 = r0
            goto Lc1
        Lc0:
            r13 = r14
        Lc1:
            r2.f37643k = r13
            java.lang.String r13 = "EXPERIMENT_VALUES_KEY"
            android.os.Bundle r13 = r12.getBundle(r13)
            if (r13 == 0) goto L13b
            java.lang.String r2 = "DELEGATION_API_ENABLED_KEY"
            boolean r2 = r13.getBoolean(r2)     // Catch: java.lang.Throwable -> Ld4
            Gj.C1149a.f5511b = r2     // Catch: java.lang.Throwable -> Ld4
            goto Le2
        Ld4:
            java.lang.String r2 = r13.toString()
            java.lang.String r4 = "Error reading EnableDelegationApi experiment flag: "
            r4.concat(r2)
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
        Le2:
            java.lang.String r2 = "AUTO_SERVICE_RECONNECTION_SYNCHRONOUS_TIMEOUT_MS_KEY"
            r13.getLong(r2)     // Catch: java.lang.Throwable -> Le8
            goto Lf6
        Le8:
            java.lang.String r2 = r13.toString()
            java.lang.String r4 = "Error reading AutoServiceReconnectionSynchronousTimeoutMs experiment flag: "
            r4.concat(r2)
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
        Lf6:
            java.lang.String r2 = "AUTO_SERVICE_RECONNECTION_ASYNCHRONOUS_TIMEOUT_MS_KEY"
            long r4 = r13.getLong(r2)     // Catch: java.lang.Throwable -> Lff
            Gj.C1149a.f5512c = r4     // Catch: java.lang.Throwable -> Lff
            goto L10d
        Lff:
            java.lang.String r2 = r13.toString()
            java.lang.String r4 = "Error reading AutoServiceReconnectionAsynchronousTimeoutMs experiment flag: "
            r4.concat(r2)
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
        L10d:
            java.lang.String r2 = "AUTO_SERVICE_RECONNECTION_MAX_NUM_RETRIES_KEY"
            int r2 = r13.getInt(r2)     // Catch: java.lang.Throwable -> L116
            Gj.C1149a.f5513d = r2     // Catch: java.lang.Throwable -> L116
            goto L124
        L116:
            java.lang.String r2 = r13.toString()
            java.lang.String r4 = "Error reading AutoServiceReconnectionMaxNumRetries experiment flag: "
            r4.concat(r2)
            java.lang.String r2 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r2)
        L124:
            java.lang.String r2 = "ENABLE_DEDUPLICATE_SERVICE_DISCONNECTED_CALLBACK"
            boolean r2 = r13.getBoolean(r2)     // Catch: java.lang.Throwable -> L12d
            Gj.C1149a.f5514e = r2     // Catch: java.lang.Throwable -> L12d
            goto L13b
        L12d:
            java.lang.String r13 = r13.toString()
            java.lang.String r2 = "Error reading EnableDeduplicateServiceDisconnectedCallback experiment flag: "
            r2.concat(r13)
            java.lang.String r13 = "BillingClient"
            com.google.android.gms.internal.play_billing.C.h(r13)
        L13b:
            java.lang.String r13 = "ENABLED_SUBSCRIPTION_CLIENT_ACTIONS_KEY"
            android.os.Bundle r12 = r12.getBundle(r13)
            if (r12 != 0) goto L144
            goto L197
        L144:
            r13 = 4
            java.lang.Object[] r13 = new java.lang.Object[r13]
            s6.Y[] r2 = p377s6.Y.values()
            int r4 = r2.length
            r5 = r14
            r6 = r5
        L14e:
            if (r5 >= r4) goto L16f
            r7 = r2[r5]
            java.lang.String r8 = r7.name()
            boolean r8 = r12.getBoolean(r8, r14)
            if (r8 == 0) goto L16d
            int r8 = r13.length
            int r9 = r6 + 1
            int r10 = Eg.b.h(r8, r9)
            if (r10 > r8) goto L166
            goto L16a
        L166:
            java.lang.Object[] r13 = java.util.Arrays.copyOf(r13, r10)
        L16a:
            r13[r6] = r7
            r6 = r9
        L16d:
            int r5 = r5 + r0
            goto L14e
        L16f:
            com.android.billingclient.api.b r12 = r1.f75242i
            if (r6 == 0) goto L189
            if (r6 == r0) goto L17d
            com.google.android.gms.internal.play_billing.H r13 = com.google.android.gms.internal.play_billing.H.y(r6, r13)
            r13.size()
            goto L18b
        L17d:
            r13 = r13[r14]
            java.util.Objects.requireNonNull(r13)
            com.google.android.gms.internal.play_billing.Q r2 = new com.google.android.gms.internal.play_billing.Q
            r2.<init>(r13)
            r13 = r2
            goto L18b
        L189:
            com.google.android.gms.internal.play_billing.P r13 = com.google.android.gms.internal.play_billing.P.f54002k
        L18b:
            r12.f37629E = r13
            s6.a0 r13 = r12.f37638f
            if (r13 == 0) goto L197
            s6.a0 r13 = r12.f37638f
            com.google.android.gms.internal.play_billing.H r12 = r12.f37629E
            r13.f75282g = r12
        L197:
            com.android.billingclient.api.b r12 = r1.f75242i
            int r13 = r12.f37644m
            if (r13 >= r3) goto L1b7
            java.lang.String r12 = "BillingClient"
            int r13 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r12, r11)
            s6.D r2 = r1.f75239f
            java.lang.Boolean r11 = r1.f75240g
            int r7 = r1.f75241h
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37729b
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzJ
            boolean r5 = r11.booleanValue()
            r6 = 0
            r1.j1(r2, r3, r4, r5, r6, r7)
            goto L1d9
        L1b7:
            s6.D r11 = r1.f75239f
            java.lang.Boolean r13 = r1.f75240g
            int r1 = r1.f75241h
            boolean r13 = r13.booleanValue()
            com.android.billingclient.api.b.q(r12, r14)
            java.lang.Object r2 = r12.f37633a
            monitor-enter(r2)
            int r12 = r12.f37634b     // Catch: java.lang.Throwable -> L1cd
            if (r12 != r3) goto L1d0
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1cd
            goto L1d9
        L1cd:
            r0 = move-exception
            r11 = r0
            goto L1da
        L1d0:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1cd
            r11.c(r1, r13)
            com.android.billingclient.api.d r12 = com.android.billingclient.api.i.f37736i
            r11.d(r12)
        L1d9:
            return r0
        L1da:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1cd
            throw r11
        L1dc:
            return r14
    }
}
