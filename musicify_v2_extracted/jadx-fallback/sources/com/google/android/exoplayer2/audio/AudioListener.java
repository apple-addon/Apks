package com.google.android.exoplayer2.audio;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface AudioListener {
    default void onAudioAttributesChanged(com.google.android.exoplayer2.audio.AudioAttributes r1) {
            r0 = this;
            return
    }

    default void onAudioSessionId(int r1) {
            r0 = this;
            return
    }

    default void onVolumeChanged(float r1) {
            r0 = this;
            return
    }
}
