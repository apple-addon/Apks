package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3775m0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4018j implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseProfileEpoxyController f47761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f47765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f47766f;

    public /* synthetic */ C4018j(int i10, int i11, MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str, String str2) {
        this.f47761a = baseProfileEpoxyController;
        this.f47762b = str;
        this.f47763c = mediaEntity;
        this.f47764d = i10;
        this.f47765e = str2;
        this.f47766f = i11;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f47761a;
        MediaEntity mediaEntity = this.f47763c;
        String str = this.f47765e;
        int i11 = this.f47766f;
        BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$32(baseProfileEpoxyController, this.f47762b, mediaEntity, this.f47764d, str, i11, (C3775m0) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }
}
