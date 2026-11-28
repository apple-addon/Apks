package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f53942a = 0;

    static {
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            int r0 = r0.availableProcessors()
            com.google.android.gms.internal.play_billing.C.f53942a = r0
            return
    }

    public static int a(java.lang.String r3, android.os.Bundle r4) {
            r0 = 6
            r1 = 5
            if (r4 != 0) goto L8
            android.util.Log.isLoggable(r3, r1)
            return r0
        L8:
            java.lang.String r2 = "RESPONSE_CODE"
            java.lang.Object r4 = r4.get(r2)
            if (r4 != 0) goto L17
            java.lang.String r4 = "getResponseCodeFromBundle() got null response code, assuming OK"
            g(r3, r4)
            r3 = 0
            return r3
        L17:
            boolean r2 = r4 instanceof java.lang.Integer
            if (r2 == 0) goto L22
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            return r3
        L22:
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = "Unexpected type for bundle response code: "
            r2.concat(r4)
            android.util.Log.isLoggable(r3, r1)
            return r0
    }

    public static void b(android.os.Bundle r2, java.lang.String r3, long r4) {
            java.lang.String r0 = "playBillingLibraryVersion"
            java.lang.String r1 = "9.1.0"
            r2.putString(r0, r1)
            if (r3 == 0) goto Le
            java.lang.String r0 = "playBillingLibraryWrapperVersion"
            r2.putString(r0, r3)
        Le:
            java.lang.String r3 = "billingClientSessionId"
            r2.putLong(r3, r4)
            return
    }

    public static android.os.Bundle c(com.android.billingclient.api.d r3, com.google.android.gms.internal.play_billing.A2 r4) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            int r1 = r3.f37672a
            java.lang.String r2 = "RESPONSE_CODE"
            r0.putInt(r2, r1)
            java.lang.String r3 = r3.f37674c
            java.lang.String r1 = "DEBUG_MESSAGE"
            r0.putString(r1, r3)
            java.lang.String r3 = "LOG_REASON"
            int r4 = r4.a()
            r0.putInt(r3, r4)
            return r0
    }

    public static android.os.Bundle d(java.lang.String r8, java.util.ArrayList r9, N5.b0 r10, long r11) {
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            b(r10, r8, r11)
            java.lang.String r8 = "enablePendingPurchases"
            r11 = 1
            r10.putBoolean(r8, r11)
            java.lang.String r8 = "SKU_DETAILS_RESPONSE_FORMAT"
            java.lang.String r12 = "PRODUCT_DETAILS"
            r10.putString(r8, r12)
            java.util.ArrayList r8 = new java.util.ArrayList
            com.google.android.gms.internal.play_billing.A r12 = com.google.android.gms.internal.play_billing.D.f53943b
            java.lang.String r12 = "subs"
            java.lang.String r0 = "inapp"
            java.lang.Object[] r12 = new java.lang.Object[]{r12, r0}
            r1 = 0
            r2 = r1
        L23:
            java.lang.String r3 = "at index "
            r4 = 2
            if (r2 >= r4) goto L38
            r4 = r12[r2]
            if (r4 == 0) goto L2e
            int r2 = r2 + r11
            goto L23
        L2e:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = F9.c.a(r2, r3)
            r8.<init>(r9)
            throw r8
        L38:
            com.google.android.gms.internal.play_billing.J r12 = com.google.android.gms.internal.play_billing.D.u(r4, r12)
            r8.<init>(r12)
            java.lang.String r12 = "PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS"
            r10.putStringArrayList(r12, r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            java.lang.Object[] r12 = new java.lang.Object[]{r0}
            r2 = r1
        L4b:
            if (r2 >= r11) goto L5d
            r4 = r12[r2]
            if (r4 == 0) goto L53
            int r2 = r2 + r11
            goto L4b
        L53:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = F9.c.a(r2, r3)
            r8.<init>(r9)
            throw r8
        L5d:
            com.google.android.gms.internal.play_billing.J r12 = com.google.android.gms.internal.play_billing.D.u(r11, r12)
            r8.<init>(r12)
            java.lang.String r12 = "PRODUCT_TYPES_TO_RETURN_PREORDER_OFFERS"
            r10.putStringArrayList(r12, r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            java.lang.Object[] r12 = new java.lang.Object[]{r0}
            r0 = r1
        L70:
            if (r0 >= r11) goto L82
            r2 = r12[r0]
            if (r2 == 0) goto L78
            int r0 = r0 + r11
            goto L70
        L78:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = F9.c.a(r0, r3)
            r8.<init>(r9)
            throw r8
        L82:
            com.google.android.gms.internal.play_billing.J r12 = com.google.android.gms.internal.play_billing.D.u(r11, r12)
            r8.<init>(r12)
            java.lang.String r12 = "PRODUCT_TYPES_TO_RETURN_RENT_OFFERS"
            r10.putStringArrayList(r12, r8)
            java.lang.String r8 = "SHOULD_RETURN_UNFETCHED_PRODUCTS"
            r10.putBoolean(r8, r11)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            int r2 = r9.size()
            r3 = r1
            r4 = r3
        La8:
            r5 = 0
            if (r1 >= r2) goto Lda
            java.lang.Object r6 = r9.get(r1)
            com.android.billingclient.api.f$b r6 = (com.android.billingclient.api.f.b) r6
            r8.add(r5)
            boolean r7 = android.text.TextUtils.isEmpty(r5)
            r7 = r7 ^ r11
            r3 = r3 | r7
            r6.getClass()
            r0.add(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            r5 = r5 ^ r11
            r4 = r4 | r5
            java.lang.String r5 = "first_party"
            java.lang.String r6 = r6.f37711b
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto Ld2
            int r1 = r1 + r11
            goto La8
        Ld2:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products."
            r8.<init>(r9)
            throw r8
        Lda:
            if (r3 == 0) goto Le1
            java.lang.String r9 = "SKU_OFFER_ID_TOKEN_LIST"
            r10.putStringArrayList(r9, r8)
        Le1:
            boolean r8 = r12.isEmpty()
            if (r8 != 0) goto Lec
            java.lang.String r8 = "SKU_SERIALIZED_DOCID_LIST"
            r10.putStringArrayList(r8, r12)
        Lec:
            boolean r8 = android.text.TextUtils.isEmpty(r5)
            if (r8 != 0) goto Lf7
            java.lang.String r8 = "accountName"
            r10.putString(r8, r5)
        Lf7:
            if (r4 == 0) goto Lfe
            java.lang.String r8 = "SKU_DYNAMIC_PRODUCT_TOKEN_LIST"
            r10.putStringArrayList(r8, r0)
        Lfe:
            return r10
    }

    public static com.android.billingclient.api.d e(java.lang.String r2, android.content.Intent r3) {
            if (r3 != 0) goto L18
            r2 = 5
            java.lang.String r3 = "BillingHelper"
            android.util.Log.isLoggable(r3, r2)
            com.android.billingclient.api.d$a r2 = com.android.billingclient.api.d.a()
            r3 = 6
            r2.f37675a = r3
            java.lang.String r3 = "An internal error occurred."
            r2.f37677c = r3
            com.android.billingclient.api.d r2 = r2.a()
            return r2
        L18:
            com.android.billingclient.api.d$a r0 = com.android.billingclient.api.d.a()
            android.os.Bundle r1 = r3.getExtras()
            int r1 = a(r2, r1)
            r0.f37675a = r1
            android.os.Bundle r3 = r3.getExtras()
            java.lang.String r2 = f(r2, r3)
            r0.f37677c = r2
            com.android.billingclient.api.d r2 = r0.a()
            return r2
    }

    public static java.lang.String f(java.lang.String r3, android.os.Bundle r4) {
            r0 = 5
            java.lang.String r1 = ""
            if (r4 != 0) goto L9
            android.util.Log.isLoggable(r3, r0)
            return r1
        L9:
            java.lang.String r2 = "DEBUG_MESSAGE"
            java.lang.Object r4 = r4.get(r2)
            if (r4 != 0) goto L17
            java.lang.String r4 = "getDebugMessageFromBundle() got null response code, assuming OK"
            g(r3, r4)
            return r1
        L17:
            boolean r2 = r4 instanceof java.lang.String
            if (r2 == 0) goto L1e
            java.lang.String r4 = (java.lang.String) r4
            return r4
        L1e:
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.String r2 = "Unexpected type for debug message: "
            r2.concat(r4)
            android.util.Log.isLoggable(r3, r0)
            return r1
    }

    public static void g(java.lang.String r2, java.lang.String r3) {
            r0 = 2
            boolean r2 = android.util.Log.isLoggable(r2, r0)
            if (r2 == 0) goto L30
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L30
            r2 = 40000(0x9c40, float:5.6052E-41)
        L10:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L30
            if (r2 <= 0) goto L30
            int r0 = r3.length()
            r1 = 4000(0xfa0, float:5.605E-42)
            int r1 = java.lang.Math.min(r1, r2)
            int r0 = java.lang.Math.min(r0, r1)
            r1 = 0
            r3.substring(r1, r0)
            java.lang.String r3 = r3.substring(r0)
            int r2 = r2 - r0
            goto L10
        L30:
            return
    }

    public static void h(java.lang.String r1) {
            r0 = 5
            android.util.Log.isLoggable(r1, r0)     // Catch: java.lang.Throwable -> L4
        L4:
            return
    }

    public static p377s6.C6267k i(java.lang.String r3, java.lang.String r4, java.util.Set r5) {
            java.lang.String r0 = "BillingHelper"
            r1 = 0
            if (r3 == 0) goto L22
            if (r4 == 0) goto L22
            s6.k r2 = new s6.k     // Catch: org.json.JSONException -> L13
            r2.<init>(r3, r4)     // Catch: org.json.JSONException -> L13
            r5.isEmpty()     // Catch: org.json.JSONException -> L10
            return r2
        L10:
            r3 = move-exception
            r1 = r2
            goto L14
        L13:
            r3 = move-exception
        L14:
            java.lang.String r4 = "Got JSONException while parsing purchase data: "
            java.lang.String r3 = r3.toString()
            r4.concat(r3)
            r3 = 5
            android.util.Log.isLoggable(r0, r3)
            return r1
        L22:
            java.lang.String r3 = "Received a null purchase data."
            g(r0, r3)
            return r1
    }
}
