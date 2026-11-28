package com.apple.android.music.concerts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.mediaapi.models.MediaEntity, kotlin.Unit> {
    @Override // p308oi.l
    public final kotlin.Unit invoke(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.receiver
            com.apple.android.music.concerts.ConcertDetailsFragment r4 = (com.apple.android.music.concerts.ConcertDetailsFragment) r4
            int r0 = com.apple.android.music.concerts.ConcertDetailsFragment.f42721g
            r4.getClass()
            boolean r0 = r5 instanceof com.apple.android.music.mediaapi.models.RadioStation
            java.lang.String r1 = "requireContext(...)"
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L36
            com.apple.android.music.model.CollectionItemView r5 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r5, r3, r2, r3)
            boolean r0 = r5 instanceof com.apple.android.music.model.RadioStation
            if (r0 == 0) goto L23
            r3 = r5
            com.apple.android.music.model.RadioStation r3 = (com.apple.android.music.model.RadioStation) r3
        L23:
            if (r3 == 0) goto L54
            java.lang.String r5 = r4.f42726e
            r3.setRecommendationId(r5)
            android.content.Context r4 = r4.requireContext()
            kotlin.jvm.internal.l.f(r4, r1)
            r5 = 0
            com.apple.android.music.player.L0.G(r4, r3, r5)
            goto L54
        L36:
            com.apple.android.music.model.CollectionItemView r5 = com.apple.android.music.mediaapi.models.MediaEntity.toCollectionItemView$default(r5, r3, r2, r3)
            boolean r0 = r5 instanceof com.apple.android.music.model.BaseCollectionItemView
            if (r0 == 0) goto L41
            r3 = r5
            com.apple.android.music.model.BaseCollectionItemView r3 = (com.apple.android.music.model.BaseCollectionItemView) r3
        L41:
            if (r3 == 0) goto L54
            java.lang.String r5 = r4.f42726e
            r3.setRecommendationId(r5)
            F9.a r5 = F9.a.f4102h
            android.content.Context r4 = r4.requireContext()
            kotlin.jvm.internal.l.f(r4, r1)
            com.apple.android.music.player.L0.q(r5, r4, r3)
        L54:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
