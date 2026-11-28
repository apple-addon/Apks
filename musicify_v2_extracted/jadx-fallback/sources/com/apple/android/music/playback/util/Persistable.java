package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface Persistable {
    void readFromByteArray(byte[] r1) throws java.io.IOException;

    void readFromInputStream(java.io.InputStream r1) throws java.io.IOException;

    byte[] writeToByteArray() throws java.io.IOException;

    void writeToOutputStream(java.io.OutputStream r1) throws java.io.IOException;
}
