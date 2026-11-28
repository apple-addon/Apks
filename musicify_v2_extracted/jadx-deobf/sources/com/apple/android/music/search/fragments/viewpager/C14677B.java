package com.apple.android.music.search.fragments.viewpager;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p119Fa.C1375c;
import p119Fa.C1386n;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14677B implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f50235a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SearchResultsEpoxyController f50236b;

    public /* synthetic */ C14677B(MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController) {
        this.f50235a = mediaEntity;
        this.f50236b = searchResultsEpoxyController;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        SearchResultsEpoxyController.buildModels$lambda$18$lambda$17(this.f50235a, this.f50236b, (C1386n) abstractC10469w, (C1375c) obj, i10);
    }
}
