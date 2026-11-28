package com.google.android.exoplayer2.decoder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class DecoderInputBuffer extends com.google.android.exoplayer2.decoder.Buffer {
    public static final int BUFFER_REPLACEMENT_MODE_DIRECT = 2;
    public static final int BUFFER_REPLACEMENT_MODE_DISABLED = 0;
    public static final int BUFFER_REPLACEMENT_MODE_NORMAL = 1;
    public final com.google.android.exoplayer2.appleextersion.AppCryptoInfo appCryptoInfo;
    private final int bufferReplacementMode;
    public final com.google.android.exoplayer2.decoder.CryptoInfo cryptoInfo;
    public java.nio.ByteBuffer data;
    public java.nio.ByteBuffer supplementalData;
    public long timeUs;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface BufferReplacementMode {
    }

    public DecoderInputBuffer(int r2) {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.decoder.CryptoInfo r0 = new com.google.android.exoplayer2.decoder.CryptoInfo
            r0.<init>()
            r1.cryptoInfo = r0
            r1.bufferReplacementMode = r2
            com.google.android.exoplayer2.appleextersion.AppCryptoInfo r2 = new com.google.android.exoplayer2.appleextersion.AppCryptoInfo
            r2.<init>()
            r1.appCryptoInfo = r2
            return
    }

    private java.nio.ByteBuffer createReplacementByteBuffer(int r5) {
            r4 = this;
            int r0 = r4.bufferReplacementMode
            r1 = 1
            if (r0 != r1) goto La
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r5)
            return r4
        La:
            r1 = 2
            if (r0 != r1) goto L12
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocateDirect(r5)
            return r4
        L12:
            java.nio.ByteBuffer r4 = r4.data
            if (r4 != 0) goto L18
            r4 = 0
            goto L1c
        L18:
            int r4 = r4.capacity()
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Buffer too small ("
            java.lang.String r2 = " < "
            java.lang.String r3 = ")"
            java.lang.String r4 = B3.b.a(r1, r4, r2, r5, r3)
            r0.<init>(r4)
            throw r0
    }

    public static com.google.android.exoplayer2.decoder.DecoderInputBuffer newFlagsOnlyInstance() {
            com.google.android.exoplayer2.decoder.DecoderInputBuffer r0 = new com.google.android.exoplayer2.decoder.DecoderInputBuffer
            r1 = 0
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    public void clear() {
            r1 = this;
            super.clear()
            java.nio.ByteBuffer r0 = r1.data
            if (r0 == 0) goto La
            r0.clear()
        La:
            java.nio.ByteBuffer r1 = r1.supplementalData
            if (r1 == 0) goto L11
            r1.clear()
        L11:
            return
    }

    public void ensureSpaceForWrite(int r3) {
            r2 = this;
            java.nio.ByteBuffer r0 = r2.data
            if (r0 != 0) goto Lb
            java.nio.ByteBuffer r3 = r2.createReplacementByteBuffer(r3)
            r2.data = r3
            return
        Lb:
            int r0 = r0.capacity()
            java.nio.ByteBuffer r1 = r2.data
            int r1 = r1.position()
            int r3 = r3 + r1
            if (r0 < r3) goto L19
            return
        L19:
            java.nio.ByteBuffer r3 = r2.createReplacementByteBuffer(r3)
            if (r1 <= 0) goto L29
            java.nio.ByteBuffer r0 = r2.data
            r0.flip()
            java.nio.ByteBuffer r0 = r2.data
            r3.put(r0)
        L29:
            r2.data = r3
            return
    }

    public final void flip() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.data
            r0.flip()
            java.nio.ByteBuffer r1 = r1.supplementalData
            if (r1 == 0) goto Lc
            r1.flip()
        Lc:
            return
    }

    public final boolean isEncrypted() {
            r1 = this;
            r0 = 1073741824(0x40000000, float:2.0)
            boolean r1 = r1.getFlag(r0)
            return r1
    }

    public final boolean isFlagsOnly() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.data
            if (r0 != 0) goto La
            int r1 = r1.bufferReplacementMode
            if (r1 != 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    public void resetSupplementalData(int r2) {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.supplementalData
            if (r0 == 0) goto L11
            int r0 = r0.capacity()
            if (r0 >= r2) goto Lb
            goto L11
        Lb:
            java.nio.ByteBuffer r1 = r1.supplementalData
            r1.clear()
            return
        L11:
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r2)
            r1.supplementalData = r2
            return
    }
}
