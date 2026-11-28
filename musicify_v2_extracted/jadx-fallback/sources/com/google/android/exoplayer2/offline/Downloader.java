package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface Downloader {

    /* JADX INFO: compiled from: MusicApp */
    public interface ProgressListener {
        void onProgress(long r1, long r3, float r5);
    }

    void cancel();

    void download(com.google.android.exoplayer2.offline.Downloader.ProgressListener r1) throws java.lang.InterruptedException, java.io.IOException;

    void remove() throws java.lang.InterruptedException;
}
