package com.apple.android.music.search.fragments.viewpager;

import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class B implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f48870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchResultsEpoxyController f48871b;

    public /* synthetic */ B(MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController) {
        this.f48870a = mediaEntity;
        this.f48871b = searchResultsEpoxyController;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        SearchResultsEpoxyController.buildModels$lambda$18$lambda$17(this.f48870a, this.f48871b, (Fa.n) abstractC3245w, (Fa.c) obj, i10);
    }
}
