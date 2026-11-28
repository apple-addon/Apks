package com.google.android.exoplayer2.appleextersion;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DecryptoProxyWrapper {
    void createDecryptoProxy(com.google.android.exoplayer2.appleextersion.AppCryptoInfo r1);

    int decryptSample(java.nio.ByteBuffer r1);

    void destroyDecryptoProxy();

    boolean isDecryptoProxyValid();
}
