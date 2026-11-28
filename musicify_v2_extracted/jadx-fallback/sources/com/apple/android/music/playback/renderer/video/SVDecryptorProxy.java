package com.apple.android.music.playback.renderer.video;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface SVDecryptorProxy {
    int decryptSample(java.nio.ByteBuffer r1);

    int protectionType();

    void release();

    int trackType();
}
