package com.google.android.exoplayer2.offline;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface DownloadCursor extends java.io.Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    int getCount();

    com.google.android.exoplayer2.offline.Download getDownload();

    int getPosition();

    default boolean isAfterLast() {
            r2 = this;
            int r0 = r2.getCount()
            r1 = 1
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r2.getPosition()
            int r2 = r2.getCount()
            if (r0 != r2) goto L13
            return r1
        L13:
            r2 = 0
            return r2
    }

    default boolean isBeforeFirst() {
            r2 = this;
            int r0 = r2.getCount()
            r1 = 1
            if (r0 != 0) goto L8
            return r1
        L8:
            int r2 = r2.getPosition()
            r0 = -1
            if (r2 != r0) goto L10
            return r1
        L10:
            r2 = 0
            return r2
    }

    boolean isClosed();

    default boolean isFirst() {
            r1 = this;
            int r0 = r1.getPosition()
            if (r0 != 0) goto Le
            int r1 = r1.getCount()
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    default boolean isLast() {
            r2 = this;
            int r0 = r2.getCount()
            int r2 = r2.getPosition()
            int r1 = r0 + (-1)
            if (r2 != r1) goto L10
            if (r0 == 0) goto L10
            r2 = 1
            return r2
        L10:
            r2 = 0
            return r2
    }

    default boolean moveToFirst() {
            r1 = this;
            r0 = 0
            boolean r1 = r1.moveToPosition(r0)
            return r1
    }

    default boolean moveToLast() {
            r1 = this;
            int r0 = r1.getCount()
            int r0 = r0 + (-1)
            boolean r1 = r1.moveToPosition(r0)
            return r1
    }

    default boolean moveToNext() {
            r1 = this;
            int r0 = r1.getPosition()
            int r0 = r0 + 1
            boolean r1 = r1.moveToPosition(r0)
            return r1
    }

    boolean moveToPosition(int r1);

    default boolean moveToPrevious() {
            r1 = this;
            int r0 = r1.getPosition()
            int r0 = r0 + (-1)
            boolean r1 = r1.moveToPosition(r0)
            return r1
    }
}
