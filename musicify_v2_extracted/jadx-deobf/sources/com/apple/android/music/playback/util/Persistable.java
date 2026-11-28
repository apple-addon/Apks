package com.apple.android.music.playback.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface Persistable {
    void readFromByteArray(byte[] bArr) throws IOException;

    void readFromInputStream(InputStream inputStream) throws IOException;

    byte[] writeToByteArray() throws IOException;

    void writeToOutputStream(OutputStream outputStream) throws IOException;
}
