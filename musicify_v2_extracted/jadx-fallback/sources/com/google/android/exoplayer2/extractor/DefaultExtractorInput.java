package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultExtractorInput implements com.google.android.exoplayer2.extractor.ExtractorInput {
    private static final int PEEK_MAX_FREE_SPACE = 524288;
    private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
    private static final int SCRATCH_SPACE_SIZE = 4096;
    private final com.google.android.exoplayer2.upstream.DataSource dataSource;
    private byte[] peekBuffer;
    private int peekBufferLength;
    private int peekBufferPosition;
    private long position;
    private final byte[] scratchSpace;
    private final long streamLength;

    public DefaultExtractorInput(com.google.android.exoplayer2.upstream.DataSource r1, long r2, long r4) {
            r0 = this;
            r0.<init>()
            r0.dataSource = r1
            r0.position = r2
            r0.streamLength = r4
            r1 = 65536(0x10000, float:9.1835E-41)
            byte[] r1 = new byte[r1]
            r0.peekBuffer = r1
            r1 = 4096(0x1000, float:5.74E-42)
            byte[] r1 = new byte[r1]
            r0.scratchSpace = r1
            return
    }

    private void commitBytesRead(int r5) {
            r4 = this;
            r0 = -1
            if (r5 == r0) goto L9
            long r0 = r4.position
            long r2 = (long) r5
            long r0 = r0 + r2
            r4.position = r0
        L9:
            return
    }

    private void ensureSpaceForPeek(int r4) {
            r3 = this;
            int r0 = r3.peekBufferPosition
            int r0 = r0 + r4
            byte[] r4 = r3.peekBuffer
            int r1 = r4.length
            if (r0 <= r1) goto L1d
            int r4 = r4.length
            int r4 = r4 * 2
            r1 = 65536(0x10000, float:9.1835E-41)
            int r1 = r1 + r0
            r2 = 524288(0x80000, float:7.34684E-40)
            int r0 = r0 + r2
            int r4 = com.google.android.exoplayer2.util.Util.constrainValue(r4, r1, r0)
            byte[] r0 = r3.peekBuffer
            byte[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.peekBuffer = r4
        L1d:
            return
    }

    private int readFromDataSource(byte[] r2, int r3, int r4, int r5, boolean r6) throws java.lang.InterruptedException, java.io.IOException {
            r1 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L41
            com.google.android.exoplayer2.upstream.DataSource r0 = r1.dataSource
            int r3 = r3 + r5
            int r4 = r4 - r5
            int r2 = r0.read(r2, r3, r4)
            r3 = -1
            if (r2 != r3) goto L3f
            if (r5 != 0) goto L16
            if (r6 == 0) goto L16
            return r3
        L16:
            com.google.android.exoplayer2.upstream.DataSource r2 = r1.dataSource
            boolean r2 = r2.isReadingFromNetwork()
            if (r2 != 0) goto L39
            com.google.android.exoplayer2.appleextersion.CorruptedFileException r2 = new com.google.android.exoplayer2.appleextersion.CorruptedFileException
            com.google.android.exoplayer2.upstream.DataSource r3 = r1.dataSource
            android.net.Uri r3 = r3.getUri()
            if (r3 != 0) goto L2b
            java.lang.String r1 = "null"
            goto L35
        L2b:
            com.google.android.exoplayer2.upstream.DataSource r1 = r1.dataSource
            android.net.Uri r1 = r1.getUri()
            java.lang.String r1 = r1.toString()
        L35:
            r2.<init>(r1)
            throw r2
        L39:
            java.io.EOFException r1 = new java.io.EOFException
            r1.<init>()
            throw r1
        L3f:
            int r5 = r5 + r2
            return r5
        L41:
            java.lang.InterruptedException r1 = new java.lang.InterruptedException
            r1.<init>()
            throw r1
    }

    private int readFromPeekBuffer(byte[] r3, int r4, int r5) {
            r2 = this;
            int r0 = r2.peekBufferLength
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r5 = java.lang.Math.min(r0, r5)
            byte[] r0 = r2.peekBuffer
            java.lang.System.arraycopy(r0, r1, r3, r4, r5)
            r2.updatePeekBuffer(r5)
            return r5
    }

    private int skipFromPeekBuffer(int r2) {
            r1 = this;
            int r0 = r1.peekBufferLength
            int r2 = java.lang.Math.min(r0, r2)
            r1.updatePeekBuffer(r2)
            return r2
    }

    private void updatePeekBuffer(int r6) {
            r5 = this;
            int r0 = r5.peekBufferLength
            int r0 = r0 - r6
            r5.peekBufferLength = r0
            r1 = 0
            r5.peekBufferPosition = r1
            byte[] r2 = r5.peekBuffer
            int r3 = r2.length
            r4 = 524288(0x80000, float:7.34684E-40)
            int r3 = r3 - r4
            if (r0 >= r3) goto L16
            r3 = 65536(0x10000, float:9.1835E-41)
            int r3 = r3 + r0
            byte[] r3 = new byte[r3]
            goto L17
        L16:
            r3 = r2
        L17:
            java.lang.System.arraycopy(r2, r6, r3, r1, r0)
            r5.peekBuffer = r3
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void advancePeekPosition(int r2) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            r0 = 0
            r1.advancePeekPosition(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean advancePeekPosition(int r8, boolean r9) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            r7.ensureSpaceForPeek(r8)
            int r0 = r7.peekBufferLength
            int r1 = r7.peekBufferPosition
            int r0 = r0 - r1
            r5 = r0
        L9:
            if (r5 >= r8) goto L24
            byte[] r2 = r7.peekBuffer
            int r3 = r7.peekBufferPosition
            r1 = r7
            r4 = r8
            r6 = r9
            int r5 = r1.readFromDataSource(r2, r3, r4, r5, r6)
            r7 = -1
            if (r5 != r7) goto L1b
            r7 = 0
            return r7
        L1b:
            int r7 = r1.peekBufferPosition
            int r7 = r7 + r5
            r1.peekBufferLength = r7
            r7 = r1
            r8 = r4
            r9 = r6
            goto L9
        L24:
            r1 = r7
            r4 = r8
            int r7 = r1.peekBufferPosition
            int r7 = r7 + r4
            r1.peekBufferPosition = r7
            r7 = 1
            return r7
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getLength() {
            r2 = this;
            long r0 = r2.streamLength
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPeekPosition() {
            r4 = this;
            long r0 = r4.position
            int r4 = r4.peekBufferPosition
            long r2 = (long) r4
            long r0 = r0 + r2
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public long getPosition() {
            r2 = this;
            long r0 = r2.position
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public int peek(byte[] r8, int r9, int r10) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            r7.ensureSpaceForPeek(r10)
            int r0 = r7.peekBufferLength
            int r3 = r7.peekBufferPosition
            int r0 = r0 - r3
            if (r0 != 0) goto L1e
            byte[] r2 = r7.peekBuffer
            r5 = 0
            r6 = 1
            r1 = r7
            r4 = r10
            int r7 = r1.readFromDataSource(r2, r3, r4, r5, r6)
            r10 = -1
            if (r7 != r10) goto L18
            return r10
        L18:
            int r10 = r1.peekBufferLength
            int r10 = r10 + r7
            r1.peekBufferLength = r10
            goto L24
        L1e:
            r1 = r7
            r4 = r10
            int r7 = java.lang.Math.min(r4, r0)
        L24:
            byte[] r10 = r1.peekBuffer
            int r0 = r1.peekBufferPosition
            java.lang.System.arraycopy(r10, r0, r8, r9, r7)
            int r8 = r1.peekBufferPosition
            int r8 = r8 + r7
            r1.peekBufferPosition = r8
            return r7
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void peekFully(byte[] r2, int r3, int r4) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            r0 = 0
            r1.peekFully(r2, r3, r4, r0)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean peekFully(byte[] r1, int r2, int r3, boolean r4) throws java.io.IOException, java.lang.InterruptedException {
            r0 = this;
            boolean r4 = r0.advancePeekPosition(r3, r4)
            if (r4 != 0) goto L8
            r0 = 0
            return r0
        L8:
            byte[] r4 = r0.peekBuffer
            int r0 = r0.peekBufferPosition
            int r0 = r0 - r3
            java.lang.System.arraycopy(r4, r0, r1, r2, r3)
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public int read(byte[] r8, int r9, int r10) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            int r0 = r7.readFromPeekBuffer(r8, r9, r10)
            if (r0 != 0) goto L11
            r5 = 0
            r6 = 1
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            int r0 = r1.readFromDataSource(r2, r3, r4, r5, r6)
            goto L12
        L11:
            r1 = r7
        L12:
            r1.commitBytesRead(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void readFully(byte[] r2, int r3, int r4) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            r0 = 0
            r1.readFully(r2, r3, r4, r0)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean readFully(byte[] r8, int r9, int r10, boolean r11) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            int r0 = r7.readFromPeekBuffer(r8, r9, r10)
            r5 = r0
        L5:
            r0 = -1
            if (r5 >= r10) goto L14
            if (r5 == r0) goto L14
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r11
            int r5 = r1.readFromDataSource(r2, r3, r4, r5, r6)
            goto L5
        L14:
            r1 = r7
            r1.commitBytesRead(r5)
            if (r5 == r0) goto L1c
            r7 = 1
            return r7
        L1c:
            r7 = 0
            return r7
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void resetPeekPosition() {
            r1 = this;
            r0 = 0
            r1.peekBufferPosition = r0
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public <E extends java.lang.Throwable> void setRetryPosition(long r3, E r5) throws java.lang.Throwable {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0)
            r2.position = r3
            throw r5
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public int skip(int r8) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            int r0 = r7.skipFromPeekBuffer(r8)
            if (r0 != 0) goto L16
            byte[] r2 = r7.scratchSpace
            int r0 = r2.length
            int r4 = java.lang.Math.min(r8, r0)
            r5 = 0
            r6 = 1
            r3 = 0
            r1 = r7
            int r0 = r1.readFromDataSource(r2, r3, r4, r5, r6)
            goto L17
        L16:
            r1 = r7
        L17:
            r1.commitBytesRead(r0)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public void skipFully(int r2) throws java.io.IOException, java.lang.InterruptedException {
            r1 = this;
            r0 = 0
            r1.skipFully(r2, r0)
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorInput
    public boolean skipFully(int r8, boolean r9) throws java.io.IOException, java.lang.InterruptedException {
            r7 = this;
            int r0 = r7.skipFromPeekBuffer(r8)
            r5 = r0
        L5:
            r0 = -1
            if (r5 >= r8) goto L1c
            if (r5 == r0) goto L1c
            byte[] r0 = r7.scratchSpace
            int r0 = r0.length
            int r0 = r0 + r5
            int r4 = java.lang.Math.min(r8, r0)
            byte[] r2 = r7.scratchSpace
            int r3 = -r5
            r1 = r7
            r6 = r9
            int r5 = r1.readFromDataSource(r2, r3, r4, r5, r6)
            goto L5
        L1c:
            r1 = r7
            r1.commitBytesRead(r5)
            if (r5 == r0) goto L24
            r7 = 1
            return r7
        L24:
            r7 = 0
            return r7
    }
}
