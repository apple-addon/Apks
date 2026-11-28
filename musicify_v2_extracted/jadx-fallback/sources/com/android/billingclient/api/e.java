package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f37678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final org.json.JSONObject f37679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f37680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f37681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f37682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f37683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f37684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f37685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f37686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f37687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f37688k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f37689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f37690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f37691c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f37692d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.ArrayList f37693e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f37694f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final com.android.billingclient.api.j f37695g;

        public a(org.json.JSONObject r7) throws org.json.JSONException {
                r6 = this;
                r6.<init>()
                java.lang.String r0 = "formattedPrice"
                java.lang.String r0 = r7.optString(r0)
                r6.f37689a = r0
                java.lang.String r0 = "priceAmountMicros"
                long r0 = r7.optLong(r0)
                r6.f37690b = r0
                java.lang.String r0 = "priceCurrencyCode"
                java.lang.String r0 = r7.optString(r0)
                r6.f37691c = r0
                java.lang.String r0 = "offerIdToken"
                java.lang.String r0 = r7.optString(r0)
                boolean r1 = r0.isEmpty()
                r2 = 1
                r3 = 0
                if (r2 != r1) goto L2a
                r0 = r3
            L2a:
                r6.f37692d = r0
                java.lang.String r0 = "offerId"
                java.lang.String r0 = r7.optString(r0)
                r0.getClass()
                java.lang.String r0 = "purchaseOptionId"
                java.lang.String r0 = r7.optString(r0)
                r0.getClass()
                java.lang.String r0 = "offerType"
                r7.optInt(r0)
                java.lang.String r0 = "offerTags"
                org.json.JSONArray r0 = r7.optJSONArray(r0)
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r6.f37693e = r1
                r1 = 0
                if (r0 == 0) goto L66
                r2 = r1
            L54:
                int r4 = r0.length()
                if (r2 >= r4) goto L66
                java.util.ArrayList r4 = r6.f37693e
                java.lang.String r5 = r0.getString(r2)
                r4.add(r5)
                int r2 = r2 + 1
                goto L54
            L66:
                java.lang.String r0 = "fullPriceMicros"
                boolean r2 = r7.has(r0)
                if (r2 == 0) goto L71
                r7.optLong(r0)
            L71:
                java.lang.String r0 = "discountDisplayInfo"
                org.json.JSONObject r0 = r7.optJSONObject(r0)
                if (r0 != 0) goto L7a
                goto L9d
            L7a:
                java.lang.String r2 = "percentageDiscount"
                boolean r4 = r0.has(r2)
                if (r4 == 0) goto L85
                r0.optInt(r2)
            L85:
                java.lang.String r2 = "discountAmount"
                org.json.JSONObject r0 = r0.optJSONObject(r2)
                if (r0 != 0) goto L8e
                goto L9d
            L8e:
                java.lang.String r2 = "formattedDiscountAmount"
                r0.optString(r2)
                java.lang.String r2 = "discountAmountMicros"
                r0.optLong(r2)
                java.lang.String r2 = "discountAmountCurrencyCode"
                r0.optString(r2)
            L9d:
                java.lang.String r0 = "validTimeWindow"
                org.json.JSONObject r0 = r7.optJSONObject(r0)
                if (r0 != 0) goto La6
                goto Lbc
            La6:
                java.lang.String r2 = "startTimeMillis"
                boolean r4 = r0.has(r2)
                if (r4 == 0) goto Lb1
                r0.optLong(r2)
            Lb1:
                java.lang.String r2 = "endTimeMillis"
                boolean r4 = r0.has(r2)
                if (r4 == 0) goto Lbc
                r0.optLong(r2)
            Lbc:
                java.lang.String r0 = "limitedQuantityInfo"
                org.json.JSONObject r0 = r7.optJSONObject(r0)
                if (r0 != 0) goto Lc5
                goto Lcf
            Lc5:
                java.lang.String r2 = "maximumQuantity"
                r0.getInt(r2)
                java.lang.String r2 = "remainingQuantity"
                r0.getInt(r2)
            Lcf:
                java.lang.String r0 = "serializedDocid"
                java.lang.String r0 = r7.optString(r0)
                r6.f37694f = r0
                java.lang.String r0 = "preorderDetails"
                org.json.JSONObject r0 = r7.optJSONObject(r0)
                if (r0 != 0) goto Le0
                goto Lea
            Le0:
                java.lang.String r2 = "preorderReleaseTimeMillis"
                r0.getLong(r2)
                java.lang.String r2 = "preorderPresaleEndTimeMillis"
                r0.getLong(r2)
            Lea:
                java.lang.String r0 = "rentalDetails"
                org.json.JSONObject r0 = r7.optJSONObject(r0)
                if (r0 != 0) goto Lf3
                goto L101
            Lf3:
                java.lang.String r2 = "rentalPeriod"
                r0.getString(r2)
                java.lang.String r2 = "rentalExpirationPeriod"
                java.lang.String r0 = r0.optString(r2)
                r0.getClass()
            L101:
                java.lang.String r0 = "autoPayDetails"
                org.json.JSONObject r0 = r7.optJSONObject(r0)
                if (r0 != 0) goto L10a
                goto L114
            L10a:
                com.android.billingclient.api.j r3 = new com.android.billingclient.api.j
                r3.<init>()
                java.lang.String r2 = "type"
                r0.getString(r2)
            L114:
                r6.f37695g = r3
                java.lang.String r6 = "pricingPhases"
                org.json.JSONArray r6 = r7.optJSONArray(r6)
                if (r6 != 0) goto L11f
                goto L13b
            L11f:
                java.util.ArrayList r7 = new java.util.ArrayList
                r7.<init>()
            L124:
                int r0 = r6.length()
                if (r1 >= r0) goto L13b
                org.json.JSONObject r0 = r6.optJSONObject(r1)
                if (r0 == 0) goto L138
                com.android.billingclient.api.e$b r2 = new com.android.billingclient.api.e$b
                r2.<init>(r0)
                r7.add(r2)
            L138:
                int r1 = r1 + 1
                goto L124
            L13b:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f37696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f37697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f37698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f37699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f37700e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f37701f;

        public b(org.json.JSONObject r3) {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = "billingPeriod"
                java.lang.String r0 = r3.optString(r0)
                r2.f37699d = r0
                java.lang.String r0 = "priceCurrencyCode"
                java.lang.String r0 = r3.optString(r0)
                r2.f37698c = r0
                java.lang.String r0 = "formattedPrice"
                java.lang.String r0 = r3.optString(r0)
                r2.f37696a = r0
                java.lang.String r0 = "priceAmountMicros"
                long r0 = r3.optLong(r0)
                r2.f37697b = r0
                java.lang.String r0 = "recurrenceMode"
                int r0 = r3.optInt(r0)
                r2.f37701f = r0
                java.lang.String r0 = "billingCycleCount"
                int r3 = r3.optInt(r0)
                r2.f37700e = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f37702a;

        public c(org.json.JSONArray r5) {
                r4 = this;
                r4.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                if (r5 == 0) goto L22
                r1 = 0
            Lb:
                int r2 = r5.length()
                if (r1 >= r2) goto L22
                org.json.JSONObject r2 = r5.optJSONObject(r1)
                if (r2 == 0) goto L1f
                com.android.billingclient.api.e$b r3 = new com.android.billingclient.api.e$b
                r3.<init>(r2)
                r0.add(r3)
            L1f:
                int r1 = r1 + 1
                goto Lb
            L22:
                r4.f37702a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f37703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f37704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f37705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.android.billingclient.api.e.c f37706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.ArrayList f37707e;

        public d(org.json.JSONObject r5) throws org.json.JSONException {
                r4 = this;
                r4.<init>()
                java.lang.String r0 = "basePlanId"
                java.lang.String r1 = r5.optString(r0)
                r4.f37703a = r1
                java.lang.String r1 = "offerId"
                java.lang.String r1 = r5.optString(r1)
                boolean r2 = r1.isEmpty()
                r3 = 1
                if (r3 != r2) goto L19
                r1 = 0
            L19:
                r4.f37704b = r1
                java.lang.String r1 = "offerIdToken"
                java.lang.String r1 = r5.getString(r1)
                r4.f37705c = r1
                com.android.billingclient.api.e$c r1 = new com.android.billingclient.api.e$c
                java.lang.String r2 = "pricingPhases"
                org.json.JSONArray r2 = r5.getJSONArray(r2)
                r1.<init>(r2)
                r4.f37706d = r1
                java.lang.String r1 = "installmentPlanDetails"
                org.json.JSONObject r1 = r5.optJSONObject(r1)
                if (r1 != 0) goto L39
                goto L43
            L39:
                java.lang.String r2 = "commitmentPaymentsCount"
                r1.getInt(r2)
                java.lang.String r2 = "subsequentCommitmentPaymentsCount"
                r1.optInt(r2)
            L43:
                java.lang.String r1 = "transitionPlanDetails"
                org.json.JSONObject r1 = r5.optJSONObject(r1)
                if (r1 != 0) goto L4c
                goto L89
            L4c:
                java.lang.String r2 = "productId"
                r1.getString(r2)
                java.lang.String r2 = "title"
                r1.optString(r2)
                java.lang.String r2 = "name"
                r1.optString(r2)
                java.lang.String r2 = "description"
                r1.optString(r2)
                r1.optString(r0)
                java.lang.String r0 = "pricingPhase"
                org.json.JSONObject r0 = r1.optJSONObject(r0)
                if (r0 == 0) goto L89
                java.lang.String r1 = "billingPeriod"
                r0.optString(r1)
                java.lang.String r1 = "priceCurrencyCode"
                r0.optString(r1)
                java.lang.String r1 = "formattedPrice"
                r0.optString(r1)
                java.lang.String r1 = "priceAmountMicros"
                r0.optLong(r1)
                java.lang.String r1 = "recurrenceMode"
                r0.optInt(r1)
                java.lang.String r1 = "billingCycleCount"
                r0.optInt(r1)
            L89:
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.lang.String r1 = "offerTags"
                org.json.JSONArray r5 = r5.optJSONArray(r1)
                if (r5 == 0) goto La7
                r1 = 0
            L97:
                int r2 = r5.length()
                if (r1 >= r2) goto La7
                java.lang.String r2 = r5.getString(r1)
                r0.add(r2)
                int r1 = r1 + 1
                goto L97
            La7:
                r4.f37707e = r0
                return
        }
    }

    public e(java.lang.String r7) throws org.json.JSONException {
            r6 = this;
            r6.<init>()
            r6.f37678a = r7
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r7)
            r6.f37679b = r0
            java.lang.String r7 = "productId"
            java.lang.String r7 = r0.optString(r7)
            r6.f37680c = r7
            java.lang.String r1 = "type"
            java.lang.String r1 = r0.optString(r1)
            r6.f37681d = r1
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 != 0) goto Le3
            boolean r7 = android.text.TextUtils.isEmpty(r1)
            if (r7 != 0) goto Ldb
            java.lang.String r7 = "title"
            java.lang.String r7 = r0.optString(r7)
            r6.f37682e = r7
            java.lang.String r7 = "name"
            java.lang.String r7 = r0.optString(r7)
            r6.f37683f = r7
            java.lang.String r7 = "description"
            java.lang.String r7 = r0.optString(r7)
            r6.f37684g = r7
            java.lang.String r7 = "packageDisplayName"
            r0.optString(r7)
            java.lang.String r7 = "iconUrl"
            r0.optString(r7)
            java.lang.String r7 = "skuDetailsToken"
            java.lang.String r7 = r0.optString(r7)
            r6.f37685h = r7
            java.lang.String r7 = "serializedDocid"
            java.lang.String r7 = r0.optString(r7)
            r6.f37686i = r7
            java.lang.String r7 = "subscriptionOfferDetails"
            org.json.JSONArray r7 = r0.optJSONArray(r7)
            r0 = 0
            r2 = 0
            if (r7 == 0) goto L82
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r3 = r2
        L6a:
            int r4 = r7.length()
            if (r3 >= r4) goto L7f
            com.android.billingclient.api.e$d r4 = new com.android.billingclient.api.e$d
            org.json.JSONObject r5 = r7.getJSONObject(r3)
            r4.<init>(r5)
            r1.add(r4)
            int r3 = r3 + 1
            goto L6a
        L7f:
            r6.f37687j = r1
            goto L9c
        L82:
            java.lang.String r7 = "subs"
            boolean r7 = r1.equals(r7)
            if (r7 != 0) goto L95
            java.lang.String r7 = "play_pass_subs"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L93
            goto L95
        L93:
            r7 = r0
            goto L9a
        L95:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L9a:
            r6.f37687j = r7
        L9c:
            org.json.JSONObject r7 = r6.f37679b
            java.lang.String r1 = "oneTimePurchaseOfferDetails"
            org.json.JSONObject r7 = r7.optJSONObject(r1)
            org.json.JSONObject r1 = r6.f37679b
            java.lang.String r3 = "oneTimePurchaseOfferDetailsList"
            org.json.JSONArray r1 = r1.optJSONArray(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r1 == 0) goto Lcb
        Lb3:
            int r7 = r1.length()
            if (r2 >= r7) goto Lc8
            com.android.billingclient.api.e$a r7 = new com.android.billingclient.api.e$a
            org.json.JSONObject r0 = r1.getJSONObject(r2)
            r7.<init>(r0)
            r3.add(r7)
            int r2 = r2 + 1
            goto Lb3
        Lc8:
            r6.f37688k = r3
            return
        Lcb:
            if (r7 == 0) goto Ld8
            com.android.billingclient.api.e$a r0 = new com.android.billingclient.api.e$a
            r0.<init>(r7)
            r3.add(r0)
            r6.f37688k = r3
            return
        Ld8:
            r6.f37688k = r0
            return
        Ldb:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Product type cannot be empty."
            r6.<init>(r7)
            throw r6
        Le3:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Product id cannot be empty."
            r6.<init>(r7)
            throw r6
    }

    public final com.android.billingclient.api.e.a a() {
            r1 = this;
            java.util.ArrayList r1 = r1.f37688k
            if (r1 == 0) goto L12
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L12
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.android.billingclient.api.e$a r1 = (com.android.billingclient.api.e.a) r1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.android.billingclient.api.e
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.android.billingclient.api.e r2 = (com.android.billingclient.api.e) r2
            java.lang.String r1 = r1.f37678a
            java.lang.String r2 = r2.f37678a
            boolean r1 = android.text.TextUtils.equals(r1, r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f37678a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r6 = this;
            org.json.JSONObject r0 = r6.f37679b
            java.lang.String r0 = r0.toString()
            java.util.ArrayList r1 = r6.f37687j
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ProductDetails{jsonString='"
            r2.<init>(r3)
            java.lang.String r3 = r6.f37678a
            java.lang.String r4 = "', parsedJson="
            java.lang.String r5 = ", productId='"
            G4.A.c(r2, r3, r4, r0, r5)
            java.lang.String r0 = r6.f37680c
            r2.append(r0)
            java.lang.String r0 = "', productType='"
            r2.append(r0)
            java.lang.String r0 = r6.f37681d
            r2.append(r0)
            java.lang.String r0 = "', title='"
            r2.append(r0)
            java.lang.String r0 = r6.f37682e
            r2.append(r0)
            java.lang.String r0 = "', productDetailsToken='"
            r2.append(r0)
            java.lang.String r6 = r6.f37685h
            java.lang.String r0 = "', subscriptionOfferDetails="
            java.lang.String r3 = "}"
            java.lang.String r6 = I3.C1283d.e(r2, r6, r0, r1, r3)
            return r6
    }
}
