package com.apple.android.music.common.actionsheet;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.apple.android.music.C14614s0;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.SleepTimer;
import java.io.Serializable;
import p828q7.C21857a;
import p828q7.C21859c;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11656a0 implements InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42105a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Serializable f42106b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42107c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f42108d;

    public /* synthetic */ C11656a0(int i10, Serializable serializable, Object obj, Object obj2) {
        this.f42105a = i10;
        this.f42106b = serializable;
        this.f42107c = obj;
        this.f42108d = obj2;
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public final void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        switch (this.f42105a) {
            case 0:
                SleepTimerEpoxyController.buildModels$lambda$4$lambda$3$lambda$2((C11662d0.a) this.f42106b, (SleepTimer) this.f42107c, (SleepTimerEpoxyController) this.f42108d, (C14614s0) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
            default:
                AlbumPageController.buildModelsInternal$lambda$87$lambda$86$lambda$84((Album) this.f42106b, (AlbumPageController) this.f42107c, (MediaEntity) this.f42108d, (C21859c) abstractC10469w, (C21857a) obj, i10);
                break;
        }
    }
}
