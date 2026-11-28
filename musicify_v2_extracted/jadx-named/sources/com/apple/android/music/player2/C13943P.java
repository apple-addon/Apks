package com.apple.android.music.player2;

import kotlin.Unit;
import p196J4.C2806x;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.player2.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13943P implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoViewModel f48571a;

    public C13943P(FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f48571a = fullScreenVideoViewModel;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f48571a;
        C2806x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.seekTo(Math.max(0L, mediaBrowser.getCurrentPosition() - ((long) 10000)));
            fullScreenVideoViewModel.setArePlayerControlsVisible(true);
        }
        return Unit.f64582a;
    }
}
