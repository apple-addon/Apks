package com.apple.android.music.search.fragments.viewpager;

import android.widget.CompoundButton;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49037a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f49038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f49039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.r f49040d;

    public /* synthetic */ x(int i10, PlaylistPageController playlistPageController, MediaEntity mediaEntity) {
        this.f49040d = playlistPageController;
        this.f49038b = mediaEntity;
        this.f49039c = i10;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f49037a) {
            case 0:
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$9$lambda$7(this.f49038b, (SearchResultsEpoxyController) this.f49040d, this.f49039c, compoundButton, z10);
                break;
            default:
                PlaylistPageController.addTrackModel$lambda$91$lambda$90$lambda$89((PlaylistPageController) this.f49040d, this.f49038b, this.f49039c, compoundButton, z10);
                break;
        }
    }

    public /* synthetic */ x(int i10, MediaEntity mediaEntity, SearchResultsEpoxyController searchResultsEpoxyController) {
        this.f49038b = mediaEntity;
        this.f49040d = searchResultsEpoxyController;
        this.f49039c = i10;
    }
}
