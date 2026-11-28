package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DataSource {

    /* JADX INFO: compiled from: MusicApp */
    public interface Factory {
        DataSource createDataSource();
    }

    void addTransferListener(TransferListener transferListener);

    void close() throws IOException;

    default long getDownloadDeadlineInMs() {
        return 0L;
    }

    default Map<String, List<String>> getResponseHeaders() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();

    boolean isReadingFromNetwork();

    default long licenseExpiryTimeInMillis() {
        return -1L;
    }

    long open(DataSpec dataSpec) throws IOException;

    int read(byte[] bArr, int i10, int i11) throws IOException;

    default void setDownloadDeadlineInMs(long j10) {
    }

    default void setPersistentEncryption(boolean z10) {
    }
}
