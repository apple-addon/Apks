package com.android.billingclient.api;

import G4.A;
import I3.C1283d;
import android.text.TextUtils;
import com.apple.mediaservices.amskit.AMSException;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f37679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f37684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f37685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f37686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f37687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f37688k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f37690b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f37691c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f37692d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f37693e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f37694f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final j f37695g;

        public a(JSONObject jSONObject) throws JSONException {
            this.f37689a = jSONObject.optString("formattedPrice");
            this.f37690b = jSONObject.optLong("priceAmountMicros");
            this.f37691c = jSONObject.optString("priceCurrencyCode");
            String strOptString = jSONObject.optString("offerIdToken");
            j jVar = null;
            this.f37692d = true == strOptString.isEmpty() ? null : strOptString;
            jSONObject.optString("offerId").getClass();
            jSONObject.optString("purchaseOptionId").getClass();
            jSONObject.optInt("offerType");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("offerTags");
            this.f37693e = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    this.f37693e.add(jSONArrayOptJSONArray.getString(i10));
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
            this.f37694f = jSONObject.optString("serializedDocid");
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
                jVar = new j();
                jSONObjectOptJSONObject7.getString("type");
            }
            this.f37695g = jVar;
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f37697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f37698c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f37699d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f37700e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f37701f;

        public b(JSONObject jSONObject) {
            this.f37699d = jSONObject.optString("billingPeriod");
            this.f37698c = jSONObject.optString("priceCurrencyCode");
            this.f37696a = jSONObject.optString("formattedPrice");
            this.f37697b = jSONObject.optLong("priceAmountMicros");
            this.f37701f = jSONObject.optInt("recurrenceMode");
            this.f37700e = jSONObject.optInt("billingCycleCount");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f37702a;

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
            this.f37702a = arrayList;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37704b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f37705c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f37706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f37707e;

        public d(JSONObject jSONObject) throws JSONException {
            this.f37703a = jSONObject.optString("basePlanId");
            String strOptString = jSONObject.optString("offerId");
            this.f37704b = true == strOptString.isEmpty() ? null : strOptString;
            this.f37705c = jSONObject.getString("offerIdToken");
            this.f37706d = new c(jSONObject.getJSONArray("pricingPhases"));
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
            this.f37707e = arrayList;
        }
    }

    public e(String str) throws JSONException {
        this.f37678a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f37679b = jSONObject;
        String strOptString = jSONObject.optString("productId");
        this.f37680c = strOptString;
        String strOptString2 = jSONObject.optString("type");
        this.f37681d = strOptString2;
        if (TextUtils.isEmpty(strOptString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
        this.f37682e = jSONObject.optString("title");
        this.f37683f = jSONObject.optString("name");
        this.f37684g = jSONObject.optString(AMSException.ErrorDescription);
        jSONObject.optString("packageDisplayName");
        jSONObject.optString("iconUrl");
        this.f37685h = jSONObject.optString("skuDetailsToken");
        this.f37686i = jSONObject.optString("serializedDocid");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                arrayList.add(new d(jSONArrayOptJSONArray.getJSONObject(i10)));
            }
            this.f37687j = arrayList;
        } else {
            this.f37687j = (strOptString2.equals("subs") || strOptString2.equals("play_pass_subs")) ? new ArrayList() : null;
        }
        JSONObject jSONObjectOptJSONObject = this.f37679b.optJSONObject("oneTimePurchaseOfferDetails");
        JSONArray jSONArrayOptJSONArray2 = this.f37679b.optJSONArray("oneTimePurchaseOfferDetailsList");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray2 != null) {
            for (int i11 = 0; i11 < jSONArrayOptJSONArray2.length(); i11++) {
                arrayList2.add(new a(jSONArrayOptJSONArray2.getJSONObject(i11)));
            }
            this.f37688k = arrayList2;
            return;
        }
        if (jSONObjectOptJSONObject == null) {
            this.f37688k = null;
        } else {
            arrayList2.add(new a(jSONObjectOptJSONObject));
            this.f37688k = arrayList2;
        }
    }

    public final a a() {
        ArrayList arrayList = this.f37688k;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (a) arrayList.get(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return TextUtils.equals(this.f37678a, ((e) obj).f37678a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f37678a.hashCode();
    }

    public final String toString() {
        String string = this.f37679b.toString();
        String strValueOf = String.valueOf(this.f37687j);
        StringBuilder sb2 = new StringBuilder("ProductDetails{jsonString='");
        A.c(sb2, this.f37678a, "', parsedJson=", string, ", productId='");
        sb2.append(this.f37680c);
        sb2.append("', productType='");
        sb2.append(this.f37681d);
        sb2.append("', title='");
        sb2.append(this.f37682e);
        sb2.append("', productDetailsToken='");
        return C1283d.e(sb2, this.f37685h, "', subscriptionOfferDetails=", strValueOf, "}");
    }
}
