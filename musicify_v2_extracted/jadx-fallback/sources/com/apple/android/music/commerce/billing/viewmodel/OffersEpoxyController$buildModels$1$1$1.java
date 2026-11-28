package com.apple.android.music.commerce.billing.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$buildModels$1$1$1", "Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/H0;", "Lcom/airbnb/epoxy/l$a;", "model", "view", "", "position", "", "onModelBound", "(Lcom/apple/android/music/H0;Lcom/airbnb/epoxy/l$a;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffersEpoxyController$buildModels$1$1$1 implements com.airbnb.epoxy.b0<com.apple.android.music.H0, com.airbnb.epoxy.AbstractC3235l.a> {
    final /* synthetic */ java.util.List<com.apple.android.music.commerce.model.FuseSkuDetails> $data;
    final /* synthetic */ com.apple.android.music.commerce.model.FuseSkuDetails $offer;
    final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController this$0;

    public OffersEpoxyController$buildModels$1$1$1(com.apple.android.music.commerce.model.FuseSkuDetails r1, com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r2, java.util.List<? extends com.apple.android.music.commerce.model.FuseSkuDetails> r3) {
            r0 = this;
            r0.$offer = r1
            r0.this$0 = r2
            r0.$data = r3
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r0, com.apple.android.music.commerce.model.FuseSkuDetails r1, java.util.List r2, android.view.View r3) {
            onModelBound$lambda$0(r0, r1, r2, r3)
            return
    }

    private static final void onModelBound$lambda$0(com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r1, com.apple.android.music.commerce.model.FuseSkuDetails r2, java.util.List r3, android.view.View r4) {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r1.getViewModel()
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = r4.getSelectedOffer()
            if (r4 == 0) goto Le
            r0 = 0
            r4.setSelectedSku(r0)
        Le:
            r4 = 1
            r2.setSelectedSku(r4)
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController.access$getTAG$p(r1)
            r2.getSku()
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r1.getViewModel()
            r4.updateUserSelectedOffer(r2)
            r1.setData(r3)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public /* bridge */ /* synthetic */ void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            r0 = this;
            com.apple.android.music.H0 r1 = (com.apple.android.music.H0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            r0.onModelBound(r1, r2, r3)
            return
    }

    public void onModelBound(com.apple.android.music.H0 r2, com.airbnb.epoxy.AbstractC3235l.a r3, int r4) {
            r1 = this;
            com.apple.android.music.commerce.model.FuseSkuDetails r2 = r1.$offer
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r4 = r1.this$0
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r4 = r4.getViewModel()
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = r4.getSelectedOffer()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L21
            if (r3 == 0) goto L2f
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            if (r2 == 0) goto L2f
            android.view.View r2 = r2.f30564d
            if (r2 == 0) goto L2f
            r4 = 1
            r2.setSelected(r4)
            goto L2f
        L21:
            if (r3 == 0) goto L2f
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            if (r2 == 0) goto L2f
            android.view.View r2 = r2.f30564d
            if (r2 == 0) goto L2f
            r4 = 0
            r2.setSelected(r4)
        L2f:
            if (r3 == 0) goto L47
            androidx.databinding.ViewDataBinding r2 = r3.f37500a
            if (r2 == 0) goto L47
            android.view.View r2 = r2.f30564d
            if (r2 == 0) goto L47
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r3 = r1.this$0
            com.apple.android.music.commerce.model.FuseSkuDetails r4 = r1.$offer
            java.util.List<com.apple.android.music.commerce.model.FuseSkuDetails> r1 = r1.$data
            com.apple.android.music.commerce.billing.viewmodel.b r0 = new com.apple.android.music.commerce.billing.viewmodel.b
            r0.<init>(r4, r3, r1)
            r2.setOnClickListener(r0)
        L47:
            return
    }
}
