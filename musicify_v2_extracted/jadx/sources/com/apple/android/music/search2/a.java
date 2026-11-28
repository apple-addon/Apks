package com.apple.android.music.search2;

import Fa.l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecentlySearchedEpoxyController f49078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f49079b;

    public /* synthetic */ a(RecentlySearchedEpoxyController recentlySearchedEpoxyController, MediaEntity mediaEntity) {
        this.f49078a = recentlySearchedEpoxyController;
        this.f49079b = mediaEntity;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        RecentlySearchedEpoxyController.buildModels$lambda$8$lambda$7(this.f49078a, this.f49079b, (l) abstractC3245w, (Fa.c) obj, i10);
    }
}
