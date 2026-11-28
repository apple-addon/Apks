package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3775m0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4019k implements com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseProfileEpoxyController f47771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47773c;

    public /* synthetic */ C4019k(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str) {
        this.f47771a = baseProfileEpoxyController;
        this.f47772b = str;
        this.f47773c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47771a;
        MediaEntity mediaEntity = this.f47773c;
        BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$33(baseProfileEpoxyController, this.f47772b, mediaEntity, (C3775m0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
