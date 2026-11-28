package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10427i0;
import com.apple.android.music.C14615s1;
import com.apple.android.music.mediaapi.models.MediaEntity;

/* JADX INFO: renamed from: com.apple.android.music.profiles.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14090g implements InterfaceC10427i0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f49023a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseProfileEpoxyController f49024b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f49025c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MediaEntity f49026d;

    public /* synthetic */ C14090g(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10) {
        this.f49023a = i10;
        this.f49024b = baseProfileEpoxyController;
        this.f49025c = str;
        this.f49026d = mediaEntity;
    }

    @Override // com.airbnb.epoxy.InterfaceC10427i0
    /* JADX INFO: renamed from: g */
    public final void mo218g(AbstractC10469w abstractC10469w, Object obj, int i10) {
        switch (this.f49023a) {
            case 0:
                BaseProfileEpoxyController baseProfileEpoxyController = this.f49024b;
                MediaEntity mediaEntity = this.f49026d;
                BaseProfileEpoxyController.addSwipingChartItemA2$lambda$24(baseProfileEpoxyController, this.f49025c, mediaEntity, (C14615s1) abstractC10469w, (AbstractC10432l.a) obj, i10);
                break;
            default:
                BaseProfileEpoxyController baseProfileEpoxyController2 = this.f49024b;
                MediaEntity mediaEntity2 = this.f49026d;
                if (i10 != 4) {
                    baseProfileEpoxyController2.onLogItemDurationOnScreen(mediaEntity2);
                    baseProfileEpoxyController2.onRemoveFromCurrentlyVisibleIds(mediaEntity2.getId());
                } else {
                    baseProfileEpoxyController2.onConfigureImpressions(this.f49025c, mediaEntity2);
                    baseProfileEpoxyController2.onAddToCurrentlyVisibleIds(mediaEntity2.getId());
                }
                break;
        }
    }
}
