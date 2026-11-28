package com.apple.android.music.player2;

import kotlin.Unit;
import p196J4.C2806x;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.player2.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13944Q implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoViewModel f48572a;

    public C13944Q(FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f48572a = fullScreenVideoViewModel;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f48572a;
        C2806x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            if (fullScreenVideoViewModel.isPauseDisplayed()) {
                mediaBrowser.pause();
                fullScreenVideoViewModel.setArePlayerControlsVisible(true);
            } else {
                mediaBrowser.play();
            }
        }
        return Unit.f64582a;
    }
}
