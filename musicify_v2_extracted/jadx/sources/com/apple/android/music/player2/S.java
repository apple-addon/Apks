package com.apple.android.music.player2;

import J4.C1483x;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47293a;

    public S(FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f47293a = fullScreenVideoViewModel;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f47293a;
        C1483x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            long currentPosition = mediaBrowser.getCurrentPosition();
            long duration = mediaBrowser.getDuration();
            if (duration < 0) {
                duration = 0;
            }
            mediaBrowser.seekTo(Math.min(currentPosition + ((long) 10000), duration));
            fullScreenVideoViewModel.setArePlayerControlsVisible(true);
        }
        return Unit.f62964a;
    }
}
