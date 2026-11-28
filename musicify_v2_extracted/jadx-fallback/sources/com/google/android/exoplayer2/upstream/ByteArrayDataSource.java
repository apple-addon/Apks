package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ByteArrayDataSource extends com.google.android.exoplayer2.upstream.BaseDataSource {
    private int bytesRemaining;
    private final byte[] data;
    private boolean opened;
    private int readPosition;
    private android.net.Uri uri;

    public ByteArrayDataSource(byte[] r3) {
            r2 = this;
            r0 = 0
            r2.<init>(r0)
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r3)
            int r1 = r3.length
            if (r1 <= 0) goto Lb
            r0 = 1
        Lb:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r2.data = r3
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() {
            r1 = this;
            boolean r0 = r1.opened
            if (r0 == 0) goto La
            r0 = 0
            r1.opened = r0
            r1.transferEnded()
        La:
            r0 = 0
            r1.uri = r0
            return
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
    public long open(com.google.android.exoplayer2.upstream.DataSpec r8) throws java.io.IOException {
            r7 = this;
            android.net.Uri r0 = r8.uri
            r7.uri = r0
            r7.transferInitializing(r8)
            long r0 = r8.position
            int r2 = (int) r0
            r7.readPosition = r2
            long r3 = r8.length
            r5 = -1
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 != 0) goto L19
            byte[] r3 = r7.data
            int r3 = r3.length
            long r3 = (long) r3
            long r3 = r3 - r0
        L19:
            int r0 = (int) r3
            r7.bytesRemaining = r0
            if (r0 <= 0) goto L2e
            int r2 = r2 + r0
            byte[] r0 = r7.data
            int r0 = r0.length
            if (r2 > r0) goto L2e
            r0 = 1
            r7.opened = r0
            r7.transferStarted(r8)
            int r7 = r7.bytesRemaining
            long r7 = (long) r7
            return r7
        L2e:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsatisfiable range: ["
            r1.<init>(r2)
            int r2 = r7.readPosition
            r1.append(r2)
            java.lang.String r2 = ", "
            r1.append(r2)
            long r2 = r8.length
            r1.append(r2)
            java.lang.String r8 = "], length: "
            r1.append(r8)
            byte[] r7 = r7.data
            int r7 = r7.length
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            r0.<init>(r7)
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) {
            r2 = this;
            if (r5 != 0) goto L4
            r2 = 0
            return r2
        L4:
            int r0 = r2.bytesRemaining
            if (r0 != 0) goto La
            r2 = -1
            return r2
        La:
            int r5 = java.lang.Math.min(r5, r0)
            byte[] r0 = r2.data
            int r1 = r2.readPosition
            java.lang.System.arraycopy(r0, r1, r3, r4, r5)
            int r3 = r2.readPosition
            int r3 = r3 + r5
            r2.readPosition = r3
            int r3 = r2.bytesRemaining
            int r3 = r3 - r5
            r2.bytesRemaining = r3
            r2.bytesTransferred(r5)
            return r5
    }
}
