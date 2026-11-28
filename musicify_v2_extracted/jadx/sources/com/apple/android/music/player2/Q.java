package com.apple.android.music.player2;

import J4.C1483x;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoViewModel f47292a;

    public Q(FullScreenVideoViewModel fullScreenVideoViewModel) {
        this.f47292a = fullScreenVideoViewModel;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        FullScreenVideoViewModel fullScreenVideoViewModel = this.f47292a;
        C1483x mediaBrowser = fullScreenVideoViewModel.getMediaBrowser();
        if (mediaBrowser != null) {
            if (fullScreenVideoViewModel.isPauseDisplayed()) {
                mediaBrowser.pause();
                fullScreenVideoViewModel.setArePlayerControlsVisible(true);
            } else {
                mediaBrowser.play();
            }
        }
        return Unit.f62964a;
    }
}
