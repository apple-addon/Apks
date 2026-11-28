package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f48870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController f48871b;

    public /* synthetic */ B(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r2) {
            r0 = this;
            r0.<init>()
            r0.f48870a = r1
            r0.f48871b = r2
            return
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            Fa.n r2 = (Fa.n) r2
            Fa.c r3 = (Fa.c) r3
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f48870a
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r1 = r1.f48871b
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController.g(r0, r1, r2, r3, r4)
            return
    }
}
