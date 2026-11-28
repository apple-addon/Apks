package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DataSchemeDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource {
    public static final java.lang.String SCHEME_DATA = "data";
    private byte[] data;
    private com.google.android.exoplayer2.upstream.DataSpec dataSpec;
    private int endPosition;
    private int readPosition;

    public DataSchemeDataSource() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
            r2 = this;
            byte[] r0 = r2.data
            r1 = 0
            if (r0 == 0) goto La
            r2.data = r1
            r2.transferEnded()
        La:
            r2.dataSpec = r1
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public android.net.Uri getUri() {
            r0 = this;
            com.google.android.exoplayer2.upstream.DataSpec r0 = r0.dataSpec
            if (r0 == 0) goto L7
            android.net.Uri r0 = r0.uri
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public boolean isReadingFromNetwork() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(com.google.android.exoplayer2.upstream.DataSpec r6) throws java.io.IOException {
            r5 = this;
            r5.transferInitializing(r6)
            r5.dataSpec = r6
            long r0 = r6.position
            int r0 = (int) r0
            r5.readPosition = r0
            android.net.Uri r0 = r6.uri
            java.lang.String r1 = r0.getScheme()
            java.lang.String r2 = "data"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L8f
            java.lang.String r1 = r0.getSchemeSpecificPart()
            java.lang.String r2 = ","
            java.lang.String[] r1 = com.google.android.exoplayer2.util.Util.split(r1, r2)
            int r2 = r1.length
            r3 = 2
            if (r2 != r3) goto L83
            r0 = 1
            r0 = r1[r0]
            r2 = 0
            r1 = r1[r2]
            java.lang.String r3 = ";base64"
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto L48
            byte[] r1 = android.util.Base64.decode(r0, r2)     // Catch: java.lang.IllegalArgumentException -> L3b
            r5.data = r1     // Catch: java.lang.IllegalArgumentException -> L3b
            goto L54
        L3b:
            r5 = move-exception
            com.google.android.exoplayer2.ParserException r6 = new com.google.android.exoplayer2.ParserException
            java.lang.String r1 = "Error while parsing Base64 encoded string: "
            java.lang.String r0 = A.b.e(r1, r0)
            r6.<init>(r0, r5)
            throw r6
        L48:
            java.lang.String r1 = "US-ASCII"
            java.lang.String r0 = java.net.URLDecoder.decode(r0, r1)
            byte[] r0 = com.google.android.exoplayer2.util.Util.getUtf8Bytes(r0)
            r5.data = r0
        L54:
            long r0 = r6.length
            r3 = -1
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L61
            int r0 = (int) r0
            int r1 = r5.readPosition
            int r0 = r0 + r1
            goto L64
        L61:
            byte[] r0 = r5.data
            int r0 = r0.length
        L64:
            r5.endPosition = r0
            byte[] r1 = r5.data
            int r1 = r1.length
            if (r0 > r1) goto L7a
            int r1 = r5.readPosition
            if (r1 > r0) goto L7a
            r5.transferStarted(r6)
            int r6 = r5.endPosition
            long r0 = (long) r6
            int r5 = r5.readPosition
            long r5 = (long) r5
            long r0 = r0 - r5
            return r0
        L7a:
            r6 = 0
            r5.data = r6
            com.google.android.exoplayer2.upstream.DataSourceException r5 = new com.google.android.exoplayer2.upstream.DataSourceException
            r5.<init>(r2)
            throw r5
        L83:
            com.google.android.exoplayer2.ParserException r5 = new com.google.android.exoplayer2.ParserException
            java.lang.String r6 = "Unexpected URI format: "
            java.lang.String r6 = J3.C.e(r0, r6)
            r5.<init>(r6)
            throw r5
        L8f:
            com.google.android.exoplayer2.ParserException r5 = new com.google.android.exoplayer2.ParserException
            java.lang.String r6 = "Unsupported scheme: "
            java.lang.String r6 = A.b.e(r6, r1)
            r5.<init>(r6)
            throw r5
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) {
            r2 = this;
            if (r5 != 0) goto L4
            r2 = 0
            return r2
        L4:
            int r0 = r2.endPosition
            int r1 = r2.readPosition
            int r0 = r0 - r1
            if (r0 != 0) goto Ld
            r2 = -1
            return r2
        Ld:
            int r5 = java.lang.Math.min(r5, r0)
            byte[] r0 = r2.data
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            int r1 = r2.readPosition
            java.lang.System.arraycopy(r0, r1, r3, r4, r5)
            int r3 = r2.readPosition
            int r3 = r3 + r5
            r2.readPosition = r3
            r2.bytesTransferred(r5)
            return r5
    }
}
