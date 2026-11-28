package com.apple.android.music.profiles;

import android.widget.CompoundButton;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;

/* JADX INFO: renamed from: com.apple.android.music.profiles.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4021m implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.r f47784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47785c;

    public /* synthetic */ C4021m(com.airbnb.epoxy.r rVar, MediaEntity mediaEntity, int i10) {
        this.f47783a = i10;
        this.f47784b = rVar;
        this.f47785c = mediaEntity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f47783a) {
            case 0:
                BaseProfileEpoxyController.addSwipingChartItemA2$lambda$23$lambda$22$lambda$21((BaseProfileEpoxyController) this.f47784b, this.f47785c, compoundButton, z10);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7((PlaylistPageController) this.f47784b, (Playlist) this.f47785c, compoundButton, z10);
                break;
        }
    }
}
