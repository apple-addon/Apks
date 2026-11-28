package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C10582N;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14117y implements InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseProfileEpoxyController f49153a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49154b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49155c;

    public /* synthetic */ C14117y(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str) {
        this.f49153a = baseProfileEpoxyController;
        this.f49154b = str;
        this.f49155c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f49153a;
        MediaEntity mediaEntity = this.f49155c;
        BaseProfileEpoxyController.addConcertModel$lambda$5(baseProfileEpoxyController, this.f49154b, mediaEntity, (C10582N) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
