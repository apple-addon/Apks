package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4032y implements com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseProfileEpoxyController f47863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47865c;

    public /* synthetic */ C4032y(MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str) {
        this.f47863a = baseProfileEpoxyController;
        this.f47864b = str;
        this.f47865c = mediaEntity;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47863a;
        MediaEntity mediaEntity = this.f47865c;
        BaseProfileEpoxyController.addConcertModel$lambda$5(baseProfileEpoxyController, this.f47864b, mediaEntity, (com.apple.android.music.N) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
