package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C10582N;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14116x implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseProfileEpoxyController f49148a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f49149b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f49150c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f49151d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f49152e;

    public /* synthetic */ C14116x(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, String str2, int i10) {
        this.f49148a = baseProfileEpoxyController;
        this.f49149b = str;
        this.f49150c = mediaEntity;
        this.f49151d = str2;
        this.f49152e = i10;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = this.f49148a;
        MediaEntity mediaEntity = this.f49150c;
        String str = this.f49151d;
        int i11 = this.f49152e;
        BaseProfileEpoxyController.addConcertModel$lambda$4(baseProfileEpoxyController, this.f49149b, mediaEntity, str, i11, (C10582N) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }
}
