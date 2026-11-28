package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C13214m1;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14113u implements InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseProfileEpoxyController f49137a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49138b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49139c;

    public /* synthetic */ C14113u(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str) {
        this.f49137a = baseProfileEpoxyController;
        this.f49138b = str;
        this.f49139c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f49137a;
        MediaEntity mediaEntity = this.f49139c;
        BaseProfileEpoxyController.addStackedGridFVideoBindingModel$lambda$37(baseProfileEpoxyController, this.f49138b, mediaEntity, (C13214m1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
