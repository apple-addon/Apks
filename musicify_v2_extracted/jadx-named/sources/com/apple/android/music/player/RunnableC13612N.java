package com.apple.android.music.player;

/* JADX INFO: renamed from: com.apple.android.music.player.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RunnableC13612N implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LyricsBackgroundLayerView f47346a;

    public RunnableC13612N(LyricsBackgroundLayerView lyricsBackgroundLayerView) {
        this.f47346a = lyricsBackgroundLayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LyricsBackgroundLayerView lyricsBackgroundLayerView = this.f47346a;
        lyricsBackgroundLayerView.setArtwork(lyricsBackgroundLayerView.f47323b);
        lyricsBackgroundLayerView.f47316Q = true;
    }
}
