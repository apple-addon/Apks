package com.apple.android.music.profiles;

import android.widget.CompoundButton;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;

/* JADX INFO: renamed from: com.apple.android.music.profiles.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14102m implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f49071a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC10449r f49072b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49073c;

    public /* synthetic */ C14102m(AbstractC10449r abstractC10449r, MediaEntity mediaEntity, int i10) {
        this.f49071a = i10;
        this.f49072b = abstractC10449r;
        this.f49073c = mediaEntity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        switch (this.f49071a) {
            case 0:
                BaseProfileEpoxyController.addSwipingChartItemA2$lambda$23$lambda$22$lambda$21((BaseProfileEpoxyController) this.f49072b, this.f49073c, compoundButton, z10);
                break;
            default:
                PlaylistPageController.addHeaderModel$lambda$10$lambda$9$lambda$8$lambda$7((PlaylistPageController) this.f49072b, (Playlist) this.f49073c, compoundButton, z10);
                break;
        }
    }
}
