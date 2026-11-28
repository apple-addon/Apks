package com.apple.android.music.playback.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AudioFadeControlFactory {
    public AudioFadeControlFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.exoplayer2.AudioFadeControl createFadeControl(com.apple.android.music.playback.player.MediaPlayer r6, com.apple.android.music.playback.player.MediaPlayerContext r7, com.google.android.exoplayer2.Renderer[] r8, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r9, com.google.android.exoplayer2.AudioFadeControl.AudioFadeTransition r10) {
            com.apple.android.music.playback.player.PlayerAudioFadeControl r0 = new com.apple.android.music.playback.player.PlayerAudioFadeControl
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
