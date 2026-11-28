package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.m1;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4028u implements com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseProfileEpoxyController f47847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47849c;

    public /* synthetic */ C4028u(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str) {
        this.f47847a = baseProfileEpoxyController;
        this.f47848b = str;
        this.f47849c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47847a;
        MediaEntity mediaEntity = this.f47849c;
        BaseProfileEpoxyController.addStackedGridFVideoBindingModel$lambda$37(baseProfileEpoxyController, this.f47848b, mediaEntity, (m1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
