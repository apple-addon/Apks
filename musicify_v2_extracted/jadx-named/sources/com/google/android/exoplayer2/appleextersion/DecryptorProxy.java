package com.google.android.exoplayer2.appleextersion;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DecryptorProxy {
    int decryptSample(ByteBuffer byteBuffer);

    int protectionType();

    void release();

    int trackType();
}
