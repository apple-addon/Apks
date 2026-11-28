package com.apple.android.music.search2;

import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import p119Fa.C1375c;
import p119Fa.C1384l;

/* JADX INFO: renamed from: com.apple.android.music.search2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14760a implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RecentlySearchedEpoxyController f50445a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f50446b;

    public /* synthetic */ C14760a(RecentlySearchedEpoxyController recentlySearchedEpoxyController, MediaEntity mediaEntity) {
        this.f50445a = recentlySearchedEpoxyController;
        this.f50446b = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        RecentlySearchedEpoxyController.buildModels$lambda$8$lambda$7(this.f50445a, this.f50446b, (C1384l) abstractC10469w, (C1375c) obj, i10);
    }
}
