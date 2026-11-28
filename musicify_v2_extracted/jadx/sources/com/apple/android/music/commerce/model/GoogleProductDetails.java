package com.apple.android.music.commerce.model;

import E1.M;
import J3.C1340h;
import com.android.billingclient.api.e;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import gk.m;
import gk.z;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\nJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\nJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u0011\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\nJ\u0011\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\nJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\nJ\u0011\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\nJ\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010\nJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010\u001fJ\u0011\u0010&\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u0004\u0018\u00010.2\b\u0010-\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b1\u0010\nJ\u0017\u00103\u001a\u00020!2\u0006\u00102\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u0011\u00105\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b5\u0010\nJ\u000f\u00106\u001a\u00020!H\u0002¢\u0006\u0004\b6\u00107J\u0019\u0010:\u001a\u0004\u0018\u0001092\u0006\u00108\u001a\u00020.H\u0002¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u00020!2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010<\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b=\u0010>J\u0011\u0010?\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b?\u0010@J\u0011\u0010A\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\bA\u0010@J\u0013\u0010B\u001a\u00020\b*\u00020.H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020\b2\u0006\u0010D\u001a\u00020\u0002H\u0002¢\u0006\u0004\bE\u0010FR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010G\u001a\u0004\bH\u0010IR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010JR\u0014\u0010K\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010S\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010<\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010L¨\u0006U"}, d2 = {"Lcom/apple/android/music/commerce/model/GoogleProductDetails;", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "Lcom/android/billingclient/api/e;", "productDetails", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "commerceOffer", "<init>", "(Lcom/android/billingclient/api/e;Lcom/apple/android/music/commerce/model/CommerceOffer;)V", "", "getTitle", "()Ljava/lang/String;", "getType", "getDescription", "getFreeTrialPeriod", "getIconUrl", "getOriginalPriceFormatted", "getIntroPriceFormatted", "getIntorPricePeriodISO", "getOriginalJson", "getOriginalPrice", "getPriceFormatTemplate", "getPriceCurrencyCode", "getLocalizedIntroOfferPeriod", "getId", "", "getIntroPriceMicroUnits", "()Ljava/lang/Long;", "getOriginalPriceMicroUnits", "getSku", "", "isSelectedSku", "()Z", "selected", "", "setSelectedSku", "(Z)V", "isStudent", "isFamily", "getBuyParams", "", "getProrationMode", "()I", "Lcom/apple/android/music/commerce/model/OfferType;", "getOfferType", "()Lcom/apple/android/music/commerce/model/OfferType;", "developerDeterminedofferTag", "Lcom/android/billingclient/api/e$d;", "offerToPresentToUser", "(Ljava/lang/String;)Lcom/android/billingclient/api/e$d;", "toString", "externalOfferId", "setExternalOfferId", "(Ljava/lang/String;)V", "getExternalOfferId", "parseOfferDetails", "()V", "offer", "Lcom/android/billingclient/api/e$b;", "getLeastPricedPricingPhaseInOffer", "(Lcom/android/billingclient/api/e$d;)Lcom/android/billingclient/api/e$b;", "developerDeterminedOfferTag", "populateDeveloperDeterminedoffer", "(Lcom/apple/android/music/commerce/model/CommerceOffer;Ljava/lang/String;)V", "pricingPhaseToPresentToUser", "()Lcom/android/billingclient/api/e$b;", "pricingPhaseAfterTrial", "toString1", "(Lcom/android/billingclient/api/e$d;)Ljava/lang/String;", "details", "buildProductDetailsJson", "(Lcom/android/billingclient/api/e;)Ljava/lang/String;", "Lcom/android/billingclient/api/e;", "getProductDetails", "()Lcom/android/billingclient/api/e;", "Lcom/apple/android/music/commerce/model/CommerceOffer;", "TAG", "Ljava/lang/String;", "basePlan", "Lcom/android/billingclient/api/e$d;", "developerDeterminedOffer", "leastPricedOffer", "leastPricedOfferPhase", "Lcom/android/billingclient/api/e$b;", "isSelected", "Z", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleProductDetails implements FuseSkuDetails {
    private final String TAG;
    private e.d basePlan;
    private final CommerceOffer commerceOffer;
    private e.d developerDeterminedOffer;
    private String developerDeterminedOfferTag;
    private boolean isSelected;
    private e.d leastPricedOffer;
    private e.b leastPricedOfferPhase;
    private final e productDetails;

    public GoogleProductDetails(e productDetails, CommerceOffer commerceOffer) {
        l.g(productDetails, "productDetails");
        this.productDetails = productDetails;
        this.commerceOffer = commerceOffer;
        this.TAG = "GoogleProductDetails";
        parseOfferDetails();
    }

    private final String buildProductDetailsJson(e details) {
        z zVar = new z();
        M.q(zVar, "productId", details.f37680c);
        M.q(zVar, "type", details.f37681d);
        M.q(zVar, "title", details.f37682e);
        M.q(zVar, "name", details.f37683f);
        M.q(zVar, AMSException.ErrorDescription, details.f37684g);
        e.a aVarA = details.a();
        if (aVarA != null) {
            z zVar2 = new z();
            buildProductDetailsJson$lambda$12$lambda$3$lambda$2(aVarA, zVar2);
            zVar.b(zVar2.a(), "oneTimePurchaseOfferDetails");
        }
        ArrayList arrayList = details.f37687j;
        if (arrayList != null && !arrayList.isEmpty()) {
            gk.e eVar = new gk.e();
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10(arrayList, eVar);
            zVar.b(eVar.b(), "subscriptionOfferDetails");
        }
        return zVar.a().toString();
    }

    private static final Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10(List list, gk.e putJsonArray) {
        l.g(putJsonArray, "$this$putJsonArray");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e.d dVar = (e.d) it.next();
            z zVar = new z();
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(dVar, zVar);
            putJsonArray.a(zVar.a());
        }
        return Unit.f62964a;
    }

    private static final Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8(e.d dVar, z addJsonObject) {
        l.g(addJsonObject, "$this$addJsonObject");
        M.q(addJsonObject, "basePlanId", dVar.f37703a);
        M.q(addJsonObject, "offerToken", dVar.f37705c);
        String str = dVar.f37704b;
        if (str != null) {
            M.q(addJsonObject, "offerId", str);
        }
        gk.e eVar = new gk.e();
        buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(dVar, eVar);
        addJsonObject.b(eVar.b(), "pricingPhases");
        return Unit.f62964a;
    }

    private static final Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7(e.d dVar, gk.e putJsonArray) {
        l.g(putJsonArray, "$this$putJsonArray");
        ArrayList<e.b> arrayList = dVar.f37706d.f37702a;
        l.f(arrayList, "getPricingPhaseList(...)");
        for (e.b bVar : arrayList) {
            z zVar = new z();
            buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(bVar, zVar);
            putJsonArray.a(zVar.a());
        }
        return Unit.f62964a;
    }

    private static final Unit buildProductDetailsJson$lambda$12$lambda$11$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(e.b bVar, z addJsonObject) {
        l.g(addJsonObject, "$this$addJsonObject");
        M.q(addJsonObject, "billingPeriod", bVar.f37699d);
        M.q(addJsonObject, "priceCurrencyCode", bVar.f37698c);
        M.q(addJsonObject, "formattedPrice", bVar.f37696a);
        addJsonObject.b(m.b(Long.valueOf(bVar.f37697b)), "priceAmountMicros");
        addJsonObject.b(m.b(Integer.valueOf(bVar.f37701f)), "recurrenceMode");
        addJsonObject.b(m.b(Integer.valueOf(bVar.f37700e)), "billingCycleCount");
        return Unit.f62964a;
    }

    private static final Unit buildProductDetailsJson$lambda$12$lambda$3$lambda$2(e.a aVar, z putJsonObject) {
        l.g(putJsonObject, "$this$putJsonObject");
        M.q(putJsonObject, "formattedPrice", aVar.f37689a);
        putJsonObject.b(m.b(Long.valueOf(aVar.f37690b)), "priceAmountMicros");
        M.q(putJsonObject, "priceCurrencyCode", aVar.f37691c);
        return Unit.f62964a;
    }

    private final e.b getLeastPricedPricingPhaseInOffer(e.d offer) {
        e.b bVar = null;
        long j10 = Long.MAX_VALUE;
        for (e.b bVar2 : offer.f37706d.f37702a) {
            long j11 = bVar2.f37697b;
            if (j11 < j10) {
                bVar = bVar2;
                j10 = j11;
            }
        }
        return bVar;
    }

    private final void parseOfferDetails() {
        ArrayList<e.d> arrayList = this.productDetails.f37687j;
        if (arrayList != null && !arrayList.isEmpty() && arrayList.size() > 0) {
            long j10 = Long.MAX_VALUE;
            for (e.d dVar : arrayList) {
                String str = dVar.f37704b;
                e.c cVar = dVar.f37706d;
                if (str == null && cVar.f37702a.size() == 1) {
                    toString1(dVar);
                    this.basePlan = dVar;
                }
                if (dVar.f37707e.isEmpty()) {
                    for (e.b bVar : cVar.f37702a) {
                        long j11 = bVar.f37697b;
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
        e.d dVar2 = this.leastPricedOffer;
        if (dVar2 != null) {
            toString1(dVar2);
        }
    }

    private final void populateDeveloperDeterminedoffer(CommerceOffer commerceOffer, String developerDeterminedOfferTag) {
        ArrayList<e.d> arrayList = this.productDetails.f37687j;
        if (arrayList == null || arrayList.isEmpty() || arrayList.size() <= 0) {
            return;
        }
        for (e.d dVar : arrayList) {
            if (developerDeterminedOfferTag != null) {
                ArrayList arrayList2 = dVar.f37707e;
                l.f(arrayList2, "getOfferTags(...)");
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList3 = dVar.f37707e;
                    if (arrayList3.contains(developerDeterminedOfferTag)) {
                        Objects.toString(arrayList3);
                        this.developerDeterminedOffer = dVar;
                    }
                }
            }
        }
    }

    private final e.b pricingPhaseAfterTrial() {
        e.c cVar;
        ArrayList arrayList;
        e.d dVar = this.basePlan;
        if (dVar == null || (cVar = dVar.f37706d) == null || (arrayList = cVar.f37702a) == null) {
            return null;
        }
        return (e.b) arrayList.get(0);
    }

    private final e.b pricingPhaseToPresentToUser() {
        e.d dVarOfferToPresentToUser = offerToPresentToUser(this.developerDeterminedOfferTag);
        if (dVarOfferToPresentToUser != null) {
            return getLeastPricedPricingPhaseInOffer(dVarOfferToPresentToUser);
        }
        return null;
    }

    private final String toString1(e.d dVar) {
        ArrayList arrayList = dVar.f37706d.f37702a;
        l.f(arrayList, "getPricingPhaseList(...)");
        Iterator it = arrayList.iterator();
        String str = "";
        while (it.hasNext()) {
            str = ((Object) str) + "PricingPhase: " + ((e.b) it.next());
        }
        return "\nSubscriptionOfferDetails(offerTags=" + dVar.f37707e + ", offerToken=" + dVar.f37705c + ", offerId=" + dVar.f37704b + ", basePlanId=" + dVar.f37703a + ", phases=$ phases=" + ((Object) str) + ", pricingPhaseList=" + ((Object) str) + ")\n";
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
        String str = this.productDetails.f37684g;
        l.f(str, "getDescription(...)");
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
        throw new o("An operation is not implemented: Not yet implemented");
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
        e.b bVarPricingPhaseToPresentToUser = pricingPhaseToPresentToUser();
        if (bVarPricingPhaseToPresentToUser != null) {
            return bVarPricingPhaseToPresentToUser.f37699d;
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getIntroPriceFormatted() {
        e.b bVarPricingPhaseToPresentToUser = pricingPhaseToPresentToUser();
        if (bVarPricingPhaseToPresentToUser != null) {
            return bVarPricingPhaseToPresentToUser.f37696a;
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public Long getIntroPriceMicroUnits() {
        throw new o("An operation is not implemented: Not yet implemented");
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
                Field declaredField = e.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID);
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
        e.b bVarPricingPhaseAfterTrial = pricingPhaseAfterTrial();
        if (bVarPricingPhaseAfterTrial != null) {
            return bVarPricingPhaseAfterTrial.f37696a;
        }
        return null;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getOriginalPriceFormatted() {
        return this.productDetails.f37684g;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public Long getOriginalPriceMicroUnits() {
        throw new o("An operation is not implemented: Not yet implemented");
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getPriceCurrencyCode() {
        e.b bVarPricingPhaseToPresentToUser = pricingPhaseToPresentToUser();
        if (bVarPricingPhaseToPresentToUser != null) {
            return bVarPricingPhaseToPresentToUser.f37698c;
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

    public final e getProductDetails() {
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
        return this.productDetails.f37680c;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getTitle() {
        String str = this.productDetails.f37682e;
        l.f(str, "getTitle(...)");
        return str;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public String getType() {
        throw new o("An operation is not implemented: Not yet implemented");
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

    public final e.d offerToPresentToUser(String developerDeterminedofferTag) {
        Objects.toString(this.developerDeterminedOffer);
        if (this.developerDeterminedOffer == null && developerDeterminedofferTag != null) {
            populateDeveloperDeterminedoffer(this.commerceOffer, developerDeterminedofferTag);
        }
        e.d dVar = this.developerDeterminedOffer;
        return (dVar == null && (dVar = this.leastPricedOffer) == null) ? this.basePlan : dVar;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public void setExternalOfferId(String externalOfferId) {
        l.g(externalOfferId, "externalOfferId");
        this.developerDeterminedOfferTag = externalOfferId;
    }

    @Override // com.apple.android.music.commerce.model.FuseSkuDetails
    public void setSelectedSku(boolean selected) {
        this.isSelected = selected;
    }

    public String toString() {
        e eVar = this.productDetails;
        CommerceOffer commerceOffer = this.commerceOffer;
        boolean z10 = this.isSelected;
        StringBuilder sb2 = new StringBuilder("GoogleProductDetails(productDetails=");
        sb2.append(eVar);
        sb2.append(", commerceOffer=");
        sb2.append(commerceOffer);
        sb2.append(", isSelected=");
        return C1340h.b(sb2, z10, ")");
    }
}
