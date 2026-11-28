package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C13214m1;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14112t implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseProfileEpoxyController f49132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49133b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49134c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f49135d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f49136e;

    public /* synthetic */ C14112t(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10) {
        this.f49132a = baseProfileEpoxyController;
        this.f49133b = str;
        this.f49134c = mediaEntity;
        this.f49135d = str2;
        this.f49136e = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f49132a;
        MediaEntity mediaEntity = this.f49134c;
        String str = this.f49135d;
        int i11 = this.f49136e;
        BaseProfileEpoxyController.addStackedGridFVideoBindingModel$lambda$36(baseProfileEpoxyController, this.f49133b, mediaEntity, str, i11, (C13214m1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
