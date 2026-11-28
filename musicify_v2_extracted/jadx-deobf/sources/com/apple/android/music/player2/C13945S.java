package com.apple.android.music.player2;

import kotlin.Unit;
import p196J4.C2806x;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.player2.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13945S implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoViewModel f48573a;

    public C13945S(FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f48573a = fullScreenVideoViewModel;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f48573a;
        C2806x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            long currentPosition = mediaBrowser.getCurrentPosition();
            long duration = mediaBrowser.getDuration();
            if (duration < 0) {
                duration = 0;
            }
            mediaBrowser.seekTo(Math.min(currentPosition + ((long) 10000), duration));
            fullScreenVideoViewModel.setArePlayerControlsVisible(true);
        }
        return Unit.f64582a;
    }
}
