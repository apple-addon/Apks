package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C13213m0;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14096j implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseProfileEpoxyController f49049a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49050b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49051c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f49052d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f49053e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f49054f;

    public /* synthetic */ C14096j(int i10, int i11, MediaEntity mediaEntity, BaseProfileEpoxyController baseProfileEpoxyController, String str, String str2) {
        this.f49049a = baseProfileEpoxyController;
        this.f49050b = str;
        this.f49051c = mediaEntity;
        this.f49052d = i10;
        this.f49053e = str2;
        this.f49054f = i11;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f49049a;
        MediaEntity mediaEntity = this.f49051c;
        String str = this.f49053e;
        int i11 = this.f49054f;
        BaseProfileEpoxyController.addLargeListD3BindingModel$lambda$32(baseProfileEpoxyController, this.f49050b, mediaEntity, this.f49052d, str, i11, (C13213m0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
