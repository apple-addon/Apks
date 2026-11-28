package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FileDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource {
    private long bytesRemaining;
    private java.io.RandomAccessFile file;
    private boolean opened;
    private android.net.Uri uri;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory implements com.google.android.exoplayer2.upstream.DataSource.Factory {
        private com.google.android.exoplayer2.upstream.TransferListener listener;

        public Factory() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public /* bridge */ /* synthetic */ com.google.android.exoplayer2.upstream.DataSource createDataSource() {
                r0 = this;
                com.google.android.exoplayer2.upstream.FileDataSource r0 = r0.createDataSource()
                return r0
        }

        @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
        public com.google.android.exoplayer2.upstream.FileDataSource createDataSource() {
                r1 = this;
                com.google.android.exoplayer2.upstream.FileDataSource r0 = new com.google.android.exoplayer2.upstream.FileDataSource
                r0.<init>()
                com.google.android.exoplayer2.upstream.TransferListener r1 = r1.listener
                if (r1 == 0) goto Lc
                r0.addTransferListener(r1)
            Lc:
                return r0
        }

        public com.google.android.exoplayer2.upstream.FileDataSource.Factory setListener(com.google.android.exoplayer2.upstream.TransferListener r1) {
                r0 = this;
                r0.listener = r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class FileDataSourceException extends java.io.IOException {
        public FileDataSourceException(java.io.IOException r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public FileDataSourceException(java.lang.String r1, java.io.IOException r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }
    }

    public FileDataSource() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    private static java.io.RandomAccessFile openLocalFile(android.net.Uri r7) throws com.google.android.exoplayer2.upstream.FileDataSource.FileDataSourceException {
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch: java.io.FileNotFoundException -> L12
            java.lang.String r1 = r7.getPath()     // Catch: java.io.FileNotFoundException -> L12
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)     // Catch: java.io.FileNotFoundException -> L12
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.io.FileNotFoundException -> L12
            java.lang.String r2 = "r"
            r0.<init>(r1, r2)     // Catch: java.io.FileNotFoundException -> L12
            return r0
        L12:
            r0 = move-exception
            java.lang.String r1 = r7.getQuery()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L2e
            java.lang.String r1 = r7.getFragment()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L28
            goto L2e
        L28:
            com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException r7 = new com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException
            r7.<init>(r0)
            throw r7
        L2e:
            com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException r1 = new com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException
            java.lang.String r2 = r7.getPath()
            java.lang.String r3 = r7.getQuery()
            java.lang.String r7 = r7.getFragment()
            java.lang.String r4 = "uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path="
            java.lang.String r5 = ",query="
            java.lang.String r6 = ",fragment="
            java.lang.StringBuilder r2 = A6.m.b(r4, r2, r5, r3, r6)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            r1.<init>(r7, r0)
            throw r1
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws com.google.android.exoplayer2.upstream.FileDataSource.FileDataSourceException {
            r4 = this;
            r0 = 0
            r4.uri = r0
            r1 = 0
            java.io.RandomAccessFile r2 = r4.file     // Catch: java.lang.Throwable -> Lc java.io.IOException -> Le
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
            r4.file = r0
            boolean r0 = r4.opened
            if (r0 == 0) goto L1b
            r4.opened = r1
            r4.transferEnded()
        L1b:
            return
        L1c:
            com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException r3 = new com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException     // Catch: java.lang.Throwable -> Lc
            r3.<init>(r2)     // Catch: java.lang.Throwable -> Lc
            throw r3     // Catch: java.lang.Throwable -> Lc
        L22:
            r4.file = r0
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
    public long open(com.google.android.exoplayer2.upstream.DataSpec r5) throws com.google.android.exoplayer2.upstream.FileDataSource.FileDataSourceException {
            r4 = this;
            android.net.Uri r0 = r5.uri     // Catch: java.io.IOException -> L3a
            r4.uri = r0     // Catch: java.io.IOException -> L3a
            r4.transferInitializing(r5)     // Catch: java.io.IOException -> L3a
            java.io.RandomAccessFile r0 = openLocalFile(r0)     // Catch: java.io.IOException -> L3a
            r4.file = r0     // Catch: java.io.IOException -> L3a
            long r1 = r5.position     // Catch: java.io.IOException -> L3a
            r0.seek(r1)     // Catch: java.io.IOException -> L3a
            long r0 = r5.length     // Catch: java.io.IOException -> L3a
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L23
            java.io.RandomAccessFile r0 = r4.file     // Catch: java.io.IOException -> L3a
            long r0 = r0.length()     // Catch: java.io.IOException -> L3a
            long r2 = r5.position     // Catch: java.io.IOException -> L3a
            long r0 = r0 - r2
        L23:
            r4.bytesRemaining = r0     // Catch: java.io.IOException -> L3a
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L34
            r0 = 1
            r4.opened = r0
            r4.transferStarted(r5)
            long r4 = r4.bytesRemaining
            return r4
        L34:
            java.io.EOFException r4 = new java.io.EOFException     // Catch: java.io.IOException -> L3a
            r4.<init>()     // Catch: java.io.IOException -> L3a
            throw r4     // Catch: java.io.IOException -> L3a
        L3a:
            r4 = move-exception
            com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException r5 = new com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException
            r5.<init>(r4)
            throw r5
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r6, int r7, int r8) throws com.google.android.exoplayer2.upstream.FileDataSource.FileDataSourceException {
            r5 = this;
            if (r8 != 0) goto L4
            r5 = 0
            return r5
        L4:
            long r0 = r5.bytesRemaining
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto Le
            r5 = -1
            return r5
        Le:
            java.io.RandomAccessFile r0 = r5.file     // Catch: java.io.IOException -> L2e
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)     // Catch: java.io.IOException -> L2e
            java.io.RandomAccessFile r0 = (java.io.RandomAccessFile) r0     // Catch: java.io.IOException -> L2e
            long r1 = r5.bytesRemaining     // Catch: java.io.IOException -> L2e
            long r3 = (long) r8     // Catch: java.io.IOException -> L2e
            long r1 = java.lang.Math.min(r1, r3)     // Catch: java.io.IOException -> L2e
            int r8 = (int) r1     // Catch: java.io.IOException -> L2e
            int r6 = r0.read(r6, r7, r8)     // Catch: java.io.IOException -> L2e
            if (r6 <= 0) goto L2d
            long r7 = r5.bytesRemaining
            long r0 = (long) r6
            long r7 = r7 - r0
            r5.bytesRemaining = r7
            r5.bytesTransferred(r6)
        L2d:
            return r6
        L2e:
            r5 = move-exception
            com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException r6 = new com.google.android.exoplayer2.upstream.FileDataSource$FileDataSourceException
            r6.<init>(r5)
            throw r6
    }
}
