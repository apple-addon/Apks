package com.apple.android.music.collection.mediaapi.fragment;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.Typed2EpoxyController;
import com.apple.android.music.C3617l1;
import com.apple.android.music.C4189v0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3332x implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39320a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f39321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Typed2EpoxyController f39322c;

    public /* synthetic */ C3332x(MediaEntity mediaEntity, CollaboratorsEpoxyController collaboratorsEpoxyController) {
        this.f39321b = mediaEntity;
        this.f39322c = collaboratorsEpoxyController;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        switch (this.f39320a) {
            case 0:
                CollaboratorsEpoxyController.buildModels$lambda$6$lambda$5$lambda$4(this.f39321b, (CollaboratorsEpoxyController) this.f39322c, (C4189v0) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
            default:
                SongCreditsEpoxyController.buildModels$lambda$5$lambda$4((SongCreditsEpoxyController) this.f39322c, this.f39321b, (C3617l1) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
        }
    }

    public /* synthetic */ C3332x(SongCreditsEpoxyController songCreditsEpoxyController, MediaEntity mediaEntity) {
        this.f39322c = songCreditsEpoxyController;
        this.f39321b = mediaEntity;
    }
}
