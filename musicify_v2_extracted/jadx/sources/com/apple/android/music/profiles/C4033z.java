package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3250a0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4033z implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseProfileEpoxyController f47866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47867b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47868c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47869d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f47870e;

    public /* synthetic */ C4033z(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10) {
        this.f47866a = baseProfileEpoxyController;
        this.f47867b = str;
        this.f47868c = mediaEntity;
        this.f47869d = str2;
        this.f47870e = i10;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47866a;
        MediaEntity mediaEntity = this.f47868c;
        String str = this.f47869d;
        int i11 = this.f47870e;
        BaseProfileEpoxyController.addFeatureBindingModel$lambda$45(baseProfileEpoxyController, this.f47867b, mediaEntity, str, i11, (C3250a0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
