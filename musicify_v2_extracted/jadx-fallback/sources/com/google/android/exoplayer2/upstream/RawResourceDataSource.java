package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RawResourceDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource {
    public static final java.lang.String RAW_RESOURCE_SCHEME = "rawresource";
    private android.content.res.AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private java.io.InputStream inputStream;
    private boolean opened;
    private final android.content.res.Resources resources;
    private android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    public static class RawResourceDataSourceException extends java.io.IOException {
        public RawResourceDataSourceException(java.io.IOException r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public RawResourceDataSourceException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    public RawResourceDataSource(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            android.content.res.Resources r2 = r2.getResources()
            r1.resources = r2
            return
    }

    public static android.net.Uri buildRawResourceUri(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "rawresource:///"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            android.net.Uri r2 = android.net.Uri.parse(r2)
            return r2
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws com.google.android.exoplayer2.upstream.RawResourceDataSource.RawResourceDataSourceException {
            r4 = this;
            r0 = 0
            r4.uri = r0
            r1 = 0
            java.io.InputStream r2 = r4.inputStream     // Catch: java.lang.Throwable -> Lc java.io.IOException -> Le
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
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r3 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L1a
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
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r3 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> Lc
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
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r3 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L4c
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
    public long open(com.google.android.exoplayer2.upstream.DataSpec r7) throws com.google.android.exoplayer2.upstream.RawResourceDataSource.RawResourceDataSourceException {
            r6 = this;
            java.lang.String r0 = "Resource is compressed: "
            android.net.Uri r1 = r7.uri     // Catch: java.io.IOException -> L96
            r6.uri = r1     // Catch: java.io.IOException -> L96
            java.lang.String r2 = "rawresource"
            java.lang.String r3 = r1.getScheme()     // Catch: java.io.IOException -> L96
            boolean r2 = android.text.TextUtils.equals(r2, r3)     // Catch: java.io.IOException -> L96
            if (r2 == 0) goto L8e
            java.lang.String r2 = r1.getLastPathSegment()     // Catch: java.lang.NumberFormatException -> L86 java.io.IOException -> L96
            java.lang.Object r2 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r2)     // Catch: java.lang.NumberFormatException -> L86 java.io.IOException -> L96
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.NumberFormatException -> L86 java.io.IOException -> L96
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L86 java.io.IOException -> L96
            r6.transferInitializing(r7)     // Catch: java.io.IOException -> L96
            android.content.res.Resources r3 = r6.resources     // Catch: java.io.IOException -> L96
            android.content.res.AssetFileDescriptor r2 = r3.openRawResourceFd(r2)     // Catch: java.io.IOException -> L96
            r6.assetFileDescriptor = r2     // Catch: java.io.IOException -> L96
            if (r2 == 0) goto L74
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.io.IOException -> L96
            java.io.FileDescriptor r1 = r2.getFileDescriptor()     // Catch: java.io.IOException -> L96
            r0.<init>(r1)     // Catch: java.io.IOException -> L96
            r6.inputStream = r0     // Catch: java.io.IOException -> L96
            long r3 = r2.getStartOffset()     // Catch: java.io.IOException -> L96
            r0.skip(r3)     // Catch: java.io.IOException -> L96
            long r3 = r7.position     // Catch: java.io.IOException -> L96
            long r0 = r0.skip(r3)     // Catch: java.io.IOException -> L96
            long r3 = r7.position     // Catch: java.io.IOException -> L96
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L6e
            long r0 = r7.length     // Catch: java.io.IOException -> L96
            r3 = -1
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 == 0) goto L56
            r6.bytesRemaining = r0     // Catch: java.io.IOException -> L96
            goto L65
        L56:
            long r0 = r2.getLength()     // Catch: java.io.IOException -> L96
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L5f
            goto L63
        L5f:
            long r2 = r7.position     // Catch: java.io.IOException -> L96
            long r3 = r0 - r2
        L63:
            r6.bytesRemaining = r3     // Catch: java.io.IOException -> L96
        L65:
            r0 = 1
            r6.opened = r0
            r6.transferStarted(r7)
            long r6 = r6.bytesRemaining
            return r6
        L6e:
            java.io.EOFException r6 = new java.io.EOFException     // Catch: java.io.IOException -> L96
            r6.<init>()     // Catch: java.io.IOException -> L96
            throw r6     // Catch: java.io.IOException -> L96
        L74:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r6 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.io.IOException -> L96
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L96
            r7.<init>(r0)     // Catch: java.io.IOException -> L96
            r7.append(r1)     // Catch: java.io.IOException -> L96
            java.lang.String r7 = r7.toString()     // Catch: java.io.IOException -> L96
            r6.<init>(r7)     // Catch: java.io.IOException -> L96
            throw r6     // Catch: java.io.IOException -> L96
        L86:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r6 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.io.IOException -> L96
            java.lang.String r7 = "Resource identifier must be an integer."
            r6.<init>(r7)     // Catch: java.io.IOException -> L96
            throw r6     // Catch: java.io.IOException -> L96
        L8e:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r6 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.io.IOException -> L96
            java.lang.String r7 = "URI must use scheme rawresource"
            r6.<init>(r7)     // Catch: java.io.IOException -> L96
            throw r6     // Catch: java.io.IOException -> L96
        L96:
            r6 = move-exception
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r7 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            r7.<init>(r6)
            throw r7
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r9, int r10, int r11) throws com.google.android.exoplayer2.upstream.RawResourceDataSource.RawResourceDataSourceException {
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
            java.io.InputStream r0 = r8.inputStream     // Catch: java.io.IOException -> L49
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)     // Catch: java.io.IOException -> L49
            java.io.InputStream r0 = (java.io.InputStream) r0     // Catch: java.io.IOException -> L49
            int r9 = r0.read(r9, r10, r11)     // Catch: java.io.IOException -> L49
            if (r9 != r3) goto L3b
            long r8 = r8.bytesRemaining
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 != 0) goto L30
            return r3
        L30:
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r8 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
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
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r9 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException
            r9.<init>(r8)
            throw r9
    }
}
