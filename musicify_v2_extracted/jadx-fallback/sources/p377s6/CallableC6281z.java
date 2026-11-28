package p377s6;

/* JADX INFO: renamed from: s6.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC6281z implements java.util.concurrent.Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p377s6.InterfaceC6269m f75321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.android.billingclient.api.b f75323c;

    public CallableC6281z(com.android.billingclient.api.b r1, p377s6.InterfaceC6269m r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f75321a = r2
            r0.f75322b = r3
            java.util.Objects.requireNonNull(r1)
            r0.f75323c = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final java.lang.Object call() throws java.lang.Exception {
            r20 = this;
            r1 = r20
            r0 = 1
            com.android.billingclient.api.b r2 = r1.f75323c
            long r3 = Gj.C1149a.f5512c
            boolean r3 = r2.I(r3)
            r4 = 0
            r5 = 9
            if (r3 != 0) goto L21
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzb
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37737j
            r2.u(r5, r3, r0)
            s6.m r0 = r1.f75321a
            com.google.android.gms.internal.play_billing.A r1 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.J.f53966e
            r0.onQueryPurchasesResponse(r3, r1)
            return r4
        L21:
            java.lang.String r9 = r1.f75322b
            boolean r3 = android.text.TextUtils.isEmpty(r9)
            r12 = 5
            if (r3 == 0) goto L42
            java.lang.String r0 = "BillingClient"
            int r3 = com.google.android.gms.internal.play_billing.C.f53942a
            android.util.Log.isLoggable(r0, r12)
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzX
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37732e
            r2.u(r5, r3, r0)
            s6.m r0 = r1.f75321a
            com.google.android.gms.internal.play_billing.A r1 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r1 = com.google.android.gms.internal.play_billing.J.f53966e
            r0.onQueryPurchasesResponse(r3, r1)
            return r4
        L42:
            java.lang.String r3 = "Querying owned items, item type: "
            java.lang.String r6 = java.lang.String.valueOf(r9)
            java.lang.String r7 = "BillingClient"
            java.lang.String r3 = r3.concat(r6)
            com.google.android.gms.internal.play_billing.C.g(r7, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            boolean r6 = r2.f37647p
            Bh.b r7 = r2.f37628D
            r7.getClass()
            Bh.b r7 = r2.f37628D
            r7.getClass()
            java.lang.Long r7 = r2.f37631G
            long r7 = r7.longValue()
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            java.lang.String r10 = r2.f37636d
            com.google.android.gms.internal.play_billing.C.b(r11, r10, r7)
            if (r6 == 0) goto L79
            java.lang.String r6 = "enablePendingPurchases"
            r11.putBoolean(r6, r0)
        L79:
            r10 = r4
        L7a:
            java.lang.Object r6 = r2.f37633a     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            monitor-enter(r6)     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            r7 = r6
            com.google.android.gms.internal.play_billing.f r6 = r2.f37641i     // Catch: java.lang.Throwable -> L1fb
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L1fb
            if (r6 != 0) goto L99
            com.android.billingclient.api.d r0 = com.android.billingclient.api.i.f37737j     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            com.google.android.gms.internal.play_billing.A2 r3 = com.google.android.gms.internal.play_billing.A2.zzbc     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            N5.w r0 = r2.s(r0, r3, r4)     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
        L8b:
            r18 = r4
            goto L217
        L8f:
            r0 = move-exception
            r18 = r4
            goto L206
        L94:
            r0 = move-exception
            r18 = r4
            goto L20f
        L99:
            boolean r7 = r2.f37647p     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            if (r7 != 0) goto La8
            android.content.Context r7 = r2.f37639g     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            java.lang.String r7 = r7.getPackageName()     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            android.os.Bundle r6 = r6.e2(r7, r9, r10)     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            goto Lc8
        La8:
            boolean r7 = r2.f37626B     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            if (r7 == 0) goto Laf
            r7 = 26
            goto Lbe
        Laf:
            boolean r7 = r2.f37625A     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            if (r7 == 0) goto Lb6
            r7 = 24
            goto Lbe
        Lb6:
            boolean r7 = r2.w     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            if (r7 == 0) goto Lbd
            r7 = 19
            goto Lbe
        Lbd:
            r7 = r5
        Lbe:
            android.content.Context r8 = r2.f37639g     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            java.lang.String r8 = r8.getPackageName()     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
            android.os.Bundle r6 = r6.w1(r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L8f android.os.DeadObjectException -> L94
        Lc8:
            com.android.billingclient.api.d r7 = com.android.billingclient.api.i.f37735h
            java.lang.String r8 = "BillingClient"
            if (r6 != 0) goto Ld6
            android.util.Log.isLoggable(r8, r12)
            com.google.android.gms.internal.play_billing.A2 r8 = com.google.android.gms.internal.play_billing.A2.zzab
        Ld3:
            r13 = r7
            goto L140
        Ld6:
            int r10 = com.google.android.gms.internal.play_billing.C.a(r8, r6)
            java.lang.String r13 = com.google.android.gms.internal.play_billing.C.f(r8, r6)
            com.android.billingclient.api.d$a r14 = com.android.billingclient.api.d.a()
            r14.f37675a = r10
            r14.f37677c = r13
            com.android.billingclient.api.d r13 = r14.a()
            if (r10 == 0) goto Lf2
            android.util.Log.isLoggable(r8, r12)
            com.google.android.gms.internal.play_billing.A2 r8 = com.google.android.gms.internal.play_billing.A2.zzw
            goto L140
        Lf2:
            java.lang.String r10 = "INAPP_PURCHASE_ITEM_LIST"
            boolean r10 = r6.containsKey(r10)
            if (r10 == 0) goto L13a
            java.lang.String r10 = "INAPP_PURCHASE_DATA_LIST"
            boolean r10 = r6.containsKey(r10)
            if (r10 == 0) goto L13a
            java.lang.String r10 = "INAPP_DATA_SIGNATURE_LIST"
            boolean r10 = r6.containsKey(r10)
            if (r10 != 0) goto L10b
            goto L13a
        L10b:
            java.lang.String r10 = "INAPP_PURCHASE_ITEM_LIST"
            java.util.ArrayList r10 = r6.getStringArrayList(r10)
            java.lang.String r13 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r13 = r6.getStringArrayList(r13)
            java.lang.String r14 = "INAPP_DATA_SIGNATURE_LIST"
            java.util.ArrayList r14 = r6.getStringArrayList(r14)
            if (r10 != 0) goto L125
            android.util.Log.isLoggable(r8, r12)
            com.google.android.gms.internal.play_billing.A2 r8 = com.google.android.gms.internal.play_billing.A2.zzad
            goto Ld3
        L125:
            if (r13 != 0) goto L12d
            android.util.Log.isLoggable(r8, r12)
            com.google.android.gms.internal.play_billing.A2 r8 = com.google.android.gms.internal.play_billing.A2.zzae
            goto Ld3
        L12d:
            if (r14 != 0) goto L135
            android.util.Log.isLoggable(r8, r12)
            com.google.android.gms.internal.play_billing.A2 r8 = com.google.android.gms.internal.play_billing.A2.zzaf
            goto Ld3
        L135:
            com.android.billingclient.api.d r13 = com.android.billingclient.api.i.f37736i
            com.google.android.gms.internal.play_billing.A2 r8 = com.google.android.gms.internal.play_billing.A2.zza
            goto L140
        L13a:
            android.util.Log.isLoggable(r8, r12)
            com.google.android.gms.internal.play_billing.A2 r8 = com.google.android.gms.internal.play_billing.A2.zzac
            goto Ld3
        L140:
            com.android.billingclient.api.d r10 = com.android.billingclient.api.i.f37736i
            if (r13 == r10) goto L14a
            N5.w r0 = r2.s(r13, r8, r4)
            goto L8b
        L14a:
            java.lang.String r8 = "INAPP_PURCHASE_ITEM_LIST"
            java.util.ArrayList r8 = r6.getStringArrayList(r8)
            java.lang.String r10 = "INAPP_PURCHASE_DATA_LIST"
            java.util.ArrayList r10 = r6.getStringArrayList(r10)
            java.lang.String r13 = "INAPP_DATA_SIGNATURE_LIST"
            java.util.ArrayList r13 = r6.getStringArrayList(r13)
            r14 = 0
            r16 = r0
            r15 = r14
        L160:
            int r0 = r10.size()
            if (r14 >= r0) goto L1c2
            java.lang.Object r0 = r10.get(r14)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r17 = r13.get(r14)
            r18 = r4
            r4 = r17
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r17 = r8.get(r14)
            java.lang.String r17 = (java.lang.String) r17
            java.lang.String r5 = java.lang.String.valueOf(r17)
            java.lang.String r12 = "Sku is owned: "
            r19 = r8
            java.lang.String r8 = "BillingClient"
            java.lang.String r5 = r12.concat(r5)
            com.google.android.gms.internal.play_billing.C.g(r8, r5)
            s6.k r5 = new s6.k     // Catch: org.json.JSONException -> L1b8
            r5.<init>(r0, r4)     // Catch: org.json.JSONException -> L1b8
            com.google.android.gms.internal.play_billing.H r0 = r2.f37629E     // Catch: org.json.JSONException -> L1b8
            r0.isEmpty()     // Catch: org.json.JSONException -> L1b8
            java.lang.String r0 = r5.a()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L1aa
            java.lang.String r0 = "BillingClient"
            r4 = 5
            android.util.Log.isLoggable(r0, r4)
            r15 = r16
            goto L1ab
        L1aa:
            r4 = 5
        L1ab:
            r3.add(r5)
            int r14 = r14 + 1
            r12 = r4
            r4 = r18
            r8 = r19
            r5 = 9
            goto L160
        L1b8:
            r0 = move-exception
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37735h
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzY
            N5.w r0 = r2.s(r3, r4, r0)
            goto L217
        L1c2:
            r18 = r4
            r4 = r12
            if (r15 == 0) goto L1cf
            com.google.android.gms.internal.play_billing.A2 r0 = com.google.android.gms.internal.play_billing.A2.zzz
            r5 = 9
            r2.u(r5, r7, r0)
            goto L1d1
        L1cf:
            r5 = 9
        L1d1:
            java.lang.String r0 = "INAPP_CONTINUATION_TOKEN"
            java.lang.String r10 = r6.getString(r0)
            java.lang.String r0 = java.lang.String.valueOf(r10)
            java.lang.String r6 = "Continuation token: "
            java.lang.String r7 = "BillingClient"
            java.lang.String r0 = r6.concat(r0)
            com.google.android.gms.internal.play_billing.C.g(r7, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 == 0) goto L1f4
            N5.w r0 = new N5.w
            com.android.billingclient.api.d r2 = com.android.billingclient.api.i.f37736i
            r0.<init>(r2, r3)
            goto L217
        L1f4:
            r12 = r4
            r0 = r16
            r4 = r18
            goto L7a
        L1fb:
            r0 = move-exception
            r18 = r4
        L1fe:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L204
            throw r0     // Catch: java.lang.Exception -> L200 android.os.DeadObjectException -> L202
        L200:
            r0 = move-exception
            goto L206
        L202:
            r0 = move-exception
            goto L20f
        L204:
            r0 = move-exception
            goto L1fe
        L206:
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37735h
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzZ
            N5.w r0 = r2.s(r3, r4, r0)
            goto L217
        L20f:
            com.android.billingclient.api.d r3 = com.android.billingclient.api.i.f37737j
            com.google.android.gms.internal.play_billing.A2 r4 = com.google.android.gms.internal.play_billing.A2.zzZ
            N5.w r0 = r2.s(r3, r4, r0)
        L217:
            java.lang.Object r2 = r0.f13122a
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r2 == 0) goto L227
            s6.m r1 = r1.f75321a
            java.lang.Object r0 = r0.f13123b
            com.android.billingclient.api.d r0 = (com.android.billingclient.api.d) r0
            r1.onQueryPurchasesResponse(r0, r2)
            goto L234
        L227:
            s6.m r1 = r1.f75321a
            java.lang.Object r0 = r0.f13123b
            com.android.billingclient.api.d r0 = (com.android.billingclient.api.d) r0
            com.google.android.gms.internal.play_billing.A r2 = com.google.android.gms.internal.play_billing.D.f53943b
            com.google.android.gms.internal.play_billing.J r2 = com.google.android.gms.internal.play_billing.J.f53966e
            r1.onQueryPurchasesResponse(r0, r2)
        L234:
            return r18
    }
}
