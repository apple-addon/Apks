package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C13213m0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14098k implements InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseProfileEpoxyController f49059a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49060b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49061c;

    public /* synthetic */ C14098k(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str) {
        this.f49059a = baseProfileEpoxyController;
        this.f49060b = str;
        this.f49061c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f49059a;
        MediaEntity mediaEntity = this.f49061c;
        BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$33(baseProfileEpoxyController, this.f49060b, mediaEntity, (C13213m0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
