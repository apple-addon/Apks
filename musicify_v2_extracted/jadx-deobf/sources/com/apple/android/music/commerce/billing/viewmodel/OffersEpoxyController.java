package com.apple.android.music.commerce.billing.viewmodel;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.airbnb.epoxy.TypedEpoxyController;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.C10566H0;
import com.apple.android.music.C10569I0;
import com.apple.android.music.R;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import com.apple.android.music.commerce.model.OfferType;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p195J3.C2495e;
import p195J3.C2521r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "viewModel", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;", "<init>", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)V", "getViewModel", "()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "buildModels", "", "data", "addHeader", "getPriceStringForDisplay", "fuseSku", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OffersEpoxyController extends TypedEpoxyController<List<? extends FuseSkuDetails>> {
    public static final int $stable = 8;
    private final String TAG;
    private final GoogleBillingViewModel viewModel;

    public OffersEpoxyController(GoogleBillingViewModel viewModel) {
        C19981l.m26525g(viewModel, "viewModel");
        this.viewModel = viewModel;
        this.TAG = OffersEpoxyController.class.getName();
    }

    private final void addHeader() {
        C10569I0 c10569i0 = new C10569I0();
        c10569i0.m14988p("header");
        OffersEpoxyController$addHeader$1$1 offersEpoxyController$addHeader$1$1 = new OffersEpoxyController$addHeader$1$1(this);
        c10569i0.m14991t();
        c10569i0.f38632k = offersEpoxyController$addHeader$1$1;
        add(c10569i0);
    }

    private final String getPriceStringForDisplay(FuseSkuDetails fuseSku) {
        String strM2970B;
        String priceFormatTemplate = fuseSku != null ? fuseSku.getPriceFormatTemplate() : null;
        if (priceFormatTemplate != null) {
            String originalPrice = fuseSku.getOriginalPrice();
            if (originalPrice == null) {
                originalPrice = "";
            }
            strM2970B = C1732w.m2970B(priceFormatTemplate, "@@price@@", originalPrice);
        } else {
            strM2970B = null;
        }
        if ((fuseSku != null ? fuseSku.getOfferType() : null) != OfferType.FREE_TRIAL) {
            return strM2970B;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return String.format(C2521r.m4026e(R.string.price_after_trial, "getString(...)"), Arrays.copyOf(new Object[]{strM2970B}, 1));
    }

    public final GoogleBillingViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public void buildModels(List<? extends FuseSkuDetails> data) {
        SpannableString spannableString;
        addHeader();
        if (data != null) {
            for (FuseSkuDetails fuseSkuDetails : data) {
                data.size();
                C10566H0 c10566h0 = new C10566H0();
                c10566h0.m14989q(fuseSkuDetails.getSku(), fuseSkuDetails.getTitle());
                String title = fuseSkuDetails.getTitle();
                if (fuseSkuDetails.isFamily()) {
                    AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                    spannableString = new SpannableString(C2495e.m3980a(title, " ", AppleMusicApplication.C10541a.m15193a().getString(R.string.family_offer_caption)));
                } else {
                    spannableString = new SpannableString(title);
                }
                spannableString.setSpan(new StyleSpan(1), 0, title != null ? title.length() : 0, 0);
                c10566h0.m14991t();
                c10566h0.f38620x = spannableString;
                String priceStringForDisplay = getPriceStringForDisplay(fuseSkuDetails);
                c10566h0.m14991t();
                c10566h0.f38621y = priceStringForDisplay;
                if (fuseSkuDetails.equals(this.viewModel.getSelectedOffer())) {
                    c10566h0.m14991t();
                    c10566h0.f38619l = true;
                } else {
                    c10566h0.m14991t();
                    c10566h0.f38619l = false;
                }
                OffersEpoxyController$buildModels$1$1$1 offersEpoxyController$buildModels$1$1$1 = new OffersEpoxyController$buildModels$1$1$1(fuseSkuDetails, this, data);
                c10566h0.m14991t();
                c10566h0.f38618k = offersEpoxyController$buildModels$1$1$1;
                add(c10566h0);
            }
        }
    }
}
