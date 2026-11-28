package com.apple.android.music.common.actionsheet;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C4061s0;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.SleepTimer;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a0 implements com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f40915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f40916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f40917d;

    public /* synthetic */ a0(int i10, Serializable serializable, Object obj, Object obj2) {
        this.f40914a = i10;
        this.f40915b = serializable;
        this.f40916c = obj;
        this.f40917d = obj2;
    }

    @Override // com.airbnb.epoxy.b0
    public final void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        switch (this.f40914a) {
            case 0:
                SleepTimerEpoxyController.buildModels$lambda$4$lambda$3$lambda$2((d0.a) this.f40915b, (SleepTimer) this.f40916c, (SleepTimerEpoxyController) this.f40917d, (C4061s0) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
            default:
                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$84((Album) this.f40915b, (AlbumPageController) this.f40916c, (MediaEntity) this.f40917d, (p337q7.c) abstractC3245w, (p337q7.a) obj, i10);
                break;
        }
    }
}
