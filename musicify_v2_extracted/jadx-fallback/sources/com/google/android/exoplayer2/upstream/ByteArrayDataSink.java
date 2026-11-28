package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ByteArrayDataSink implements com.google.android.exoplayer2.upstream.DataSink {
    private java.io.ByteArrayOutputStream stream;

    public ByteArrayDataSink() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws java.io.IOException {
            r0 = this;
            java.io.ByteArrayOutputStream r0 = r0.stream
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.io.ByteArrayOutputStream r0 = (java.io.ByteArrayOutputStream) r0
            r0.close()
            return
    }

    public byte[] getData() {
            r0 = this;
            java.io.ByteArrayOutputStream r0 = r0.stream
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            byte[] r0 = r0.toByteArray()
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void open(com.google.android.exoplayer2.upstream.DataSpec r5) {
            r4 = this;
            long r0 = r5.length
            r2 = -1
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L10
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream
            r5.<init>()
            r4.stream = r5
            return
        L10:
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L19
            r0 = 1
            goto L1a
        L19:
            r0 = 0
        L1a:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            long r1 = r5.length
            int r5 = (int) r1
            r0.<init>(r5)
            r4.stream = r0
            return
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] r1, int r2, int r3) {
            r0 = this;
            java.io.ByteArrayOutputStream r0 = r0.stream
            java.lang.Object r0 = com.google.android.exoplayer2.util.Util.castNonNull(r0)
            java.io.ByteArrayOutputStream r0 = (java.io.ByteArrayOutputStream) r0
            r0.write(r1, r2, r3)
            return
    }
}
