package com.apple.android.music.playback.renderer.video;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface SVDecryptorProxy {
    int decryptSample(ByteBuffer byteBuffer);

    int protectionType();

    void release();

    int trackType();
}
