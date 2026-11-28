package com.apple.android.music.player2;

import kotlin.Unit;
import p196J4.C2806x;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25620s0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13954a0 implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoViewModel f48654a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25620s0 f48655b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f48656c;

    public C13954a0(FullScreenVideoViewModel fullScreenVideoViewModel, InterfaceC25620s0 interfaceC25620s0, InterfaceC25623t0<Boolean> interfaceC25623t0) {
        this.f48654a = fullScreenVideoViewModel;
        this.f48655b = interfaceC25620s0;
        this.f48656c = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        InterfaceC25620s0 interfaceC25620s0 = this.f48655b;
        long jMo31952m = interfaceC25620s0.mo31952m();
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f48654a;
        fullScreenVideoViewModel.notifyPlaybackPosition(jMo31952m);
        this.f48656c.setValue(Boolean.FALSE);
        fullScreenVideoViewModel.setArePlayerControlsVisible(true);
        C2806x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.seekTo(interfaceC25620s0.mo31952m());
        }
        return Unit.f64582a;
    }
}
