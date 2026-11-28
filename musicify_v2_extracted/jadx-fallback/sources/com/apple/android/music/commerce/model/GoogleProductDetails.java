package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010\u001fJ\u0011\u0010&\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u0004\u0018\u00010.2\b\u0010-\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\nJ\u0017\u00103\u001a\u00020!2\u0006\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020!H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u00020.H\u0002¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u00020!2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010<\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b=\u0010>J\u0011\u0010?\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\bA\u0010@J\u0013\u0010B\u001a\u00020\b*\u00020.H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020\u0002H\u0002¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010K\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010<\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010L¨\u0006U"}, d2 = {"Lcom/apple/android/music/commerce/model/GoogleProductDetails;", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "Lcom/android/billingclient/api/e;", "productDetails", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "commerceOffer", "<init>", "(Lcom/android/billingclient/api/e;Lcom/apple/android/music/commerce/model/CommerceOffer;)V", "", "getTitle", "()Ljava/lang/String;", "getType", "getDescription", "getFreeTrialPeriod", "getIconUrl", "getOriginalPriceFormatted", "getIntroPriceFormatted", "getIntorPricePeriodISO", "getOriginalJson", "getOriginalPrice", "getPriceFormatTemplate", "getPriceCurrencyCode", "getLocalizedIntroOfferPeriod", "getId", "", "getIntroPriceMicroUnits", "()Ljava/lang/Long;", "getOriginalPriceMicroUnits", "getSku", "", "isSelectedSku", "()Z", "selected", "", "setSelectedSku", "(Z)V", "isStudent", "isFamily", "getBuyParams", "", "getProrationMode", "()I", "Lcom/apple/android/music/commerce/model/OfferType;", "getOfferType", "()Lcom/apple/android/music/commerce/model/OfferType;", "developerDeterminedofferTag", "Lcom/android/billingclient/api/e$d;", "offerToPresentToUser", "(Ljava/lang/String;)Lcom/android/billingclient/api/e$d;", "toString", "externalOfferId", "setExternalOfferId", "(Ljava/lang/String;)V", "getExternalOfferId", "parseOfferDetails", "()V", "offer", "Lcom/android/billingclient/api/e$b;", "getLeastPricedPricingPhaseInOffer", "(Lcom/android/billingclient/api/e$d;)Lcom/android/billingclient/api/e$b;", "developerDeterminedOfferTag", "populateDeveloperDeterminedoffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Ljava/lang/String;)V", "pricingPhaseToPresentToUser", "()Lcom/android/billingclient/api/e$b;", "pricingPhaseAfterTrial", "toString1", "(Lcom/android/billingclient/api/e$d;)Ljava/lang/String;", "details", "buildProductDetailsJson", "(Lcom/android/billingclient/api/e;)Ljava/lang/String;", "Lcom/android/billingclient/api/e;", "getProductDetails", "()Lcom/android/billingclient/api/e;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "TAG", "Ljava/lang/String;", "basePlan", "Lcom/android/billingclient/api/e$d;", "developerDeterminedOffer", "leastPricedOffer", "leastPricedOfferPhase", "Lcom/android/billingclient/api/e$b;", "isSelected", "Z", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleProductDetails implements com.apple.android.music.commerce.model.FuseSkuDetails {
    private final java.lang.String TAG;
    private com.android.billingclient.api.e.d basePlan;
    private final com.apple.android.music.commerce.model.CommerceOffer commerceOffer;
    private com.android.billingclient.api.e.d developerDeterminedOffer;
    private java.lang.String developerDeterminedOfferTag;
    private boolean isSelected;
    private com.android.billingclient.api.e.d leastPricedOffer;
    private com.android.billingclient.api.e.b leastPricedOfferPhase;
    private final com.android.billingclient.api.e productDetails;

    public GoogleProductDetails(com.android.billingclient.api.e r2, com.apple.android.music.commerce.model.CommerceOffer r3) {
            r1 = this;
            java.lang.String r0 = "productDetails"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.productDetails = r2
            r1.commerceOffer = r3
            java.lang.String r2 = "GoogleProductDetails"
            r1.TAG = r2
            r1.parseOfferDetails()
            return
    }

    private final java.lang.String buildProductDetailsJson(com.android.billingclient.api.e r3) {
            r2 = this;
            gk.z r2 = new gk.z
            r2.<init>()
            java.lang.String r0 = r3.f37680c
            java.lang.String r1 = "productId"
            E1.M.q(r2, r1, r0)
            java.lang.String r0 = "type"
            java.lang.String r1 = r3.f37681d
            E1.M.q(r2, r0, r1)
            java.lang.String r0 = "title"
            java.lang.String r1 = r3.f37682e
            E1.M.q(r2, r0, r1)
            java.lang.String r0 = "name"
            java.lang.String r1 = r3.f37683f
            E1.M.q(r2, r0, r1)
            java.lang.String r0 = "description"
            java.lang.String r1 = r3.f37684g
            E1.M.q(r2, r0, r1)
            com.android.billingclient.api.e$a r0 = r3.a()
            if (r0 == 0) goto L3f
            gk.z r1 = new gk.z
            r1.<init>()
            buildProductDetailsJson$lambda$12$lambda$3$lambda$2(r0, r1)
            gk.y r0 = r1.a()
            java.lang.String r1 = "oneTimePurchaseOfferDetails"
            r2.b(r0, r1)
        L3f:
            java.util.ArrayList r3 = r3.f37687j
            if (r3 == 0) goto L5a
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L5a
            gk.e r0 = new gk.e
            r0.<init>()
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10(r3, r0)
            gk.d r3 = r0.b()
            java.lang.String r0 = "subscriptionOfferDetails"
            r2.b(r3, r0)
        L5a:
            gk.y r2 = r2.a()
            java.lang.String r2 = r2.toString()
            return r2
    }

    private static final kotlin.Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10(java.util.List r2, gk.e r3) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Lb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r2.next()
            com.android.billingclient.api.e$d r0 = (com.android.billingclient.api.e.d) r0
            gk.z r1 = new gk.z
            r1.<init>()
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(r0, r1)
            gk.y r0 = r1.a()
            r3.a(r0)
            goto Lb
        L27:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(com.android.billingclient.api.e.d r2, gk.z r3) {
            java.lang.String r0 = "$this$addJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r2.f37703a
            java.lang.String r1 = "basePlanId"
            E1.M.q(r3, r1, r0)
            java.lang.String r0 = "offerToken"
            java.lang.String r1 = r2.f37705c
            E1.M.q(r3, r0, r1)
            java.lang.String r0 = r2.f37704b
            if (r0 == 0) goto L1c
            java.lang.String r1 = "offerId"
            E1.M.q(r3, r1, r0)
        L1c:
            gk.e r0 = new gk.e
            r0.<init>()
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(r2, r0)
            gk.d r2 = r0.b()
            java.lang.String r0 = "pricingPhases"
            r3.b(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(com.android.billingclient.api.e.d r2, gk.e r3) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r3, r0)
            com.android.billingclient.api.e$c r2 = r2.f37706d
            java.util.ArrayList r2 = r2.f37702a
            java.lang.String r0 = "getPricingPhaseList(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.util.Iterator r2 = r2.iterator()
        L12:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r2.next()
            com.android.billingclient.api.e$b r0 = (com.android.billingclient.api.e.b) r0
            gk.z r1 = new gk.z
            r1.<init>()
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(r0, r1)
            gk.y r0 = r1.a()
            r3.a(r0)
            goto L12
        L2e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(com.android.billingclient.api.e.b r2, gk.z r3) {
            java.lang.String r0 = "$this$addJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r2.f37699d
            java.lang.String r1 = "billingPeriod"
            E1.M.q(r3, r1, r0)
            java.lang.String r0 = "priceCurrencyCode"
            java.lang.String r1 = r2.f37698c
            E1.M.q(r3, r0, r1)
            java.lang.String r0 = "formattedPrice"
            java.lang.String r1 = r2.f37696a
            E1.M.q(r3, r0, r1)
            long r0 = r2.f37697b
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            gk.B r0 = gk.m.b(r0)
            java.lang.String r1 = "priceAmountMicros"
            r3.b(r0, r1)
            int r0 = r2.f37701f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            gk.B r0 = gk.m.b(r0)
            java.lang.String r1 = "recurrenceMode"
            r3.b(r0, r1)
            int r2 = r2.f37700e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            gk.B r2 = gk.m.b(r2)
            java.lang.String r0 = "billingCycleCount"
            r3.b(r2, r0)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private static final kotlin.Unit buildProductDetailsJson$lambda$12$lambda$3$lambda$2(com.android.billingclient.api.e.a r2, gk.z r3) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = r2.f37689a
            java.lang.String r1 = "formattedPrice"
            E1.M.q(r3, r1, r0)
            long r0 = r2.f37690b
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            gk.B r0 = gk.m.b(r0)
            java.lang.String r1 = "priceAmountMicros"
            r3.b(r0, r1)
            java.lang.String r0 = "priceCurrencyCode"
            java.lang.String r2 = r2.f37691c
            E1.M.q(r3, r0, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    private final com.android.billingclient.api.e.b getLeastPricedPricingPhaseInOffer(com.android.billingclient.api.e.d r7) {
            r6 = this;
            com.android.billingclient.api.e$c r6 = r7.f37706d
            java.util.ArrayList r6 = r6.f37702a
            java.util.Iterator r6 = r6.iterator()
            r7 = 0
            r0 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        Le:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L23
            java.lang.Object r2 = r6.next()
            com.android.billingclient.api.e$b r2 = (com.android.billingclient.api.e.b) r2
            long r3 = r2.f37697b
            int r5 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r5 >= 0) goto Le
            r7 = r2
            r0 = r3
            goto Le
        L23:
            return r7
    }

    private final void parseOfferDetails() {
            r9 = this;
            com.android.billingclient.api.e r0 = r9.productDetails
            java.util.ArrayList r0 = r0.f37687j
            if (r0 == 0) goto L66
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Ld
            goto L66
        Ld:
            int r1 = r0.size()
            if (r1 <= 0) goto L66
            java.util.Iterator r0 = r0.iterator()
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L1c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r0.next()
            com.android.billingclient.api.e$d r3 = (com.android.billingclient.api.e.d) r3
            java.lang.String r4 = r3.f37704b
            com.android.billingclient.api.e$c r5 = r3.f37706d
            if (r4 != 0) goto L3c
            java.util.ArrayList r4 = r5.f37702a
            int r4 = r4.size()
            r6 = 1
            if (r4 != r6) goto L3c
            r9.toString1(r3)
            r9.basePlan = r3
        L3c:
            java.util.ArrayList r4 = r3.f37707e
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L62
            java.util.ArrayList r4 = r5.f37702a
            java.util.Iterator r4 = r4.iterator()
        L4a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L1c
            java.lang.Object r5 = r4.next()
            com.android.billingclient.api.e$b r5 = (com.android.billingclient.api.e.b) r5
            long r6 = r5.f37697b
            int r8 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r8 >= 0) goto L4a
            r9.leastPricedOfferPhase = r5
            r9.leastPricedOffer = r3
            r1 = r6
            goto L4a
        L62:
            r9.toString1(r3)
            goto L1c
        L66:
            com.apple.android.music.commerce.model.CommerceOffer r0 = r9.commerceOffer
            java.lang.String r1 = r9.developerDeterminedOfferTag
            r9.populateDeveloperDeterminedoffer(r0, r1)
            com.android.billingclient.api.e$d r0 = r9.leastPricedOffer
            if (r0 == 0) goto L74
            r9.toString1(r0)
        L74:
            return
    }

    private final void populateDeveloperDeterminedoffer(com.apple.android.music.commerce.model.CommerceOffer r4, java.lang.String r5) {
            r3 = this;
            com.android.billingclient.api.e r4 = r3.productDetails
            java.util.ArrayList r4 = r4.f37687j
            if (r4 == 0) goto L40
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Ld
            goto L40
        Ld:
            int r0 = r4.size()
            if (r0 <= 0) goto L40
            java.util.Iterator r4 = r4.iterator()
        L17:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r0 = r4.next()
            com.android.billingclient.api.e$d r0 = (com.android.billingclient.api.e.d) r0
            if (r5 == 0) goto L17
            java.util.ArrayList r1 = r0.f37707e
            java.lang.String r2 = "getOfferTags(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L17
            java.util.ArrayList r1 = r0.f37707e
            boolean r2 = r1.contains(r5)
            if (r2 == 0) goto L17
            java.util.Objects.toString(r1)
            r3.developerDeterminedOffer = r0
            goto L17
        L40:
            return
    }

    private final com.android.billingclient.api.e.b pricingPhaseAfterTrial() {
            r1 = this;
            com.android.billingclient.api.e$d r1 = r1.basePlan
            if (r1 == 0) goto L14
            com.android.billingclient.api.e$c r1 = r1.f37706d
            if (r1 == 0) goto L14
            java.util.ArrayList r1 = r1.f37702a
            if (r1 == 0) goto L14
            r0 = 0
            java.lang.Object r1 = r1.get(r0)
            com.android.billingclient.api.e$b r1 = (com.android.billingclient.api.e.b) r1
            return r1
        L14:
            r1 = 0
            return r1
    }

    private final com.android.billingclient.api.e.b pricingPhaseToPresentToUser() {
            r1 = this;
            java.lang.String r0 = r1.developerDeterminedOfferTag
            com.android.billingclient.api.e$d r0 = r1.offerToPresentToUser(r0)
            if (r0 == 0) goto Ld
            com.android.billingclient.api.e$b r1 = r1.getLeastPricedPricingPhaseInOffer(r0)
            return r1
        Ld:
            r1 = 0
            return r1
    }

    private final java.lang.String toString1(com.android.billingclient.api.e.d r4) {
            r3 = this;
            com.android.billingclient.api.e$c r3 = r4.f37706d
            java.util.ArrayList r3 = r3.f37702a
            java.lang.String r0 = "getPricingPhaseList(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            java.util.Iterator r3 = r3.iterator()
            java.lang.String r0 = ""
        Lf:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r3.next()
            com.android.billingclient.api.e$b r1 = (com.android.billingclient.api.e.b) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = "PricingPhase: "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            goto Lf
        L30:
            java.util.ArrayList r3 = r4.f37707e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\nSubscriptionOfferDetails(offerTags="
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = ", offerToken="
            r1.append(r3)
            java.lang.String r3 = r4.f37705c
            r1.append(r3)
            java.lang.String r3 = ", offerId="
            r1.append(r3)
            java.lang.String r3 = r4.f37704b
            r1.append(r3)
            java.lang.String r3 = ", basePlanId="
            r1.append(r3)
            java.lang.String r3 = r4.f37703a
            r1.append(r3)
            java.lang.String r3 = ", phases=$ phases="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ", pricingPhaseList="
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = ")\n"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getBuyParams() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getBuyParams()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getDescription() {
            r1 = this;
            com.android.billingclient.api.e r1 = r1.productDetails
            java.lang.String r1 = r1.f37684g
            java.lang.String r0 = "getDescription(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getExternalOfferId() {
            r0 = this;
            java.lang.String r0 = r0.developerDeterminedOfferTag
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getFreeTrialPeriod() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getLocalizedIntroOfferPeriod()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getIconUrl() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getId() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getId()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getIntorPricePeriodISO() {
            r0 = this;
            com.android.billingclient.api.e$b r0 = r0.pricingPhaseToPresentToUser()
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.f37699d
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getIntroPriceFormatted() {
            r0 = this;
            com.android.billingclient.api.e$b r0 = r0.pricingPhaseToPresentToUser()
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.f37696a
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.Long getIntroPriceMicroUnits() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getLocalizedIntroOfferPeriod() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getLocalizedIntroOfferPeriod()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public com.apple.android.music.commerce.model.OfferType getOfferType() {
            r1 = this;
            com.apple.android.music.commerce.model.OfferType$Companion r0 = com.apple.android.music.commerce.model.OfferType.Companion
            com.apple.android.music.commerce.model.CommerceOffer r1 = r1.commerceOffer
            if (r1 == 0) goto Lb
            int r1 = r1.getOfferType()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            com.apple.android.music.commerce.model.OfferType r1 = r0.getOffer(r1)
            return r1
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getOriginalJson() {
            r3 = this;
            r0 = 0
            java.lang.Class<com.android.billingclient.api.e> r1 = com.android.billingclient.api.e.class
            java.lang.String r2 = "a"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.Exception -> L1b
            r2 = 1
            r1.setAccessible(r2)     // Catch: java.lang.Exception -> L1b
            com.android.billingclient.api.e r2 = r3.productDetails     // Catch: java.lang.Exception -> L1b
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Exception -> L1b
            boolean r2 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L1b
            if (r2 == 0) goto L1a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L1b
            return r1
        L1a:
            return r0
        L1b:
            com.android.billingclient.api.e r1 = r3.productDetails     // Catch: java.lang.Exception -> L22
            java.lang.String r0 = r3.buildProductDetailsJson(r1)     // Catch: java.lang.Exception -> L22
            goto L26
        L22:
            r3 = move-exception
            r3.getMessage()
        L26:
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getOriginalPrice() {
            r0 = this;
            com.android.billingclient.api.e$b r0 = r0.pricingPhaseAfterTrial()
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.f37696a
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getOriginalPriceFormatted() {
            r0 = this;
            com.android.billingclient.api.e r0 = r0.productDetails
            java.lang.String r0 = r0.f37684g
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.Long getOriginalPriceMicroUnits() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getPriceCurrencyCode() {
            r0 = this;
            com.android.billingclient.api.e$b r0 = r0.pricingPhaseToPresentToUser()
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.f37698c
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getPriceFormatTemplate() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.getPriceForDisplayTemplate()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final com.android.billingclient.api.e getProductDetails() {
            r0 = this;
            com.android.billingclient.api.e r0 = r0.productDetails
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public int getProrationMode() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            int r0 = r0.getReplacementMode()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getSku() {
            r0 = this;
            com.android.billingclient.api.e r0 = r0.productDetails
            java.lang.String r0 = r0.f37680c
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getTitle() {
            r1 = this;
            com.android.billingclient.api.e r1 = r1.productDetails
            java.lang.String r1 = r1.f37682e
            java.lang.String r0 = "getTitle(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public java.lang.String getType() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public boolean isFamily() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            boolean r0 = r0.isFamily()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public boolean isSelectedSku() {
            r0 = this;
            boolean r0 = r0.isSelected
            return r0
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public boolean isStudent() {
            r0 = this;
            com.apple.android.music.commerce.model.CommerceOffer r0 = r0.commerceOffer
            if (r0 == 0) goto L9
            boolean r0 = r0.isStudent()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final com.android.billingclient.api.e.d offerToPresentToUser(java.lang.String r2) {
            r1 = this;
            com.android.billingclient.api.e$d r0 = r1.developerDeterminedOffer
            java.util.Objects.toString(r0)
            com.android.billingclient.api.e$d r0 = r1.developerDeterminedOffer
            if (r0 != 0) goto L10
            if (r2 == 0) goto L10
            com.apple.android.music.commerce.model.CommerceOffer r0 = r1.commerceOffer
            r1.populateDeveloperDeterminedoffer(r0, r2)
        L10:
            com.android.billingclient.api.e$d r2 = r1.developerDeterminedOffer
            if (r2 != 0) goto L1b
            com.android.billingclient.api.e$d r2 = r1.leastPricedOffer
            if (r2 != 0) goto L1b
            com.android.billingclient.api.e$d r1 = r1.basePlan
            return r1
        L1b:
            return r2
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public void setExternalOfferId(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "externalOfferId"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.developerDeterminedOfferTag = r2
            return
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public void setSelectedSku(boolean r1) {
            r0 = this;
            r0.isSelected = r1
            return
    }

    public java.lang.String toString() {
            r4 = this;
            com.android.billingclient.api.e r0 = r4.productDetails
            com.apple.android.music.commerce.model.CommerceOffer r1 = r4.commerceOffer
            boolean r4 = r4.isSelected
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "GoogleProductDetails(productDetails="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", commerceOffer="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", isSelected="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.C1340h.b(r2, r4, r0)
            return r4
    }
}
