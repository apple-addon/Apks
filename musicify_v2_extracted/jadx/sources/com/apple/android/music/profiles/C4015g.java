package com.apple.android.music.profiles;

import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.s1;

/* JADX INFO: renamed from: com.apple.android.music.profiles.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4015g implements com.airbnb.epoxy.i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProfileEpoxyController f47736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f47737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f47738d;

    public /* synthetic */ C4015g(BaseProfileEpoxyController baseProfileEpoxyController, String str, MediaEntity mediaEntity, int i10) {
        this.f47735a = i10;
        this.f47736b = baseProfileEpoxyController;
        this.f47737c = str;
        this.f47738d = mediaEntity;
    }

    @Override // com.airbnb.epoxy.i0
    public final void g(AbstractC3245w abstractC3245w, Object obj, int i10) {
        switch (this.f47735a) {
            case 0:
                BaseProfileEpoxyController baseProfileEpoxyController = this.f47736b;
                MediaEntity mediaEntity = this.f47738d;
                BaseProfileEpoxyController.addSwipingChartItemA2$lambda$24(baseProfileEpoxyController, this.f47737c, mediaEntity, (s1) abstractC3245w, (AbstractC3235l.a) obj, i10);
                break;
            default:
                BaseProfileEpoxyController baseProfileEpoxyController2 = this.f47736b;
                MediaEntity mediaEntity2 = this.f47738d;
                if (i10 != 4) {
                    baseProfileEpoxyController2.onLogItemDurationOnScreen(mediaEntity2);
                    baseProfileEpoxyController2.onRemoveFromCurrentlyVisibleIds(mediaEntity2.getId());
                } else {
                    baseProfileEpoxyController2.onConfigureImpressions(this.f47737c, mediaEntity2);
                    baseProfileEpoxyController2.onAddToCurrentlyVisibleIds(mediaEntity2.getId());
                }
                break;
        }
    }
}
