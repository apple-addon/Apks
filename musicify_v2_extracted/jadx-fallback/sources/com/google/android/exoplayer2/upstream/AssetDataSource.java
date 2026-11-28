package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class AssetDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource {
    private final android.content.res.AssetManager assetManager;
    private long bytesRemaining;
    private java.io.InputStream inputStream;
    private boolean opened;
    private android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    public static final class AssetDataSourceException extends java.io.IOException {
        public AssetDataSourceException(java.io.IOException r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    public AssetDataSource(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            android.content.res.AssetManager r2 = r2.getAssets()
            r1.assetManager = r2
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws com.google.android.exoplayer2.upstream.AssetDataSource.AssetDataSourceException {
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
            goto L22
        Le:
            r2 = move-exception
            goto L1c
        L10:
            r4.inputStream = r0
            boolean r0 = r4.opened
            if (r0 == 0) goto L1b
            r4.opened = r1
            r4.transferEnded()
        L1b:
            return
        L1c:
            com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException r3 = new com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException     // Catch: java.lang.Throwable -> Lc
            r3.<init>(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3     // Catch: java.lang.Throwable -> Lc
        L22:
            r4.inputStream = r0
            boolean r0 = r4.opened
            if (r0 == 0) goto L2d
            r4.opened = r1
            r4.transferEnded()
        L2d:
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
    public long open(com.google.android.exoplayer2.upstream.DataSpec r8) throws com.google.android.exoplayer2.upstream.AssetDataSource.AssetDataSourceException {
            r7 = this;
            android.net.Uri r0 = r8.uri     // Catch: java.io.IOException -> L6c
            r7.uri = r0     // Catch: java.io.IOException -> L6c
            java.lang.String r0 = r0.getPath()     // Catch: java.io.IOException -> L6c
            java.lang.Object r0 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r0)     // Catch: java.io.IOException -> L6c
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.io.IOException -> L6c
            java.lang.String r1 = "/android_asset/"
            boolean r1 = r0.startsWith(r1)     // Catch: java.io.IOException -> L6c
            r2 = 1
            if (r1 == 0) goto L1e
            r1 = 15
            java.lang.String r0 = r0.substring(r1)     // Catch: java.io.IOException -> L6c
            goto L2a
        L1e:
            java.lang.String r1 = "/"
            boolean r1 = r0.startsWith(r1)     // Catch: java.io.IOException -> L6c
            if (r1 == 0) goto L2a
            java.lang.String r0 = r0.substring(r2)     // Catch: java.io.IOException -> L6c
        L2a:
            r7.transferInitializing(r8)     // Catch: java.io.IOException -> L6c
            android.content.res.AssetManager r1 = r7.assetManager     // Catch: java.io.IOException -> L6c
            java.io.InputStream r0 = r1.open(r0, r2)     // Catch: java.io.IOException -> L6c
            r7.inputStream = r0     // Catch: java.io.IOException -> L6c
            long r3 = r8.position     // Catch: java.io.IOException -> L6c
            long r0 = r0.skip(r3)     // Catch: java.io.IOException -> L6c
            long r3 = r8.position     // Catch: java.io.IOException -> L6c
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L66
            long r0 = r8.length     // Catch: java.io.IOException -> L6c
            r3 = -1
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 == 0) goto L4c
            r7.bytesRemaining = r0     // Catch: java.io.IOException -> L6c
            goto L5e
        L4c:
            java.io.InputStream r0 = r7.inputStream     // Catch: java.io.IOException -> L6c
            int r0 = r0.available()     // Catch: java.io.IOException -> L6c
            long r0 = (long) r0     // Catch: java.io.IOException -> L6c
            r7.bytesRemaining = r0     // Catch: java.io.IOException -> L6c
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 != 0) goto L5e
            r7.bytesRemaining = r3     // Catch: java.io.IOException -> L6c
        L5e:
            r7.opened = r2
            r7.transferStarted(r8)
            long r7 = r7.bytesRemaining
            return r7
        L66:
            java.io.EOFException r7 = new java.io.EOFException     // Catch: java.io.IOException -> L6c
            r7.<init>()     // Catch: java.io.IOException -> L6c
            throw r7     // Catch: java.io.IOException -> L6c
        L6c:
            r7 = move-exception
            com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException r8 = new com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException
            r8.<init>(r7)
            throw r8
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r9, int r10, int r11) throws com.google.android.exoplayer2.upstream.AssetDataSource.AssetDataSourceException {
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
            com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException r8 = new com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException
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
            com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException r9 = new com.google.android.exoplayer2.upstream.AssetDataSource$AssetDataSourceException
            r9.<init>(r8)
            throw r9
    }
}
