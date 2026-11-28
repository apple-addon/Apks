package X8;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.model.ErrorDialog;
import com.apple.android.music.commerce.model.IAPRedeemCodeResponse;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.EditorialElement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p338q8.AbstractC5989l4;

/* JADX INFO: renamed from: X8.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2737v implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivityFragment f26086b;

    public /* synthetic */ C2737v(BaseActivityFragment baseActivityFragment, int i10) {
        this.f26085a = i10;
        this.f26086b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f26086b;
        switch (this.f26085a) {
            case 0:
                T0 badgingResult = (T0) obj;
                int i10 = EditorialGroupingViewFragment.f43256j;
                kotlin.jvm.internal.l.g(badgingResult, "badgingResult");
                U0 u9 = badgingResult.f40702a;
                if ((u9 == null ? -1 : EditorialGroupingViewFragment.a.f43265a[u9.ordinal()]) == 1) {
                    EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) baseActivityFragment;
                    T0<List<EditorialElement>> value = editorialGroupingViewFragment.r1().getGroupingsLiveResult().getValue();
                    if (value != null) {
                        o0 value2 = editorialGroupingViewFragment.r1().getExtrasLiveResult().getValue();
                        List<EditorialElement> list = value.f40704c;
                        Map map = (Map) badgingResult.f40704c;
                        editorialGroupingViewFragment.removeErrorPage();
                        EditorialGroupingEpoxyController editorialGroupingEpoxyController = editorialGroupingViewFragment.f43259c;
                        if (editorialGroupingEpoxyController != null) {
                            editorialGroupingEpoxyController.setData(null, list, value2, map);
                        }
                        editorialGroupingViewFragment.onPageContentReady(editorialGroupingViewFragment.pageUrl);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                IAPRedeemCodeResponse iAPRedeemCodeResponse = (IAPRedeemCodeResponse) obj;
                int i11 = AmplifyRedeemCodeFragment.f38311k;
                AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = (AmplifyRedeemCodeFragment) baseActivityFragment;
                if ((iAPRedeemCodeResponse != null ? iAPRedeemCodeResponse.getError() : null) == null || iAPRedeemCodeResponse.getDialog() == null) {
                    if ((iAPRedeemCodeResponse != null ? iAPRedeemCodeResponse.getError() : null) != null) {
                        iAPRedeemCodeResponse.getError();
                        return;
                    }
                    if (iAPRedeemCodeResponse == null || amplifyRedeemCodeFragment.r1().getHasNavigatedToGoslo()) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    HashMap map2 = new HashMap();
                    String skuId = iAPRedeemCodeResponse.getSkuId();
                    if (skuId != null) {
                    }
                    iAPRedeemCodeResponse.getExternalOfferId();
                    bundle.putSerializable("pageParams", map2);
                    String externalOfferId = iAPRedeemCodeResponse.getExternalOfferId();
                    if (externalOfferId != null && !Gj.A.Q(externalOfferId)) {
                        bundle.putString("externa_offer_id", externalOfferId);
                    }
                    bundle.putString("sku_to_buy", iAPRedeemCodeResponse.getSkuId());
                    bundle.putBoolean("skip_offers_call", true);
                    O4.L l = new O4.L(false, false, R.id.amplify_redeem_code_fragment, false, false, -1, -1, -1, -1);
                    amplifyRedeemCodeFragment.r1().setHasNavigatedToGoslo(true);
                    M9.p.p(E1.M.g(amplifyRedeemCodeFragment), R.id.goslo_dialog_fragment, bundle, l, null, 8);
                    return;
                }
                iAPRedeemCodeResponse.getError();
                ErrorDialog dialog = iAPRedeemCodeResponse.getDialog();
                if (dialog != null) {
                    String message = dialog.getMessage();
                    String explanation = dialog.getExplanation();
                    String okButtonString = dialog.getOkButtonString();
                    AbstractC5989l4 abstractC5989l4 = amplifyRedeemCodeFragment.f38312a;
                    if (abstractC5989l4 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    abstractC5989l4.o0(true);
                    AbstractC5989l4 abstractC5989l5 = amplifyRedeemCodeFragment.f38312a;
                    if (abstractC5989l5 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    abstractC5989l5.f72851Z.f72701Y.setText(message);
                    AbstractC5989l4 abstractC5989l6 = amplifyRedeemCodeFragment.f38312a;
                    if (abstractC5989l6 == null) {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                    abstractC5989l6.f72851Z.f72700X.setText(explanation);
                    AbstractC5989l4 abstractC5989l7 = amplifyRedeemCodeFragment.f38312a;
                    if (abstractC5989l7 != null) {
                        abstractC5989l7.f72851Z.f72703a0.setText(okButtonString);
                        return;
                    } else {
                        kotlin.jvm.internal.l.m("mBinding");
                        throw null;
                    }
                }
                return;
            default:
                ListenNowFragment.y1((ListenNowFragment) baseActivityFragment, (T0) obj);
                return;
        }
    }
}
