package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.m1;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4027t implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseProfileEpoxyController f47842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f47845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f47846e;

    public /* synthetic */ C4027t(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10) {
        this.f47842a = baseProfileEpoxyController;
        this.f47843b = str;
        this.f47844c = mediaEntity;
        this.f47845d = str2;
        this.f47846e = i10;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47842a;
        MediaEntity mediaEntity = this.f47844c;
        String str = this.f47845d;
        int i11 = this.f47846e;
        BaseProfileEpoxyController.addStackedGridFVideoBindingModel$lambda$36(baseProfileEpoxyController, this.f47843b, mediaEntity, str, i11, (m1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
