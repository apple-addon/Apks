package com.apple.android.music.commerce.billing.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.FuseSkuDetailsResponse;
import com.apple.android.music.commerce.model.OfferType;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C15502J0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p149Gj.C1732w;
import p150H.C1787a;
import p712ja.C19418a1;
import p712ja.C19424c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001XB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001f\u0010\u0013J\u000f\u0010 \u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b \u0010\u001bJ\u000f\u0010!\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b!\u0010\u001bJ\u000f\u0010\"\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\"\u0010\u0013J\u0017\u0010%\u001a\u00020\u00112\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010(\u001a\u0004\u0018\u00010\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00112\b\u0010'\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b*\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u00100R$\u00101\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u00105R$\u00106\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u00105R$\u00109\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00102\u001a\u0004\b:\u0010\u0013\"\u0004\b;\u00105RB\u0010>\u001a\"\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010<j\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u0001`=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0018\u0010D\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010,R\"\u0010E\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0014\u0010K\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u00102R\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001f\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110S8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W¨\u0006Y"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/WelcomeUpsellViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "parseArguments", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/MutableLiveData;", "", "getUIActionLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", "skuDetailResponse", "setData", "(Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;)V", "", "getMainTitle", "()Ljava/lang/String;", "getMainDescription", "getFootNotes", "getCaption", "getButtonText", "getSecondaryButtonText", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "getStudentOffer", "()Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "skuId", "getFuseSkuDetailById", "(Ljava/lang/String;)Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "getStudentVerificationUrl", "getSkuDetailToBuy", "getIndividualOffer", "getItemId", "", "isFreeTrial", "getBaseDescriptionString", "(Z)Ljava/lang/String;", "fuseSku", "getPriceStringForDisplay", "(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)Ljava/lang/String;", "getStudentPriceStringForDisplay", "contentType", "Ljava/lang/Integer;", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "uiActionLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "Lcom/apple/android/music/commerce/model/FuseSkuDetailsResponse;", Event.PAGE_TYPE, "Ljava/lang/String;", "getPageType", "setPageType", "(Ljava/lang/String;)V", "artworkUrl", "getArtworkUrl", "setArtworkUrl", "itemAdamId", "getItemAdamId", "setItemAdamId", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "params", "Ljava/util/HashMap;", "getParams", "()Ljava/util/HashMap;", "setParams", "(Ljava/util/HashMap;)V", "daysUntilReverification", "noLongerStudentFlow", "Z", "getNoLongerStudentFlow", "()Z", "setNoLongerStudentFlow", "(Z)V", "TAG", "Landroid/content/Context;", "appContext", "Landroid/content/Context;", "getAppContext", "()Landroid/content/Context;", "setAppContext", "(Landroid/content/Context;)V", "Landroidx/lifecycle/H;", "cipEligibleLiveResult", "Landroidx/lifecycle/H;", "getCipEligibleLiveResult", "()Landroidx/lifecycle/H;", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WelcomeUpsellViewModel extends AbstractC9159b0 {
    public static final int WELCOMEPAGE_UI_ACTION_REFRESH = 2;
    public static final int WELCOMEPAGE_UI_CLOSE = 3;
    public static final int WELCOMEPAGE_UI_HIDE_LOADER = 0;
    public static final int WELCOMEPAGE_UI_SHOW_LOADER = 1;
    private Context appContext;
    private final AbstractC9138H<String> cipEligibleLiveResult;
    private boolean noLongerStudentFlow;
    private HashMap<String, String> params;
    private FuseSkuDetailsResponse skuDetailResponse;
    public static final int $stable = 8;
    private Integer contentType = 0;
    private final SingleLiveEventObservable<Integer> uiActionLiveData = new SingleLiveEventObservable<>();
    private String pageType = "";
    private String artworkUrl = "";
    private String itemAdamId = "";
    private Integer daysUntilReverification = 0;
    private final String TAG = "WelcomeUpsellViewModel";

    public WelcomeUpsellViewModel() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.appContext = AppleMusicApplication.C10541a.m15193a();
        C19418a1.f62237a.getClass();
        this.cipEligibleLiveResult = C9180n.m12819b(new C19424c1(C19418a1.m25760a()), null, 3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (r8.equals("subscribe") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        if (r8.equals("upsell") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        r7 = r7.appContext.getString(com.apple.android.music.R.string.welcome_upsell_description_freetrial);
        kotlin.jvm.internal.C19981l.m26524f(r7, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
    
        if (r8.equals("subscribe") == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a6, code lost:
    
        if (r8.equals("upsell") != false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
    
        r7 = r7.appContext.getString(com.apple.android.music.R.string.welcome_upsell_description);
        kotlin.jvm.internal.C19981l.m26524f(r7, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b1, code lost:
    
        return r7;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String getBaseDescriptionString(boolean isFreeTrial) {
        if (isFreeTrial) {
            String str = this.pageType;
            if (str != null) {
                switch (str.hashCode()) {
                    case -838395795:
                        break;
                    case -538018018:
                        if (str.equals("contextualUpsell")) {
                            String string = this.appContext.getString(R.string.contextual_upsell_description_freetrial);
                            C19981l.m26524f(string, "getString(...)");
                            return string;
                        }
                        break;
                    case 514841930:
                        break;
                    case 607789470:
                        if (str.equals("sonosauth")) {
                            String string2 = this.appContext.getString(R.string.sonos_upsell_description_freetrial);
                            C19981l.m26524f(string2, "getString(...)");
                            return string2;
                        }
                        break;
                }
            }
            String string3 = this.appContext.getString(R.string.welcome_upsell_description);
            C19981l.m26524f(string3, "getString(...)");
            return string3;
        }
        String str2 = this.pageType;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -838395795:
                    break;
                case -538018018:
                    if (str2.equals("contextualUpsell")) {
                        String string4 = this.appContext.getString(R.string.contextual_upsell_description);
                        C19981l.m26524f(string4, "getString(...)");
                        return string4;
                    }
                    break;
                case 514841930:
                    break;
                case 607789470:
                    if (str2.equals("sonosauth")) {
                        String string5 = this.appContext.getString(R.string.sonos_upsell_description);
                        C19981l.m26524f(string5, "getString(...)");
                        return string5;
                    }
                    break;
            }
        }
        String string6 = this.appContext.getString(R.string.welcome_upsell_description);
        C19981l.m26524f(string6, "getString(...)");
        return string6;
    }

    private final String getPriceStringForDisplay(FuseSkuDetails fuseSku) {
        String strM2970B = null;
        String priceFormatTemplate = fuseSku != null ? fuseSku.getPriceFormatTemplate() : null;
        FuseSkuDetails skuDetailToBuy = getSkuDetailToBuy();
        boolean z10 = (skuDetailToBuy != null ? skuDetailToBuy.getOfferType() : null) == OfferType.FREE_TRIAL;
        if (priceFormatTemplate != null) {
            String originalPrice = fuseSku.getOriginalPrice();
            if (originalPrice == null) {
                originalPrice = "";
            }
            strM2970B = C1732w.m2970B(priceFormatTemplate, "@@price@@", originalPrice);
        }
        if (!z10) {
            return strM2970B;
        }
        String string = this.appContext.getString(R.string.price_after_trial);
        C19981l.m26524f(string, "getString(...)");
        return String.format(string, Arrays.copyOf(new Object[]{strM2970B}, 1));
    }

    private final String getStudentPriceStringForDisplay(FuseSkuDetails fuseSku) {
        String strM2970B = null;
        String priceFormatTemplate = fuseSku != null ? fuseSku.getPriceFormatTemplate() : null;
        if (priceFormatTemplate != null) {
            String originalPrice = fuseSku.getOriginalPrice();
            if (originalPrice == null) {
                originalPrice = "";
            }
            strM2970B = C1732w.m2970B(priceFormatTemplate, "@@price@@", originalPrice);
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        boolean isAppleTVAvailable = bagConfigM3016b != null ? bagConfigM3016b.getIsAppleTVAvailable() : true;
        FuseSkuDetails skuDetailToBuy = getSkuDetailToBuy();
        if (skuDetailToBuy != null) {
            skuDetailToBuy.getOfferType();
        }
        OfferType.Companion companion = OfferType.INSTANCE;
        if (isAppleTVAvailable) {
            String string = this.appContext.getString(R.string.student_verification_description);
            C19981l.m26524f(string, "getString(...)");
            return String.format(string, Arrays.copyOf(new Object[]{strM2970B}, 1));
        }
        if (C19981l.m26521c(C0767v.m1394e().m26799k(), AccountStoreInterface.StoreFrontID.STOREFRONTID_CHINA.getStoreFrontId())) {
            String string2 = this.appContext.getString(R.string.student_verification_description_china);
            C19981l.m26524f(string2, "getString(...)");
            return String.format(string2, Arrays.copyOf(new Object[]{strM2970B}, 1));
        }
        String string3 = this.appContext.getString(R.string.student_verification_description_no_appletv);
        C19981l.m26524f(string3, "getString(...)");
        return String.format(string3, Arrays.copyOf(new Object[]{strM2970B}, 1));
    }

    public final Context getAppContext() {
        return this.appContext;
    }

    public final String getArtworkUrl() {
        return this.artworkUrl;
    }

    public final String getButtonText() {
        FuseSkuDetailsResponse fuseSkuDetailsResponse = this.skuDetailResponse;
        FuseSkuDetails fuseSkuDetailById = getFuseSkuDetailById(fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getDefaultSkuId() : null);
        boolean z10 = (fuseSkuDetailById != null ? fuseSkuDetailById.getOfferType() : null) == OfferType.FREE_TRIAL;
        if (C19981l.m26521c(this.pageType, "subscribe") || C19981l.m26521c(this.pageType, "upsell") || C19981l.m26521c(this.pageType, "sonosauth")) {
            return z10 ? this.appContext.getString(R.string.upsell_button_freetrial) : this.appContext.getString(R.string.upsell_button_no_freetrial);
        }
        if (C19981l.m26521c(this.pageType, "student") || C19981l.m26521c(this.pageType, "studentreverification")) {
            return this.appContext.getString(R.string.student_verification_button);
        }
        if (C19981l.m26521c(this.pageType, "studentsubscriptionoffers")) {
            return this.appContext.getString(R.string.student_post_verification_button);
        }
        return C19981l.m26521c(this.pageType, C15502J0.f52519a) ? this.appContext.getString(R.string.ok) : this.appContext.getString(R.string.upsell_button_freetrial);
    }

    public final String getCaption() {
        if (C19981l.m26521c(this.pageType, "subscribe") || C19981l.m26521c(this.pageType, "contextualUpsell") || C19981l.m26521c(this.pageType, "upsell")) {
            return this.appContext.getString(R.string.see_all_plans);
        }
        C19981l.m26521c(this.pageType, "student");
        return null;
    }

    public final AbstractC9138H<String> getCipEligibleLiveResult() {
        return this.cipEligibleLiveResult;
    }

    public final String getFootNotes() {
        if (C19981l.m26521c(this.pageType, "student")) {
            return this.appContext.getString(R.string.student_verification_description_footnote);
        }
        if (C19981l.m26521c(this.pageType, "studentreverification")) {
            return this.appContext.getString(R.string.student_reverification_caption);
        }
        return null;
    }

    public final FuseSkuDetails getFuseSkuDetailById(String skuId) {
        FuseSkuDetailsResponse fuseSkuDetailsResponse;
        List<FuseSkuDetails> skuList;
        if (skuId != null && (fuseSkuDetailsResponse = this.skuDetailResponse) != null && (skuList = fuseSkuDetailsResponse.getSkuList()) != null) {
            for (FuseSkuDetails fuseSkuDetails : skuList) {
                fuseSkuDetails.getSku();
                if (skuId.equals(fuseSkuDetails.getSku())) {
                    return fuseSkuDetails;
                }
            }
        }
        return null;
    }

    public final FuseSkuDetails getIndividualOffer() {
        List<FuseSkuDetails> skuList;
        FuseSkuDetailsResponse fuseSkuDetailsResponse = this.skuDetailResponse;
        if (fuseSkuDetailsResponse == null || (skuList = fuseSkuDetailsResponse.getSkuList()) == null) {
            return null;
        }
        for (FuseSkuDetails fuseSkuDetails : skuList) {
            if (!fuseSkuDetails.isStudent() && !fuseSkuDetails.isFamily()) {
                fuseSkuDetails.getSku();
                return fuseSkuDetails;
            }
        }
        return null;
    }

    public final String getItemAdamId() {
        return this.itemAdamId;
    }

    public final String getItemId() {
        return this.itemAdamId;
    }

    public final String getMainDescription() {
        String priceFormatTemplate;
        String str = this.pageType;
        String strM2970B = null;
        String strM2970B2 = "";
        if (C19981l.m26521c(str, "subscribe") || C19981l.m26521c(str, "contextualUpsell") || C19981l.m26521c(str, "sonosauth") || C19981l.m26521c(str, "upsell")) {
            FuseSkuDetailsResponse fuseSkuDetailsResponse = this.skuDetailResponse;
            FuseSkuDetails fuseSkuDetailById = getFuseSkuDetailById(fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getDefaultSkuId() : null);
            FuseSkuDetailsResponse fuseSkuDetailsResponse2 = this.skuDetailResponse;
            if (fuseSkuDetailsResponse2 != null) {
                fuseSkuDetailsResponse2.getDefaultSkuId();
            }
            Objects.toString(fuseSkuDetailById);
            if (fuseSkuDetailById != null) {
                fuseSkuDetailById.getFreeTrialPeriod();
            }
            if (fuseSkuDetailById != null) {
                fuseSkuDetailById.getOriginalPriceFormatted();
            }
            if (fuseSkuDetailById == null || fuseSkuDetailById.getOfferType() != OfferType.FREE_TRIAL) {
                return String.format(getBaseDescriptionString(false), Arrays.copyOf(new Object[]{getPriceStringForDisplay(fuseSkuDetailById)}, 1));
            }
            String priceFormatTemplate2 = fuseSkuDetailById.getPriceFormatTemplate();
            if (priceFormatTemplate2 != null) {
                String originalPrice = fuseSkuDetailById.getOriginalPrice();
                strM2970B2 = C1732w.m2970B(priceFormatTemplate2, "@@price@@", originalPrice != null ? originalPrice : "");
            }
            return String.format(getBaseDescriptionString(true), Arrays.copyOf(new Object[]{fuseSkuDetailById.getFreeTrialPeriod(), strM2970B2}, 2));
        }
        if (C19981l.m26521c(str, "student")) {
            return getStudentPriceStringForDisplay(getStudentOffer());
        }
        if (C19981l.m26521c(str, "studentsubscriptionoffers")) {
            FuseSkuDetails studentOffer = getStudentOffer();
            String priceFormatTemplate3 = studentOffer != null ? studentOffer.getPriceFormatTemplate() : null;
            if (priceFormatTemplate3 != null) {
                String originalPrice2 = studentOffer.getOriginalPrice();
                strM2970B = C1732w.m2970B(priceFormatTemplate3, "@@price@@", originalPrice2 != null ? originalPrice2 : "");
            }
            String string = this.appContext.getString(R.string.student_post_verification_description);
            C19981l.m26524f(string, "getString(...)");
            return String.format(string, Arrays.copyOf(new Object[]{getPriceStringForDisplay(studentOffer), strM2970B}, 2));
        }
        if (C19981l.m26521c(str, "sdk_upsell")) {
            FuseSkuDetailsResponse fuseSkuDetailsResponse3 = this.skuDetailResponse;
            FuseSkuDetails fuseSkuDetailById2 = getFuseSkuDetailById(fuseSkuDetailsResponse3 != null ? fuseSkuDetailsResponse3.getDefaultSkuId() : null);
            if (fuseSkuDetailById2 != null && (priceFormatTemplate = fuseSkuDetailById2.getPriceFormatTemplate()) != null) {
                String originalPrice3 = fuseSkuDetailById2.getOriginalPrice();
                strM2970B2 = C1732w.m2970B(priceFormatTemplate, "@@price@@", originalPrice3 != null ? originalPrice3 : "");
            }
            String string2 = this.appContext.getString(R.string.sdk_upsell_description);
            C19981l.m26524f(string2, "getString(...)");
            return String.format(string2, Arrays.copyOf(new Object[]{strM2970B2}, 1));
        }
        if (C19981l.m26521c(str, "studentreverification")) {
            String string3 = this.appContext.getString(R.string.student_reverification_description);
            C19981l.m26524f(string3, "getString(...)");
            return string3;
        }
        if (C19981l.m26521c(str, C15502J0.f52519a)) {
            String string4 = this.appContext.getString(R.string.student_reverification_success_description);
            C19981l.m26524f(string4, "getString(...)");
            return string4;
        }
        String string5 = this.appContext.getString(R.string.welcome_upsell_description);
        C19981l.m26524f(string5, "getString(...)");
        return string5;
    }

    public final String getMainTitle() {
        Integer num;
        FuseSkuDetails skuDetailToBuy = getSkuDetailToBuy();
        boolean z10 = (skuDetailToBuy != null ? skuDetailToBuy.getOfferType() : null) == OfferType.FREE_TRIAL;
        String str = this.pageType;
        if (C19981l.m26521c(str, "subscribe") || C19981l.m26521c(str, "upsell") || C19981l.m26521c(str, "sonosauth")) {
            if (!z10) {
                return this.appContext.getString(R.string.welcome_upsell_title);
            }
            String string = this.appContext.getString(R.string.welcome_upsell_title_freetrial);
            C19981l.m26524f(string, "getString(...)");
            FuseSkuDetails skuDetailToBuy2 = getSkuDetailToBuy();
            return String.format(string, Arrays.copyOf(new Object[]{skuDetailToBuy2 != null ? skuDetailToBuy2.getFreeTrialPeriod() : null}, 1));
        }
        if (C19981l.m26521c(str, "contextualUpsell")) {
            Integer num2 = this.contentType;
            if ((num2 == null || num2.intValue() != 1) && ((num = this.contentType) == null || num.intValue() != 3)) {
                Integer num3 = this.contentType;
                if (num3 != null && num3.intValue() == 4) {
                    return z10 ? this.appContext.getString(R.string.contextual_upsell_title_playlist_freetrial) : this.appContext.getString(R.string.contextual_upsell_title_playlist);
                }
                return this.appContext.getString(R.string.welcome_upsell_title);
            }
            if (!z10) {
                return this.appContext.getString(R.string.contextual_upsell_title_freetrial);
            }
            String string2 = this.appContext.getString(R.string.welcome_upsell_title_freetrial);
            C19981l.m26524f(string2, "getString(...)");
            FuseSkuDetails skuDetailToBuy3 = getSkuDetailToBuy();
            return String.format(string2, Arrays.copyOf(new Object[]{skuDetailToBuy3 != null ? skuDetailToBuy3.getFreeTrialPeriod() : null}, 1));
        }
        if (C19981l.m26521c(str, "student")) {
            Objects.toString(C0767v.m1394e().m26792d().lastBagConfig());
            return this.appContext.getString(R.string.student_verification_title);
        }
        if (C19981l.m26521c(str, "studentsubscriptionoffers")) {
            return this.appContext.getString(R.string.student_post_verification_title);
        }
        if (C19981l.m26521c(str, "sdk_upsell")) {
            return this.appContext.getString(R.string.sdk_upsell_title);
        }
        if (!C19981l.m26521c(str, "studentreverification")) {
            return C19981l.m26521c(str, C15502J0.f52519a) ? this.appContext.getResources().getString(R.string.student_reverification_success_title) : this.appContext.getString(R.string.welcome_upsell_title);
        }
        Integer num4 = this.daysUntilReverification;
        if (num4 != null && num4.intValue() == 1) {
            String string3 = this.appContext.getString(R.string.student_reverification_title_one);
            C19981l.m26524f(string3, "getString(...)");
            return string3;
        }
        if (num4 != null && num4.intValue() == 2) {
            String string4 = this.appContext.getString(R.string.student_reverification_title_two);
            C19981l.m26524f(string4, "getString(...)");
            return string4;
        }
        Resources resources = this.appContext.getResources();
        Integer num5 = this.daysUntilReverification;
        String quantityString = resources.getQuantityString(R.plurals.student_reverification_title, num5 != null ? num5.intValue() : 0, this.daysUntilReverification);
        C19981l.m26522d(quantityString);
        return quantityString;
    }

    public final boolean getNoLongerStudentFlow() {
        return this.noLongerStudentFlow;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final HashMap<String, String> getParams() {
        return this.params;
    }

    public final String getSecondaryButtonText() {
        if (C19981l.m26521c(this.pageType, "studentreverification")) {
            return this.appContext.getString(R.string.student_reverification_notstudent_button);
        }
        return null;
    }

    public final FuseSkuDetails getSkuDetailToBuy() {
        if (C19981l.m26521c(this.pageType, "subscribe") || C19981l.m26521c(this.pageType, "contextualUpsell") || C19981l.m26521c(this.pageType, "upsell") || C19981l.m26521c(this.pageType, "sdk_upsell") || C19981l.m26521c(this.pageType, "sonosauth")) {
            FuseSkuDetailsResponse fuseSkuDetailsResponse = this.skuDetailResponse;
            return getFuseSkuDetailById(fuseSkuDetailsResponse != null ? fuseSkuDetailsResponse.getDefaultSkuId() : null);
        }
        if (C19981l.m26521c(this.pageType, "studentsubscriptionoffers")) {
            return getStudentOffer();
        }
        if (C19981l.m26521c(this.pageType, "studentreverification") && this.noLongerStudentFlow) {
            return getIndividualOffer();
        }
        return null;
    }

    public final FuseSkuDetails getStudentOffer() {
        List<FuseSkuDetails> skuList;
        FuseSkuDetailsResponse fuseSkuDetailsResponse = this.skuDetailResponse;
        if (fuseSkuDetailsResponse == null || (skuList = fuseSkuDetailsResponse.getSkuList()) == null) {
            return null;
        }
        for (FuseSkuDetails fuseSkuDetails : skuList) {
            if (fuseSkuDetails.isStudent()) {
                return fuseSkuDetails;
            }
        }
        return null;
    }

    public final String getStudentVerificationUrl() {
        FuseSkuDetailsResponse fuseSkuDetailsResponse = this.skuDetailResponse;
        if (fuseSkuDetailsResponse != null) {
            return fuseSkuDetailsResponse.getStudentVerificationUrl();
        }
        return null;
    }

    public final MutableLiveData<Integer> getUIActionLiveData() {
        return this.uiActionLiveData;
    }

    public final void parseArguments(Bundle bundle) {
        this.pageType = bundle != null ? bundle.getString(Event.PAGE_TYPE, "") : null;
        this.params = (HashMap) (bundle != null ? bundle.getSerializable("pageParams") : null);
        this.artworkUrl = bundle != null ? bundle.getString("artwork_url", "") : null;
        this.contentType = bundle != null ? Integer.valueOf(bundle.getInt("intent_key_content_type", 0)) : null;
        this.itemAdamId = bundle != null ? bundle.getString("adamId", "") : null;
        HashMap<String, String> map = this.params;
        if (map != null) {
            C19981l.m26522d(map);
            if (map.containsKey("days_pending_reverification")) {
                HashMap<String, String> map2 = this.params;
                C19981l.m26522d(map2);
                String str = map2.get("days_pending_reverification");
                this.daysUntilReverification = str != null ? Integer.valueOf(Integer.parseInt(str)) : null;
            }
        }
    }

    public final void setAppContext(Context context) {
        C19981l.m26525g(context, "<set-?>");
        this.appContext = context;
    }

    public final void setArtworkUrl(String str) {
        this.artworkUrl = str;
    }

    public final void setData(FuseSkuDetailsResponse skuDetailResponse) {
        C19981l.m26525g(skuDetailResponse, "skuDetailResponse");
        this.skuDetailResponse = skuDetailResponse;
    }

    public final void setItemAdamId(String str) {
        this.itemAdamId = str;
    }

    public final void setNoLongerStudentFlow(boolean z10) {
        this.noLongerStudentFlow = z10;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }

    public final void setParams(HashMap<String, String> map) {
        this.params = map;
    }
}
