package com.apple.android.music.player2;

import J4.C1483x;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47291a;

    public P(FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f47291a = fullScreenVideoViewModel;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f47291a;
        C1483x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.seekTo(Math.max(0L, mediaBrowser.getCurrentPosition() - ((long) 10000)));
            fullScreenVideoViewModel.setArePlayerControlsVisible(true);
        }
        return Unit.f62964a;
    }
}
