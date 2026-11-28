package com.apple.android.music.search.fragments.viewpager;

import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49036a;

    public /* synthetic */ w(int i10) {
        this.f49036a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f49036a) {
            case 0:
                SearchResultsEpoxyController.buildModels$lambda$18$lambda$9$lambda$6(view);
                break;
            default:
                PlaylistPageController.addTrackModel$lambda$91$lambda$90$lambda$88(view);
                break;
        }
    }
}
