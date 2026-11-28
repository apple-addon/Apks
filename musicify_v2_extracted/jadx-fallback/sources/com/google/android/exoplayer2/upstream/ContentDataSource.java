package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ContentDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource {
    private android.content.res.AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private java.io.FileInputStream inputStream;
    private boolean opened;
    private final android.content.ContentResolver resolver;
    private android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    public static class ContentDataSourceException extends java.io.IOException {
        public ContentDataSourceException(java.io.IOException r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    public ContentDataSource(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            android.content.ContentResolver r2 = r2.getContentResolver()
            r1.resolver = r2
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws com.google.android.exoplayer2.upstream.ContentDataSource.ContentDataSourceException {
            r4 = this;
            r0 = 0
            r4.uri = r0
            r1 = 0
            java.io.FileInputStream r2 = r4.inputStream     // Catch: java.lang.Throwable -> Lc java.io.IOException -> Le
            if (r2 == 0) goto L10
            r2.close()     // Catch: java.lang.Throwable -> Lc java.io.IOException -> Le
            goto L10
        Lc:
            r2 = move-exception
            goto L42
        Le:
            r2 = move-exception
            goto L3c
        L10:
            r4.inputStream = r0
            android.content.res.AssetFileDescriptor r2 = r4.assetFileDescriptor     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1c
            if (r2 == 0) goto L1e
            r2.close()     // Catch: java.lang.Throwable -> L1a java.io.IOException -> L1c
            goto L1e
        L1a:
            r2 = move-exception
            goto L30
        L1c:
            r2 = move-exception
            goto L2a
        L1e:
            r4.assetFileDescriptor = r0
            boolean r0 = r4.opened
            if (r0 == 0) goto L29
            r4.opened = r1
            r4.transferEnded()
        L29:
            return
        L2a:
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r3 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L1a
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1a
            throw r3     // Catch: java.lang.Throwable -> L1a
        L30:
            r4.assetFileDescriptor = r0
            boolean r0 = r4.opened
            if (r0 == 0) goto L3b
            r4.opened = r1
            r4.transferEnded()
        L3b:
            throw r2
        L3c:
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r3 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> Lc
            r3.<init>(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3     // Catch: java.lang.Throwable -> Lc
        L42:
            r4.inputStream = r0
            android.content.res.AssetFileDescriptor r3 = r4.assetFileDescriptor     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            if (r3 == 0) goto L50
            r3.close()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            goto L50
        L4c:
            r2 = move-exception
            goto L62
        L4e:
            r2 = move-exception
            goto L5c
        L50:
            r4.assetFileDescriptor = r0
            boolean r0 = r4.opened
            if (r0 == 0) goto L5b
            r4.opened = r1
            r4.transferEnded()
        L5b:
            throw r2
        L5c:
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r3 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L4c
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L4c
            throw r3     // Catch: java.lang.Throwable -> L4c
        L62:
            r4.assetFileDescriptor = r0
            boolean r0 = r4.opened
            if (r0 == 0) goto L6d
            r4.opened = r1
            r4.transferEnded()
        L6d:
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.uri
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r10) throws com.google.android.exoplayer2.upstream.ContentDataSource.ContentDataSourceException {
            r9 = this;
            java.lang.String r0 = "Could not open file descriptor for: "
            android.net.Uri r1 = r10.uri     // Catch: java.io.IOException -> L81
            r9.uri = r1     // Catch: java.io.IOException -> L81
            r9.transferInitializing(r10)     // Catch: java.io.IOException -> L81
            android.content.ContentResolver r2 = r9.resolver     // Catch: java.io.IOException -> L81
            java.lang.String r3 = "r"
            android.content.res.AssetFileDescriptor r2 = r2.openAssetFileDescriptor(r1, r3)     // Catch: java.io.IOException -> L81
            r9.assetFileDescriptor = r2     // Catch: java.io.IOException -> L81
            if (r2 == 0) goto L6f
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.IOException -> L81
            java.io.FileDescriptor r1 = r2.getFileDescriptor()     // Catch: java.io.IOException -> L81
            r0.<init>(r1)     // Catch: java.io.IOException -> L81
            r9.inputStream = r0     // Catch: java.io.IOException -> L81
            long r3 = r2.getStartOffset()     // Catch: java.io.IOException -> L81
            long r5 = r10.position     // Catch: java.io.IOException -> L81
            long r5 = r5 + r3
            long r5 = r0.skip(r5)     // Catch: java.io.IOException -> L81
            long r5 = r5 - r3
            long r3 = r10.position     // Catch: java.io.IOException -> L81
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 != 0) goto L69
            long r3 = r10.length     // Catch: java.io.IOException -> L81
            r7 = -1
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 == 0) goto L3d
            r9.bytesRemaining = r3     // Catch: java.io.IOException -> L81
            goto L60
        L3d:
            long r1 = r2.getLength()     // Catch: java.io.IOException -> L81
            int r3 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r3 != 0) goto L5d
            java.nio.channels.FileChannel r0 = r0.getChannel()     // Catch: java.io.IOException -> L81
            long r1 = r0.size()     // Catch: java.io.IOException -> L81
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 != 0) goto L54
            goto L5a
        L54:
            long r3 = r0.position()     // Catch: java.io.IOException -> L81
            long r7 = r1 - r3
        L5a:
            r9.bytesRemaining = r7     // Catch: java.io.IOException -> L81
            goto L60
        L5d:
            long r1 = r1 - r5
            r9.bytesRemaining = r1     // Catch: java.io.IOException -> L81
        L60:
            r0 = 1
            r9.opened = r0
            r9.transferStarted(r10)
            long r9 = r9.bytesRemaining
            return r9
        L69:
            java.io.EOFException r9 = new java.io.EOFException     // Catch: java.io.IOException -> L81
            r9.<init>()     // Catch: java.io.IOException -> L81
            throw r9     // Catch: java.io.IOException -> L81
        L6f:
            java.io.FileNotFoundException r9 = new java.io.FileNotFoundException     // Catch: java.io.IOException -> L81
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L81
            r10.<init>(r0)     // Catch: java.io.IOException -> L81
            r10.append(r1)     // Catch: java.io.IOException -> L81
            java.lang.String r10 = r10.toString()     // Catch: java.io.IOException -> L81
            r9.<init>(r10)     // Catch: java.io.IOException -> L81
            throw r9     // Catch: java.io.IOException -> L81
        L81:
            r9 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r10 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException
            r10.<init>(r9)
            throw r10
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r9, int r10, int r11) throws com.google.android.exoplayer2.upstream.ContentDataSource.ContentDataSourceException {
            r8 = this;
            if (r11 != 0) goto L4
            r8 = 0
            return r8
        L4:
            long r0 = r8.bytesRemaining
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r3 = -1
            if (r2 != 0) goto Le
            return r3
        Le:
            r4 = -1
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L15
            goto L1b
        L15:
            long r6 = (long) r11
            long r0 = java.lang.Math.min(r0, r6)     // Catch: java.io.IOException -> L49
            int r11 = (int) r0     // Catch: java.io.IOException -> L49
        L1b:
            java.io.FileInputStream r0 = r8.inputStream     // Catch: java.io.IOException -> L49
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)     // Catch: java.io.IOException -> L49
            java.io.FileInputStream r0 = (java.io.FileInputStream) r0     // Catch: java.io.IOException -> L49
            int r9 = r0.read(r9, r10, r11)     // Catch: java.io.IOException -> L49
            if (r9 != r3) goto L3b
            long r8 = r8.bytesRemaining
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 != 0) goto L30
            return r3
        L30:
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r8 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException
            java.io.EOFException r9 = new java.io.EOFException
            r9.<init>()
            r8.<init>(r9)
            throw r8
        L3b:
            long r10 = r8.bytesRemaining
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L45
            long r0 = (long) r9
            long r10 = r10 - r0
            r8.bytesRemaining = r10
        L45:
            r8.bytesTransferred(r9)
            return r9
        L49:
            r8 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r9 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException
            r9.<init>(r8)
            throw r9
    }
}
