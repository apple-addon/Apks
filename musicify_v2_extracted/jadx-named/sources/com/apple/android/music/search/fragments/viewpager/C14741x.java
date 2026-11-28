package com.apple.android.music.search.fragments.viewpager;

import android.widget.CompoundButton;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14741x implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f50404a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f50405b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f50406c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC10449r f50407d;

    public /* synthetic */ C14741x(int i10, PlaylistPageController playlistPageController, MediaEntity mediaEntity) {
        this.f50407d = playlistPageController;
        this.f50405b = mediaEntity;
        this.f50406c = i10;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f50404a) {
            case 0:
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$9$lambda$7(this.f50405b, (SearchResultsEpoxyController) this.f50407d, this.f50406c, compoundButton, z10);
                break;
            default:
                PlaylistPageController.addTrackModel$lambda$91$lambda$90$lambda$89((PlaylistPageController) this.f50407d, this.f50405b, this.f50406c, compoundButton, z10);
                break;
        }
    }

    public /* synthetic */ C14741x(int i10, MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController) {
        this.f50405b = mediaEntity;
        this.f50407d = searchResultsEpoxyController;
        this.f50406c = i10;
    }
}
