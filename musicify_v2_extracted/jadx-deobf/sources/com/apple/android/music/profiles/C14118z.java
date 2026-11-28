package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10608a0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14118z implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseProfileEpoxyController f49156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49157b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49158c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f49159d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f49160e;

    public /* synthetic */ C14118z(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10) {
        this.f49156a = baseProfileEpoxyController;
        this.f49157b = str;
        this.f49158c = mediaEntity;
        this.f49159d = str2;
        this.f49160e = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f49156a;
        MediaEntity mediaEntity = this.f49158c;
        String str = this.f49159d;
        int i11 = this.f49160e;
        BaseProfileEpoxyController.addFeatureBindingModel$lambda$45(baseProfileEpoxyController, this.f49157b, mediaEntity, str, i11, (C10608a0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
