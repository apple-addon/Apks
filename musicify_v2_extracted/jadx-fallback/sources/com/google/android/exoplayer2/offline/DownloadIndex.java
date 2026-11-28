package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DownloadIndex {
    com.google.android.exoplayer2.offline.Download getDownload(java.lang.String r1) throws java.io.IOException;

    com.google.android.exoplayer2.offline.DownloadCursor getDownloads(int... r1) throws java.io.IOException;
}
