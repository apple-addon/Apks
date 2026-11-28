package com.apple.android.music.profiles;

import android.os.Bundle;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3250a0;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.io.Serializable;

/* JADX INFO: renamed from: com.apple.android.music.profiles.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4013e implements com.airbnb.epoxy.i0, com.airbnb.epoxy.e0, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Serializable f47720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f47722c;

    public /* synthetic */ C4013e(com.airbnb.epoxy.r rVar, Serializable serializable, Serializable serializable2) {
        this.f47721b = rVar;
        this.f47720a = serializable;
        this.f47722c = serializable2;
    }

    @Override // com.airbnb.epoxy.i0
    public void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f47721b;
        MediaEntity mediaEntity = (MediaEntity) this.f47722c;
        BaseProfileEpoxyController.addFeatureBindingModel$lambda$46(baseProfileEpoxyController, (String) this.f47720a, mediaEntity, (C3250a0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("intent_key_is_from_top_songs", true);
        ((C3492t0) this.f47721b).B0((Relationship) this.f47722c, view, (String) this.f47720a, bundle);
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17((AlbumPageController) this.f47721b, (Album) this.f47720a, (Integer) this.f47722c, (com.apple.android.music.L) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    public /* synthetic */ C4013e(C3492t0 c3492t0, Relationship relationship, String str) {
        this.f47721b = c3492t0;
        this.f47722c = relationship;
        this.f47720a = str;
    }
}
