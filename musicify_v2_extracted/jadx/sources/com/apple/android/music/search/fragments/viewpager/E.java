package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f48876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.r f48878d;

    public /* synthetic */ E(com.airbnb.epoxy.r rVar, MediaEntity mediaEntity, int i10, int i11) {
        this.f48875a = i11;
        this.f48878d = rVar;
        this.f48876b = mediaEntity;
        this.f48877c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f48875a) {
            case 0:
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$17$lambda$16((SearchResultsEpoxyController) this.f48878d, this.f48876b, this.f48877c, view);
                break;
            default:
                PlaylistPageController.addExtraSection$lambda$137$lambda$136$lambda$135$lambda$130$lambda$129$lambda$127((PlaylistPageController) this.f48878d, this.f48876b, this.f48877c, view);
                break;
        }
    }
}
