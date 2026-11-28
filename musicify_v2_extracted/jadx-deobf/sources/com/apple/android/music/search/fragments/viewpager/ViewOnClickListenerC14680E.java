package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ViewOnClickListenerC14680E implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50240a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f50241b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f50242c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC10449r f50243d;

    public /* synthetic */ ViewOnClickListenerC14680E(AbstractC10449r abstractC10449r, MediaEntity mediaEntity, int i10, int i11) {
        this.f50240a = i11;
        this.f50243d = abstractC10449r;
        this.f50241b = mediaEntity;
        this.f50242c = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f50240a) {
            case 0:
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$17$lambda$16((SearchResultsEpoxyController) this.f50243d, this.f50241b, this.f50242c, view);
                break;
            default:
                PlaylistPageController.m15361x782b2a8e((PlaylistPageController) this.f50243d, this.f50241b, this.f50242c, view);
                break;
        }
    }
}
