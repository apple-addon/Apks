package p485X8;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.R;
import com.apple.android.music.amplify.AmplifyRedeemCodeFragment;
import com.apple.android.music.commerce.model.ErrorDialog;
import com.apple.android.music.commerce.model.IAPRedeemCodeResponse;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.groupings.EditorialGroupingEpoxyController;
import com.apple.android.music.groupings.EditorialGroupingViewFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.mediaapi.models.EditorialElement;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1708A;
import p262M9.C3671p;
import p298O4.C4355L;
import p829q8.AbstractC22513l4;

/* JADX INFO: renamed from: X8.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7746v implements InterfaceC9141K {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26434a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseActivityFragment f26435b;

    public /* synthetic */ C7746v(BaseActivityFragment baseActivityFragment, int i10) {
        this.f26434a = i10;
        this.f26435b = baseActivityFragment;
    }

    @Override // androidx.lifecycle.InterfaceC9141K
    public final void onChanged(Object obj) {
        BaseActivityFragment baseActivityFragment = this.f26435b;
        switch (this.f26434a) {
            case 0:
                C11590T0 badgingResult = (C11590T0) obj;
                int i10 = EditorialGroupingViewFragment.f44472j;
                C19981l.m26525g(badgingResult, "badgingResult");
                EnumC11592U0 enumC11592U0 = badgingResult.f41890a;
                if ((enumC11592U0 == null ? -1 : EditorialGroupingViewFragment.C12428a.f44481a[enumC11592U0.ordinal()]) == 1) {
                    EditorialGroupingViewFragment editorialGroupingViewFragment = (EditorialGroupingViewFragment) baseActivityFragment;
                    C11590T0<List<EditorialElement>> value = editorialGroupingViewFragment.m16362r1().getGroupingsLiveResult().getValue();
                    if (value != null) {
                        C7739o0 value2 = editorialGroupingViewFragment.m16362r1().getExtrasLiveResult().getValue();
                        List<EditorialElement> list = value.f41892c;
                        Map map = (Map) badgingResult.f41892c;
                        editorialGroupingViewFragment.removeErrorPage();
                        EditorialGroupingEpoxyController editorialGroupingEpoxyController = editorialGroupingViewFragment.f44475c;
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
                int i11 = AmplifyRedeemCodeFragment.f39475k;
                AmplifyRedeemCodeFragment amplifyRedeemCodeFragment = (AmplifyRedeemCodeFragment) baseActivityFragment;
                if ((iAPRedeemCodeResponse != null ? iAPRedeemCodeResponse.getError() : null) == null || iAPRedeemCodeResponse.getDialog() == null) {
                    if ((iAPRedeemCodeResponse != null ? iAPRedeemCodeResponse.getError() : null) != null) {
                        iAPRedeemCodeResponse.getError();
                        return;
                    }
                    if (iAPRedeemCodeResponse == null || amplifyRedeemCodeFragment.m15221r1().getHasNavigatedToGoslo()) {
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
                    if (externalOfferId != null && !C1708A.m2860Q(externalOfferId)) {
                        bundle.putString("externa_offer_id", externalOfferId);
                    }
                    bundle.putString("sku_to_buy", iAPRedeemCodeResponse.getSkuId());
                    bundle.putBoolean("skip_offers_call", true);
                    C4355L c4355l = new C4355L(false, false, R.id.amplify_redeem_code_fragment, false, false, -1, -1, -1, -1);
                    amplifyRedeemCodeFragment.m15221r1().setHasNavigatedToGoslo(true);
                    C3671p.m5699p(C0953M.m1666g(amplifyRedeemCodeFragment), R.id.goslo_dialog_fragment, bundle, c4355l, null, 8);
                    return;
                }
                iAPRedeemCodeResponse.getError();
                ErrorDialog dialog = iAPRedeemCodeResponse.getDialog();
                if (dialog != null) {
                    String message = dialog.getMessage();
                    String explanation = dialog.getExplanation();
                    String okButtonString = dialog.getOkButtonString();
                    AbstractC22513l4 abstractC22513l4 = amplifyRedeemCodeFragment.f39476a;
                    if (abstractC22513l4 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22513l4.mo28967o0(true);
                    AbstractC22513l4 abstractC22513l5 = amplifyRedeemCodeFragment.f39476a;
                    if (abstractC22513l5 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22513l5.f74559Z.f74409Y.setText(message);
                    AbstractC22513l4 abstractC22513l6 = amplifyRedeemCodeFragment.f39476a;
                    if (abstractC22513l6 == null) {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                    abstractC22513l6.f74559Z.f74408X.setText(explanation);
                    AbstractC22513l4 abstractC22513l7 = amplifyRedeemCodeFragment.f39476a;
                    if (abstractC22513l7 != null) {
                        abstractC22513l7.f74559Z.f74411a0.setText(okButtonString);
                        return;
                    } else {
                        C19981l.m26531m("mBinding");
                        throw null;
                    }
                }
                return;
            default:
                ListenNowFragment.m16825y1((ListenNowFragment) baseActivityFragment, (C11590T0) obj);
                return;
        }
    }
}
