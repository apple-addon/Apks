package com.android.billingclient.api;

import android.text.TextUtils;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p134G4.C1505A;
import p174I3.C2212d;

/* JADX INFO: renamed from: com.android.billingclient.api.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10477e {

    /* JADX INFO: renamed from: a */
    public final String f38269a;

    /* JADX INFO: renamed from: b */
    public final JSONObject f38270b;

    /* JADX INFO: renamed from: c */
    public final String f38271c;

    /* JADX INFO: renamed from: d */
    public final String f38272d;

    /* JADX INFO: renamed from: e */
    public final String f38273e;

    /* JADX INFO: renamed from: f */
    public final String f38274f;

    /* JADX INFO: renamed from: g */
    public final String f38275g;

    /* JADX INFO: renamed from: h */
    public final String f38276h;

    /* JADX INFO: renamed from: i */
    public final String f38277i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f38278j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f38279k;

    /* JADX INFO: renamed from: com.android.billingclient.api.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f38280a;

        /* JADX INFO: renamed from: b */
        public final long f38281b;

        /* JADX INFO: renamed from: c */
        public final String f38282c;

        /* JADX INFO: renamed from: d */
        public final String f38283d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f38284e;

        /* JADX INFO: renamed from: f */
        public final String f38285f;

        /* JADX INFO: renamed from: g */
        public final C10482j f38286g;

        public a(JSONObject jSONObject) throws JSONException {
            this.f38280a = jSONObject.optString("formattedPrice");
            this.f38281b = jSONObject.optLong("priceAmountMicros");
            this.f38282c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            C10482j c10482j = null;
            this.f38283d = true == strOptString.isEmpty() ? null : strOptString;
            jSONObject.optString("offerId").getClass();
            jSONObject.optString("purchaseOptionId").getClass();
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f38284e = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f38284e.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            if (jSONObject.has("fullPriceMicros")) {
                jSONObject.optLong("fullPriceMicros");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has("percentageDiscount")) {
                    jSONObjectOptJSONObject.optInt("percentageDiscount");
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("discountAmount");
                if (jSONObjectOptJSONObject2 != null) {
                    jSONObjectOptJSONObject2.optString("formattedDiscountAmount");
                    jSONObjectOptJSONObject2.optLong("discountAmountMicros");
                    jSONObjectOptJSONObject2.optString("discountAmountCurrencyCode");
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("validTimeWindow");
            if (jSONObjectOptJSONObject3 != null) {
                if (jSONObjectOptJSONObject3.has("startTimeMillis")) {
                    jSONObjectOptJSONObject3.optLong("startTimeMillis");
                }
                if (jSONObjectOptJSONObject3.has("endTimeMillis")) {
                    jSONObjectOptJSONObject3.optLong("endTimeMillis");
                }
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("limitedQuantityInfo");
            if (jSONObjectOptJSONObject4 != null) {
                jSONObjectOptJSONObject4.getInt("maximumQuantity");
                jSONObjectOptJSONObject4.getInt("remainingQuantity");
            }
            this.f38285f = jSONObject.optString("serializedDocid");
            JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("preorderDetails");
            if (jSONObjectOptJSONObject5 != null) {
                jSONObjectOptJSONObject5.getLong("preorderReleaseTimeMillis");
                jSONObjectOptJSONObject5.getLong("preorderPresaleEndTimeMillis");
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("rentalDetails");
            if (jSONObjectOptJSONObject6 != null) {
                jSONObjectOptJSONObject6.getString("rentalPeriod");
                jSONObjectOptJSONObject6.optString("rentalExpirationPeriod").getClass();
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("autoPayDetails");
            if (jSONObjectOptJSONObject7 != null) {
                c10482j = new C10482j();
                jSONObjectOptJSONObject7.getString("type");
            }
            this.f38286g = c10482j;
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pricingPhases");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                JSONObject jSONObjectOptJSONObject8 = jSONArrayOptJSONArray2.optJSONObject(i11);
                if (jSONObjectOptJSONObject8 != null) {
                    arrayList.add(new b(jSONObjectOptJSONObject8));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f38287a;

        /* JADX INFO: renamed from: b */
        public final long f38288b;

        /* JADX INFO: renamed from: c */
        public final String f38289c;

        /* JADX INFO: renamed from: d */
        public final String f38290d;

        /* JADX INFO: renamed from: e */
        public final int f38291e;

        /* JADX INFO: renamed from: f */
        public final int f38292f;

        public b(JSONObject jSONObject) {
            this.f38290d = jSONObject.optString("billingPeriod");
            this.f38289c = jSONObject.optString("priceCurrencyCode");
            this.f38287a = jSONObject.optString("formattedPrice");
            this.f38288b = jSONObject.optLong("priceAmountMicros");
            this.f38292f = jSONObject.optInt("recurrenceMode");
            this.f38291e = jSONObject.optInt("billingCycleCount");
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final ArrayList f38293a;

        public c(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(new b(jSONObjectOptJSONObject));
                    }
                }
            }
            this.f38293a = arrayList;
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final String f38294a;

        /* JADX INFO: renamed from: b */
        public final String f38295b;

        /* JADX INFO: renamed from: c */
        public final String f38296c;

        /* JADX INFO: renamed from: d */
        public final c f38297d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f38298e;

        public d(JSONObject jSONObject) throws JSONException {
            this.f38294a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f38295b = true == strOptString.isEmpty() ? null : strOptString;
            this.f38296c = jSONObject.getString("offerIdToken");
            this.f38297d = new c(jSONObject.getJSONArray("pricingPhases"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.getInt("commitmentPaymentsCount");
                jSONObjectOptJSONObject.optInt("subsequentCommitmentPaymentsCount");
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("transitionPlanDetails");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.getString("productId");
                jSONObjectOptJSONObject2.optString("title");
                jSONObjectOptJSONObject2.optString("name");
                jSONObjectOptJSONObject2.optString(AMSException.ErrorDescription);
                jSONObjectOptJSONObject2.optString("basePlanId");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("pricingPhase");
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject3.optString("billingPeriod");
                    jSONObjectOptJSONObject3.optString("priceCurrencyCode");
                    jSONObjectOptJSONObject3.optString("formattedPrice");
                    jSONObjectOptJSONObject3.optLong("priceAmountMicros");
                    jSONObjectOptJSONObject3.optInt("recurrenceMode");
                    jSONObjectOptJSONObject3.optInt("billingCycleCount");
                }
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    arrayList.add(jSONArrayOptJSONArray.getString(i10));
                }
            }
            this.f38298e = arrayList;
        }
    }

    public C10477e(String str) throws JSONException {
        this.f38269a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f38270b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f38271c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f38272d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f38273e = jSONObject.optString("title");
        this.f38274f = jSONObject.optString("name");
        this.f38275g = jSONObject.optString(AMSException.ErrorDescription);
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f38276h = jSONObject.optString("skuDetailsToken");
        this.f38277i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new d(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f38278j = arrayList;
        } else {
            this.f38278j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f38270b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f38270b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new a(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f38279k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f38279k = null;
        } else {
            arrayList2.add(new a(jSONObjectOptJSONObject));
            this.f38279k = arrayList2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m15039a() {
        ArrayList arrayList = this.f38279k;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (a) arrayList.get(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10477e) {
            return TextUtils.equals(this.f38269a, ((C10477e) obj).f38269a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f38269a.hashCode();
    }

    public final String toString() {
        String string = this.f38270b.toString();
        String strValueOf = String.valueOf(this.f38278j);
        StringBuilder sb2 = new StringBuilder("ProductDetails{jsonString='");
        C1505A.m2596c(sb2, this.f38269a, "', parsedJson=", string, ", productId='");
        sb2.append(this.f38271c);
        sb2.append("', productType='");
        sb2.append(this.f38272d);
        sb2.append("', title='");
        sb2.append(this.f38273e);
        sb2.append("', productDetailsToken='");
        return C2212d.m3578e(sb2, this.f38276h, "', subscriptionOfferDetails=", strValueOf, "}");
    }
}
