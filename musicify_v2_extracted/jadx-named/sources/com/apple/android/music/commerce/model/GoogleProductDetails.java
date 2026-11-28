package com.apple.android.music.commerce.model;

import ai.C8538o;
import com.android.billingclient.api.C10477e;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p195J3.C2501h;
import p660gk.C18810e;
import p660gk.C18818m;
import p660gk.C18831z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010\u001fJ\u0011\u0010&\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u0004\u0018\u00010.2\b\u0010-\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\nJ\u0017\u00103\u001a\u00020!2\u0006\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020!H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u00020.H\u0002¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u00020!2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010<\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b=\u0010>J\u0011\u0010?\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\bA\u0010@J\u0013\u0010B\u001a\u00020\b*\u00020.H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020\u0002H\u0002¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010K\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010<\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010L¨\u0006U"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/GoogleProductDetails;", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "Lcom/android/billingclient/api/e;", "productDetails", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "commerceOffer", "<init>", "(Lcom/android/billingclient/api/e;Lcom/apple/android/music/commerce/model/CommerceOffer;)V", "", "getTitle", "()Ljava/lang/String;", "getType", "getDescription", "getFreeTrialPeriod", "getIconUrl", "getOriginalPriceFormatted", "getIntroPriceFormatted", "getIntorPricePeriodISO", "getOriginalJson", "getOriginalPrice", "getPriceFormatTemplate", "getPriceCurrencyCode", "getLocalizedIntroOfferPeriod", "getId", "", "getIntroPriceMicroUnits", "()Ljava/lang/Long;", "getOriginalPriceMicroUnits", "getSku", "", "isSelectedSku", "()Z", "selected", "", "setSelectedSku", "(Z)V", "isStudent", "isFamily", "getBuyParams", "", "getProrationMode", "()I", "Lcom/apple/android/music/commerce/model/OfferType;", "getOfferType", "()Lcom/apple/android/music/commerce/model/OfferType;", "developerDeterminedofferTag", "Lcom/android/billingclient/api/e$d;", "offerToPresentToUser", "(Ljava/lang/String;)Lcom/android/billingclient/api/e$d;", "toString", "externalOfferId", "setExternalOfferId", "(Ljava/lang/String;)V", "getExternalOfferId", "parseOfferDetails", "()V", "offer", "Lcom/android/billingclient/api/e$b;", "getLeastPricedPricingPhaseInOffer", "(Lcom/android/billingclient/api/e$d;)Lcom/android/billingclient/api/e$b;", "developerDeterminedOfferTag", "populateDeveloperDeterminedoffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Ljava/lang/String;)V", "pricingPhaseToPresentToUser", "()Lcom/android/billingclient/api/e$b;", "pricingPhaseAfterTrial", "toString1", "(Lcom/android/billingclient/api/e$d;)Ljava/lang/String;", "details", "buildProductDetailsJson", "(Lcom/android/billingclient/api/e;)Ljava/lang/String;", "Lcom/android/billingclient/api/e;", "getProductDetails", "()Lcom/android/billingclient/api/e;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "TAG", "Ljava/lang/String;", "basePlan", "Lcom/android/billingclient/api/e$d;", "developerDeterminedOffer", "leastPricedOffer", "leastPricedOfferPhase", "Lcom/android/billingclient/api/e$b;", "isSelected", "Z", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GoogleProductDetails implements FuseSkuDetails {
    private final String TAG;
    private C10477e.d basePlan;
    private final CommerceOffer commerceOffer;
    private C10477e.d developerDeterminedOffer;
    private String developerDeterminedOfferTag;
    private boolean isSelected;
    private C10477e.d leastPricedOffer;
    private C10477e.b leastPricedOfferPhase;
    private final C10477e productDetails;

    public GoogleProductDetails(C10477e productDetails, CommerceOffer commerceOffer) {
        C19981l.m26525g(productDetails, "productDetails");
        this.productDetails = productDetails;
        this.commerceOffer = commerceOffer;
        this.TAG = "GoogleProductDetails";
        parseOfferDetails();
    }

    private final String buildProductDetailsJson(C10477e details) {
        C18831z c18831z = new C18831z();
        C0953M.m1676q(c18831z, "productId", details.f38271c);
        C0953M.m1676q(c18831z, "type", details.f38272d);
        C0953M.m1676q(c18831z, "title", details.f38273e);
        C0953M.m1676q(c18831z, "name", details.f38274f);
        C0953M.m1676q(c18831z, AMSException.ErrorDescription, details.f38275g);
        C10477e.a aVarM15039a = details.m15039a();
        if (aVarM15039a != null) {
            C18831z c18831z2 = new C18831z();
            buildProductDetailsJson$lambda$12$lambda$3$lambda$2(aVarM15039a, c18831z2);
            c18831z.m25080b(c18831z2.m25079a(), "oneTimePurchaseOfferDetails");
        }
        ArrayList arrayList = details.f38278j;
        if (arrayList != null && !arrayList.isEmpty()) {
            C18810e c18810e = new C18810e();
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10(arrayList, c18810e);
            c18831z.m25080b(c18810e.m25056b(), "subscriptionOfferDetails");
        }
        return c18831z.m25079a().toString();
    }

    private static final Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10(List list, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C10477e.d dVar = (C10477e.d) it.next();
            C18831z c18831z = new C18831z();
            m15733x8467b753(dVar, c18831z);
            putJsonArray.m25055a(c18831z.m25079a());
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8 */
    private static final Unit m15733x8467b753(C10477e.d dVar, C18831z addJsonObject) {
        C19981l.m26525g(addJsonObject, "$this$addJsonObject");
        C0953M.m1676q(addJsonObject, "basePlanId", dVar.f38294a);
        C0953M.m1676q(addJsonObject, "offerToken", dVar.f38296c);
        String str = dVar.f38295b;
        if (str != null) {
            C0953M.m1676q(addJsonObject, "offerId", str);
        }
        C18810e c18810e = new C18810e();
        m15734xaa94f4cb(dVar, c18810e);
        addJsonObject.m25080b(c18810e.m25056b(), "pricingPhases");
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7 */
    private static final Unit m15734xaa94f4cb(C10477e.d dVar, C18810e putJsonArray) {
        C19981l.m26525g(putJsonArray, "$this$putJsonArray");
        ArrayList<C10477e.b> arrayList = dVar.f38297d.f38293a;
        C19981l.m26524f(arrayList, "getPricingPhaseList(...)");
        for (C10477e.b bVar : arrayList) {
            C18831z c18831z = new C18831z();
            m15735xb35bcaa(bVar, c18831z);
            putJsonArray.m25055a(c18831z.m25079a());
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 */
    private static final Unit m15735xb35bcaa(C10477e.b bVar, C18831z addJsonObject) {
        C19981l.m26525g(addJsonObject, "$this$addJsonObject");
        C0953M.m1676q(addJsonObject, "billingPeriod", bVar.f38290d);
        C0953M.m1676q(addJsonObject, "priceCurrencyCode", bVar.f38289c);
        C0953M.m1676q(addJsonObject, "formattedPrice", bVar.f38287a);
        addJsonObject.m25080b(C18818m.m25060b(Long.valueOf(bVar.f38288b)), "priceAmountMicros");
        addJsonObject.m25080b(C18818m.m25060b(Integer.valueOf(bVar.f38292f)), "recurrenceMode");
        addJsonObject.m25080b(C18818m.m25060b(Integer.valueOf(bVar.f38291e)), "billingCycleCount");
        return Unit.f64582a;
    }

    private static final Unit buildProductDetailsJson$lambda$12$lambda$3$lambda$2(C10477e.a aVar, C18831z putJsonObject) {
        C19981l.m26525g(putJsonObject, "$this$putJsonObject");
        C0953M.m1676q(putJsonObject, "formattedPrice", aVar.f38280a);
        putJsonObject.m25080b(C18818m.m25060b(Long.valueOf(aVar.f38281b)), "priceAmountMicros");
        C0953M.m1676q(putJsonObject, "priceCurrencyCode", aVar.f38282c);
        return Unit.f64582a;
    }

    private final C10477e.b getLeastPricedPricingPhaseInOffer(C10477e.d offer) {
        C10477e.b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (C10477e.b bVar2 : offer.f38297d.f38293a) {
            long j11 = bVar2.f38288b;
            if (j11 < j10) {
                bVar = bVar2;
                j10 = j11;
            }
        }
        return bVar;
    }

    private final void parseOfferDetails() {
        ArrayList<C10477e.d> arrayList = this.productDetails.f38278j;
        if (arrayList != null && !arrayList.isEmpty() && arrayList.size() > 0) {
            long j10 = Long.MAX_VALUE;
            for (C10477e.d dVar : arrayList) {
                String str = dVar.f38295b;
                C10477e.c cVar = dVar.f38297d;
                if (str == null && cVar.f38293a.size() == 1) {
                    toString1(dVar);
                    this.basePlan = dVar;
                }
                if (dVar.f38298e.isEmpty()) {
                    for (C10477e.b bVar : cVar.f38293a) {
                        long j11 = bVar.f38288b;
                        if (j11 < j10) {
                            this.leastPricedOfferPhase = bVar;
                            this.leastPricedOffer = dVar;
                            j10 = j11;
                        }
                    }
                } else {
                    toString1(dVar);
                }
            }
        }
        populateDeveloperDeterminedoffer(this.commerceOffer, this.developerDeterminedOfferTag);
        C10477e.d dVar2 = this.leastPricedOffer;
        if (dVar2 != null) {
            toString1(dVar2);
        }
    }

    private final void populateDeveloperDeterminedoffer(CommerceOffer commerceOffer, String developerDeterminedOfferTag) {
        ArrayList<C10477e.d> arrayList = this.productDetails.f38278j;
        if (arrayList == null || arrayList.isEmpty() || arrayList.size() <= 0) {
            return;
        }
        for (C10477e.d dVar : arrayList) {
            if (developerDeterminedOfferTag != null) {
                ArrayList arrayList2 = dVar.f38298e;
                C19981l.m26524f(arrayList2, "getOfferTags(...)");
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList3 = dVar.f38298e;
                    if (arrayList3.contains(developerDeterminedOfferTag)) {
                        Objects.toString(arrayList3);
                        this.developerDeterminedOffer = dVar;
                    }
                }
            }
        }
    }

    private final C10477e.b pricingPhaseAfterTrial() {
        C10477e.c cVar;
        ArrayList arrayList;
        C10477e.d dVar = this.basePlan;
        if (dVar == null || (cVar = dVar.f38297d) == null || (arrayList = cVar.f38293a) == null) {
            return null;
        }
        return (C10477e.b) arrayList.get(0);
    }

    private final C10477e.b pricingPhaseToPresentToUser() {
        C10477e.d dVarOfferToPresentToUser = offerToPresentToUser(this.developerDeterminedOfferTag);
        if (dVarOfferToPresentToUser != null) {
            return getLeastPricedPricingPhaseInOffer(dVarOfferToPresentToUser);
        }
        return null;
    }

    private final String toString1(C10477e.d dVar) {
        ArrayList arrayList = dVar.f38297d.f38293a;
        C19981l.m26524f(arrayList, "getPricingPhaseList(...)");
        Iterator it = arrayList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = ((Object) str) + "PricingPhase: " + ((C10477e.b) it.next());
        }
        return "\nSubscriptionOfferDetails(offerTags=" + dVar.f38298e + ", offerToken=" + dVar.f38296c + ", offerId=" + dVar.f38295b + ", basePlanId=" + dVar.f38294a + ", phases=$ phases=" + ((Object) str) + ", pricingPhaseList=" + ((Object) str) + ")\n";
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getBuyParams() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getBuyParams();
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getDescription() {
        String str = this.productDetails.f38275g;
        C19981l.m26524f(str, "getDescription(...)");
        return str;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    /* JADX INFO: renamed from: getExternalOfferId, reason: from getter */
    public String getDeveloperDeterminedOfferTag() {
        return this.developerDeterminedOfferTag;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getFreeTrialPeriod() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getLocalizedIntroOfferPeriod();
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getIconUrl() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getId() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getId();
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getIntorPricePeriodISO() {
        C10477e.b bVarPricingPhaseToPresentToUser = pricingPhaseToPresentToUser();
        if (bVarPricingPhaseToPresentToUser != null) {
            return bVarPricingPhaseToPresentToUser.f38290d;
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getIntroPriceFormatted() {
        C10477e.b bVarPricingPhaseToPresentToUser = pricingPhaseToPresentToUser();
        if (bVarPricingPhaseToPresentToUser != null) {
            return bVarPricingPhaseToPresentToUser.f38287a;
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public Long getIntroPriceMicroUnits() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getLocalizedIntroOfferPeriod() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getLocalizedIntroOfferPeriod();
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public OfferType getOfferType() {
        OfferType.Companion companion = OfferType.INSTANCE;
        CommerceOffer commerceOffer = this.commerceOffer;
        return companion.getOffer(commerceOffer != null ? commerceOffer.getOfferType() : 0);
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getOriginalJson() {
        try {
            try {
                Field declaredField = C10477e.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this.productDetails);
                if (obj instanceof String) {
                    return (String) obj;
                }
                return null;
            } catch (Exception unused) {
                return buildProductDetailsJson(this.productDetails);
            }
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
        e10.getMessage();
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getOriginalPrice() {
        C10477e.b bVarPricingPhaseAfterTrial = pricingPhaseAfterTrial();
        if (bVarPricingPhaseAfterTrial != null) {
            return bVarPricingPhaseAfterTrial.f38287a;
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getOriginalPriceFormatted() {
        return this.productDetails.f38275g;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public Long getOriginalPriceMicroUnits() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getPriceCurrencyCode() {
        C10477e.b bVarPricingPhaseToPresentToUser = pricingPhaseToPresentToUser();
        if (bVarPricingPhaseToPresentToUser != null) {
            return bVarPricingPhaseToPresentToUser.f38289c;
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getPriceFormatTemplate() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getPriceForDisplayTemplate();
        }
        return null;
    }

    public final C10477e getProductDetails() {
        return this.productDetails;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public int getProrationMode() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getReplacementMode();
        }
        return 0;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getSku() {
        return this.productDetails.f38271c;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getTitle() {
        String str = this.productDetails.f38273e;
        C19981l.m26524f(str, "getTitle(...)");
        return str;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getType() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public boolean isFamily() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getIsFamily();
        }
        return false;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    /* JADX INFO: renamed from: isSelectedSku, reason: from getter */
    public boolean getIsSelected() {
        return this.isSelected;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public boolean isStudent() {
        CommerceOffer commerceOffer = this.commerceOffer;
        if (commerceOffer != null) {
            return commerceOffer.getIsStudent();
        }
        return false;
    }

    public final C10477e.d offerToPresentToUser(String developerDeterminedofferTag) {
        Objects.toString(this.developerDeterminedOffer);
        if (this.developerDeterminedOffer == null && developerDeterminedofferTag != null) {
            populateDeveloperDeterminedoffer(this.commerceOffer, developerDeterminedofferTag);
        }
        C10477e.d dVar = this.developerDeterminedOffer;
        return (dVar == null && (dVar = this.leastPricedOffer) == null) ? this.basePlan : dVar;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public void setExternalOfferId(String externalOfferId) {
        C19981l.m26525g(externalOfferId, "externalOfferId");
        this.developerDeterminedOfferTag = externalOfferId;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public void setSelectedSku(boolean selected) {
        this.isSelected = selected;
    }

    public String toString() {
        C10477e c10477e = this.productDetails;
        CommerceOffer commerceOffer = this.commerceOffer;
        boolean z10 = this.isSelected;
        StringBuilder sb2 = new StringBuilder("GoogleProductDetails(productDetails=");
        sb2.append(c10477e);
        sb2.append(", commerceOffer=");
        sb2.append(commerceOffer);
        sb2.append(", isSelected=");
        return C2501h.m3991b(sb2, z10, ")");
    }
}
