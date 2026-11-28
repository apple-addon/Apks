package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.LyricsBackgroundLayerView f46078a;

    public N(com.apple.android.music.player.LyricsBackgroundLayerView r1) {
            r0 = this;
            r0.<init>()
            r0.f46078a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            com.apple.android.music.player.LyricsBackgroundLayerView r1 = r1.f46078a
            android.graphics.Bitmap r0 = r1.f46057b
            r1.setArtwork(r0)
            r0 = 1
            r1.f46050Q = r0
            return
    }
}
