package com.apple.android.music.commerce.billing.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController$addHeader$1$1", "Lcom/airbnb/epoxy/b0;", "Lcom/apple/android/music/I0;", "Lcom/airbnb/epoxy/l$a;", "model", "view", "", "position", "", "onModelBound", "(Lcom/apple/android/music/I0;Lcom/airbnb/epoxy/l$a;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffersEpoxyController$addHeader$1$1 implements com.airbnb.epoxy.b0<com.apple.android.music.I0, com.airbnb.epoxy.AbstractC3235l.a> {
    final /* synthetic */ com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController this$0;

    public OffersEpoxyController$addHeader$1$1(com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r0, android.view.View r1) {
            onModelBound$lambda$0(r0, r1)
            return
    }

    private static final void onModelBound$lambda$0(com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r0, android.view.View r1) {
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r0.getViewModel()
            r0.closePage()
            return
    }

    @Override // com.airbnb.epoxy.b0
    public /* bridge */ /* synthetic */ void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            r0 = this;
            com.apple.android.music.I0 r1 = (com.apple.android.music.I0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            r0.onModelBound(r1, r2, r3)
            return
    }

    public void onModelBound(com.apple.android.music.I0 r1, com.airbnb.epoxy.AbstractC3235l.a r2, int r3) {
            r0 = this;
            if (r2 == 0) goto L1e
            androidx.databinding.ViewDataBinding r1 = r2.f37500a
            if (r1 == 0) goto L1e
            android.view.View r1 = r1.f30564d
            if (r1 == 0) goto L1e
            r2 = 2131362404(0x7f0a0264, float:1.8344588E38)
            android.view.View r1 = r1.findViewById(r2)
            if (r1 == 0) goto L1e
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r0 = r0.this$0
            com.apple.android.music.collection.mediaapi.fragment.t r2 = new com.apple.android.music.collection.mediaapi.fragment.t
            r3 = 1
            r2.<init>(r0, r3)
            r1.setOnClickListener(r2)
        L1e:
            return
    }
}
