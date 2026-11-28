package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DataSource {

    /* JADX INFO: compiled from: MusicApp */
    public interface Factory {
        com.google.android.exoplayer2.upstream.DataSource createDataSource();
    }

    void addTransferListener(com.google.android.exoplayer2.upstream.TransferListener r1);

    void close() throws java.io.IOException;

    default long getDownloadDeadlineInMs() {
            r2 = this;
            r0 = 0
            return r0
    }

    default java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r0 = this;
            java.util.Map r0 = java.util.Collections.EMPTY_MAP
            return r0
    }

    android.net.Uri getUri();

    boolean isReadingFromNetwork();

    default long licenseExpiryTimeInMillis() {
            r2 = this;
            r0 = -1
            return r0
    }

    long open(com.google.android.exoplayer2.upstream.DataSpec r1) throws java.io.IOException;

    int read(byte[] r1, int r2, int r3) throws java.io.IOException;

    default void setDownloadDeadlineInMs(long r1) {
            r0 = this;
            return
    }

    default void setPersistentEncryption(boolean r1) {
            r0 = this;
            return
    }
}
