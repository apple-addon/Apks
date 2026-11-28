package com.apple.android.music.commerce.billing.viewmodel;

import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.b0;
import com.apple.android.music.H0;
import com.apple.android.music.commerce.model.FuseSkuDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1", "Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/H0;", "Lcom/airbnb/epoxy/l$a;", "model", "view", "", "position", "", "onModelBound", "(Lcom/apple/android/music/H0;Lcom/airbnb/epoxy/l$a;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffersEpoxyController$buildModels$1$1$1 implements b0<H0, AbstractC3235l.a> {
    final /* synthetic */ List<FuseSkuDetails> $data;
    final /* synthetic */ FuseSkuDetails $offer;
    final /* synthetic */ OffersEpoxyController this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public OffersEpoxyController$buildModels$1$1$1(FuseSkuDetails fuseSkuDetails, OffersEpoxyController offersEpoxyController, List<? extends FuseSkuDetails> list) {
        this.$offer = fuseSkuDetails;
        this.this$0 = offersEpoxyController;
        this.$data = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onModelBound$lambda$0(OffersEpoxyController offersEpoxyController, FuseSkuDetails fuseSkuDetails, List list, View view) {
        FuseSkuDetails selectedOffer = offersEpoxyController.getViewModel().getSelectedOffer();
        if (selectedOffer != null) {
            selectedOffer.setSelectedSku(false);
        }
        fuseSkuDetails.setSelectedSku(true);
        String unused = offersEpoxyController.TAG;
        fuseSkuDetails.getSku();
        offersEpoxyController.getViewModel().updateUserSelectedOffer(fuseSkuDetails);
        offersEpoxyController.setData(list);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(H0 model, AbstractC3235l.a view, int position) {
        ViewDataBinding viewDataBinding;
        View view2;
        ViewDataBinding viewDataBinding2;
        View view3;
        ViewDataBinding viewDataBinding3;
        View view4;
        if (l.c(this.$offer, this.this$0.getViewModel().getSelectedOffer())) {
            if (view != null && (viewDataBinding3 = view.f37500a) != null && (view4 = viewDataBinding3.f30564d) != null) {
                view4.setSelected(true);
            }
        } else if (view != null && (viewDataBinding = view.f37500a) != null && (view2 = viewDataBinding.f30564d) != null) {
            view2.setSelected(false);
        }
        if (view == null || (viewDataBinding2 = view.f37500a) == null || (view3 = viewDataBinding2.f30564d) == null) {
            return;
        }
        final OffersEpoxyController offersEpoxyController = this.this$0;
        final FuseSkuDetails fuseSkuDetails = this.$offer;
        final List<FuseSkuDetails> list = this.$data;
        view3.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.commerce.billing.viewmodel.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                OffersEpoxyController$buildModels$1$1$1.onModelBound$lambda$0(offersEpoxyController, fuseSkuDetails, list, view5);
            }
        });
    }
}
