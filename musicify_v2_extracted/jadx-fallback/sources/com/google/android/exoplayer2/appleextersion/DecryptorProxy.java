package com.google.android.exoplayer2.appleextersion;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DecryptorProxy {
    int decryptSample(java.nio.ByteBuffer r1);

    int protectionType();

    void release();

    int trackType();
}
