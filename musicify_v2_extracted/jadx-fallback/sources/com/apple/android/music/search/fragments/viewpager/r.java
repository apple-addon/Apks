package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements com.airbnb.epoxy.b0, com.airbnb.epoxy.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f49027a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f49029c;

    public /* synthetic */ r(com.apple.android.music.mediaapi.models.MediaEntity r1, java.lang.Object r2, java.lang.Object r3) {
            r0 = this;
            r0.f49027a = r1
            r0.f49028b = r2
            r0.f49029c = r3
            r0.<init>()
            return
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r5, java.lang.Object r6, android.view.View r7, int r8) {
            r4 = this;
            com.apple.android.music.G0 r5 = (com.apple.android.music.G0) r5
            com.airbnb.epoxy.l$a r6 = (com.airbnb.epoxy.AbstractC3235l.a) r6
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r4.f49027a
            com.apple.android.music.mediaapi.models.Recommendation r5 = (com.apple.android.music.mediaapi.models.Recommendation) r5
            r6 = 0
            r8 = 1
            com.apple.android.music.model.CollectionItemView r6 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r5, r6, r8, r6)
            java.lang.Object r8 = r4.f49028b
            com.apple.android.music.common.S0 r8 = (com.apple.android.music.common.S0) r8
            com.apple.android.music.common.t0 r8 = (com.apple.android.music.common.C3492t0) r8
            r0 = 0
            java.util.ArrayList r8 = r8.L(r0, r6)
            java.util.Iterator r0 = r8.iterator()
        L1d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L35
            java.lang.Object r1 = r0.next()
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r2 = "data.reco.dataSetId"
            boolean r3 = r1.containsKey(r2)
            if (r3 == 0) goto L1d
            r1.remove(r2)
            goto L1d
        L35:
            java.lang.String r0 = "seeAll"
            java.lang.Object r4 = r4.f49029c
            android.content.Context r4 = (android.content.Context) r4
            com.apple.android.music.metrics.b.K(r4, r6, r0, r8)
            java.lang.String r4 = r5.getUrl()
            p200j8.w.b(r7, r4)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r7, java.lang.Object r8, int r9) {
            r6 = this;
            r3 = r7
            Fa.g r3 = (Fa.g) r3
            r4 = r8
            Fa.c r4 = (Fa.c) r4
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.f49027a
            java.lang.Object r7 = r6.f49028b
            r1 = r7
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController r1 = (com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController) r1
            java.lang.Object r6 = r6.f49029c
            r2 = r6
            com.apple.android.music.mediaapi.models.Search2Hint r2 = (com.apple.android.music.mediaapi.models.Search2Hint) r2
            r5 = r9
            com.apple.android.music.search.fragments.viewpager.SearchHintsEpoxyController.e(r0, r1, r2, r3, r4, r5)
            return
    }
}
