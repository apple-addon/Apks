package com.apple.android.music.commerce.billing.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/commerce/billing/viewmodel/OffersEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lcom/apple/android/music/commerce/model/FuseSkuDetails;", "viewModel", "Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;", "<init>", "(Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;)V", "getViewModel", "()Lcom/apple/android/music/commerce/billing/viewmodel/GoogleBillingViewModel;", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "buildModels", "", "data", "addHeader", "getPriceStringForDisplay", "fuseSku", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OffersEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<java.util.List<? extends com.apple.android.music.commerce.model.FuseSkuDetails>> {
    public static final int $stable = 8;
    private final java.lang.String TAG;
    private final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel viewModel;

    public OffersEpoxyController(com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r2) {
            r1 = this;
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.viewModel = r2
            java.lang.Class<com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController> r2 = com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController.class
            java.lang.String r2 = r2.getName()
            r1.TAG = r2
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$p(com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController r0) {
            java.lang.String r0 = r0.TAG
            return r0
    }

    private final void addHeader() {
            r2 = this;
            com.apple.android.music.I0 r0 = new com.apple.android.music.I0
            r0.<init>()
            java.lang.String r1 = "header"
            r0.p(r1)
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$addHeader$1$1 r1 = new com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$addHeader$1$1
            r1.<init>(r2)
            r0.t()
            r0.f38020k = r1
            r2.add(r0)
            return
    }

    private final java.lang.String getPriceStringForDisplay(com.apple.android.music.commerce.model.FuseSkuDetails r4) {
            r3 = this;
            r3 = 0
            if (r4 == 0) goto L8
            java.lang.String r0 = r4.getPriceFormatTemplate()
            goto L9
        L8:
            r0 = r3
        L9:
            if (r0 == 0) goto L1a
            java.lang.String r1 = r4.getOriginalPrice()
            if (r1 != 0) goto L13
            java.lang.String r1 = ""
        L13:
            java.lang.String r2 = "@@price@@"
            java.lang.String r0 = Gj.w.B(r0, r2, r1)
            goto L1b
        L1a:
            r0 = r3
        L1b:
            if (r4 == 0) goto L21
            com.apple.android.music.commerce.model.OfferType r3 = r4.getOfferType()
        L21:
            com.apple.android.music.commerce.model.OfferType r4 = com.apple.android.music.commerce.model.OfferType.FREE_TRIAL
            if (r3 != r4) goto L3e
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            r3 = 2132019230(0x7f14081e, float:1.967679E38)
            java.lang.String r4 = "getString(...)"
            java.lang.String r3 = J3.r.e(r3, r4)
            r4 = 1
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r0, r4)
            java.lang.String r3 = java.lang.String.format(r3, r4)
            return r3
        L3e:
            return r0
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(java.util.List<? extends com.apple.android.music.commerce.model.FuseSkuDetails> r1) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            r0.buildModels2(r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(java.util.List<? extends com.apple.android.music.commerce.model.FuseSkuDetails> r9) {
            r8 = this;
            r0 = 0
            r1 = 1
            r8.addHeader()
            if (r9 == 0) goto L9d
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        Le:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L9d
            java.lang.Object r3 = r2.next()
            com.apple.android.music.commerce.model.FuseSkuDetails r3 = (com.apple.android.music.commerce.model.FuseSkuDetails) r3
            r9.size()
            com.apple.android.music.H0 r4 = new com.apple.android.music.H0
            r4.<init>()
            java.lang.String r5 = r3.getSku()
            java.lang.String r6 = r3.getTitle()
            java.lang.CharSequence[] r7 = new java.lang.CharSequence[r1]
            r7[r0] = r6
            r4.q(r5, r7)
            java.lang.String r5 = r3.getTitle()
            boolean r6 = r3.isFamily()
            if (r6 == 0) goto L54
            com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
            r7 = 2132018499(0x7f140543, float:1.9675306E38)
            java.lang.String r6 = r6.getString(r7)
            java.lang.String r7 = " "
            java.lang.String r6 = J3.C1334e.a(r5, r7, r6)
            android.text.SpannableString r7 = new android.text.SpannableString
            r7.<init>(r6)
            goto L59
        L54:
            android.text.SpannableString r7 = new android.text.SpannableString
            r7.<init>(r5)
        L59:
            android.text.style.StyleSpan r6 = new android.text.style.StyleSpan
            r6.<init>(r1)
            if (r5 == 0) goto L65
            int r5 = r5.length()
            goto L66
        L65:
            r5 = r0
        L66:
            r7.setSpan(r6, r0, r5, r0)
            r4.t()
            r4.f38010x = r7
            java.lang.String r5 = r8.getPriceStringForDisplay(r3)
            r4.t()
            r4.f38011y = r5
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r5 = r8.viewModel
            com.apple.android.music.commerce.model.FuseSkuDetails r5 = r5.getSelectedOffer()
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L89
            r4.t()
            r4.l = r1
            goto L8e
        L89:
            r4.t()
            r4.l = r0
        L8e:
            com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1 r5 = new com.apple.android.music.commerce.billing.viewmodel.OffersEpoxyController$buildModels$1$1$1
            r5.<init>(r3, r8, r9)
            r4.t()
            r4.f38009k = r5
            r8.add(r4)
            goto Le
        L9d:
            return
    }

    public final com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel getViewModel() {
            r0 = this;
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r0 = r0.viewModel
            return r0
    }
}
