package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LyricsBackgroundLayerView f46078a;

    public N(LyricsBackgroundLayerView lyricsBackgroundLayerView) {
        this.f46078a = lyricsBackgroundLayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LyricsBackgroundLayerView lyricsBackgroundLayerView = this.f46078a;
        lyricsBackgroundLayerView.setArtwork(lyricsBackgroundLayerView.f46057b);
        lyricsBackgroundLayerView.f46050Q = true;
    }
}
