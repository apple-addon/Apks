package com.apple.android.music.collection.mediaapi.fragment;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C12568l1;
import com.apple.android.music.C15602v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11035x implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40498a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f40499b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Typed2EpoxyController f40500c;

    public /* synthetic */ C11035x(MediaEntity mediaEntity, CollaboratorsEpoxyController collaboratorsEpoxyController) {
        this.f40499b = mediaEntity;
        this.f40500c = collaboratorsEpoxyController;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        switch (this.f40498a) {
            case 0:
                CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4(this.f40499b, (CollaboratorsEpoxyController) this.f40500c, (C15602v0) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
            default:
                SongCreditsEpoxyController.buildModels$lambda$5$lambda$4((SongCreditsEpoxyController) this.f40500c, this.f40499b, (C12568l1) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
        }
    }

    public /* synthetic */ C11035x(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity) {
        this.f40500c = songCreditsEpoxyController;
        this.f40499b = mediaEntity;
    }
}
