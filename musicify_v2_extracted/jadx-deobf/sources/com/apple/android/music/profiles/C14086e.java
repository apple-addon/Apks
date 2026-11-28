package com.apple.android.music.profiles;

import android.os.Bundle;
import android.view.View;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C10577L;
import com.apple.android.music.C10608a0;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.io.Serializable;

/* JADX INFO: renamed from: com.apple.android.music.profiles.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14086e implements InterfaceC10427i0, InterfaceC10419e0, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Serializable f49008a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f49009b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f49010c;

    public /* synthetic */ C14086e(AbstractC10449r abstractC10449r, Serializable serializable, Serializable serializable2) {
        this.f49009b = abstractC10449r;
        this.f49008a = serializable;
        this.f49010c = serializable2;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        BaseProfileEpoxyController baseProfileEpoxyController = (BaseProfileEpoxyController) this.f49009b;
        MediaEntity mediaEntity = (MediaEntity) this.f49010c;
        BaseProfileEpoxyController.addFeatureBindingModel$lambda$46(baseProfileEpoxyController, (String) this.f49008a, mediaEntity, (C10608a0) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("intent_key_is_from_top_songs", true);
        ((C11950t0) this.f49009b).m16103B0((Relationship) this.f49010c, view, (String) this.f49008a, bundle);
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$17((AlbumPageController) this.f49009b, (Album) this.f49008a, (Integer) this.f49010c, (C10577L) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    public /* synthetic */ C14086e(C11950t0 c11950t0, Relationship relationship, String str) {
        this.f49009b = c11950t0;
        this.f49010c = relationship;
        this.f49008a = str;
    }
}
