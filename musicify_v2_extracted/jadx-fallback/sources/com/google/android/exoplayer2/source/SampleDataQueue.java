package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class SampleDataQueue {
    private static final int INITIAL_SCRATCH_SIZE = 32;
    private final int allocationLength;
    private final com.google.android.exoplayer2.upstream.Allocator allocator;
    private com.google.android.exoplayer2.source.SampleDataQueue.AllocationNode firstAllocationNode;
    private com.google.android.exoplayer2.source.SampleDataQueue.AllocationNode readAllocationNode;
    private final com.google.android.exoplayer2.util.ParsableByteArray scratch;
    private long totalBytesWritten;
    private com.google.android.exoplayer2.source.SampleDataQueue.AllocationNode writeAllocationNode;

    /* JADX INFO: compiled from: MusicApp */
    public static final class AllocationNode {
        public com.google.android.exoplayer2.upstream.Allocation allocation;
        public final long endPosition;
        public com.google.android.exoplayer2.source.SampleDataQueue.AllocationNode next;
        public final long startPosition;
        public boolean wasInitialized;

        public AllocationNode(long r3, int r5) {
                r2 = this;
                r2.<init>()
                r2.startPosition = r3
                long r0 = (long) r5
                long r3 = r3 + r0
                r2.endPosition = r3
                return
        }

        public com.google.android.exoplayer2.source.SampleDataQueue.AllocationNode clear() {
                r2 = this;
                r0 = 0
                r2.allocation = r0
                com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r1 = r2.next
                r2.next = r0
                return r1
        }

        public void initialize(com.google.android.exoplayer2.upstream.Allocation r1, com.google.android.exoplayer2.source.SampleDataQueue.AllocationNode r2) {
                r0 = this;
                r0.allocation = r1
                r0.next = r2
                r1 = 1
                r0.wasInitialized = r1
                return
        }

        public int translateOffset(long r3) {
                r2 = this;
                long r0 = r2.startPosition
                long r3 = r3 - r0
                int r3 = (int) r3
                com.google.android.exoplayer2.upstream.Allocation r2 = r2.allocation
                int r2 = r2.offset
                int r3 = r3 + r2
                return r3
        }
    }

    public SampleDataQueue(com.google.android.exoplayer2.upstream.Allocator r4) {
            r3 = this;
            r3.<init>()
            r3.allocator = r4
            int r4 = r4.getIndividualAllocationLength()
            r3.allocationLength = r4
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r1 = 32
            r0.<init>(r1)
            r3.scratch = r0
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = new com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode
            r1 = 0
            r0.<init>(r1, r4)
            r3.firstAllocationNode = r0
            r3.readAllocationNode = r0
            r3.writeAllocationNode = r0
            return
    }

    private void advanceReadTo(long r4) {
            r3 = this;
        L0:
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r3.readAllocationNode
            long r1 = r0.endPosition
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 < 0) goto Ld
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r0.next
            r3.readAllocationNode = r0
            goto L0
        Ld:
            return
    }

    private void clearAllocationNodes(com.google.android.exoplayer2.source.SampleDataQueue.AllocationNode r7) {
            r6 = this;
            boolean r0 = r7.wasInitialized
            if (r0 != 0) goto L5
            return
        L5:
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r6.writeAllocationNode
            boolean r1 = r0.wasInitialized
            long r2 = r0.startPosition
            long r4 = r7.startPosition
            long r2 = r2 - r4
            int r0 = (int) r2
            int r2 = r6.allocationLength
            int r0 = r0 / r2
            int r0 = r0 + r1
            com.google.android.exoplayer2.upstream.Allocation[] r1 = new com.google.android.exoplayer2.upstream.Allocation[r0]
            r2 = 0
        L16:
            if (r2 >= r0) goto L23
            com.google.android.exoplayer2.upstream.Allocation r3 = r7.allocation
            r1[r2] = r3
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r7 = r7.clear()
            int r2 = r2 + 1
            goto L16
        L23:
            com.google.android.exoplayer2.upstream.Allocator r6 = r6.allocator
            r6.release(r1)
            return
    }

    private void postAppend(int r5) {
            r4 = this;
            long r0 = r4.totalBytesWritten
            long r2 = (long) r5
            long r0 = r0 + r2
            r4.totalBytesWritten = r0
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r5 = r4.writeAllocationNode
            long r2 = r5.endPosition
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L12
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r5 = r5.next
            r4.writeAllocationNode = r5
        L12:
            return
    }

    private int preAppend(int r7) {
            r6 = this;
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r6.writeAllocationNode
            boolean r1 = r0.wasInitialized
            if (r1 != 0) goto L1a
            com.google.android.exoplayer2.upstream.Allocator r1 = r6.allocator
            com.google.android.exoplayer2.upstream.Allocation r1 = r1.allocate()
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r2 = new com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r3 = r6.writeAllocationNode
            long r3 = r3.endPosition
            int r5 = r6.allocationLength
            r2.<init>(r3, r5)
            r0.initialize(r1, r2)
        L1a:
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r6.writeAllocationNode
            long r0 = r0.endPosition
            long r2 = r6.totalBytesWritten
            long r0 = r0 - r2
            int r6 = (int) r0
            int r6 = java.lang.Math.min(r7, r6)
            return r6
    }

    private void readData(long r4, java.nio.ByteBuffer r6, int r7) {
            r3 = this;
            r3.advanceReadTo(r4)
        L3:
            if (r7 <= 0) goto L2c
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r3.readAllocationNode
            long r0 = r0.endPosition
            long r0 = r0 - r4
            int r0 = (int) r0
            int r0 = java.lang.Math.min(r7, r0)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r1 = r3.readAllocationNode
            com.google.android.exoplayer2.upstream.Allocation r2 = r1.allocation
            byte[] r2 = r2.data
            int r1 = r1.translateOffset(r4)
            r6.put(r2, r1, r0)
            int r7 = r7 - r0
            long r0 = (long) r0
            long r4 = r4 + r0
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r3.readAllocationNode
            long r1 = r0.endPosition
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto L3
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r0.next
            r3.readAllocationNode = r0
            goto L3
        L2c:
            return
    }

    private void readData(long r6, byte[] r8, int r9) {
            r5 = this;
            r5.advanceReadTo(r6)
            r0 = r9
        L4:
            if (r0 <= 0) goto L2f
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r1 = r5.readAllocationNode
            long r1 = r1.endPosition
            long r1 = r1 - r6
            int r1 = (int) r1
            int r1 = java.lang.Math.min(r0, r1)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r2 = r5.readAllocationNode
            com.google.android.exoplayer2.upstream.Allocation r3 = r2.allocation
            byte[] r3 = r3.data
            int r2 = r2.translateOffset(r6)
            int r4 = r9 - r0
            java.lang.System.arraycopy(r3, r2, r8, r4, r1)
            int r0 = r0 - r1
            long r1 = (long) r1
            long r6 = r6 + r1
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r1 = r5.readAllocationNode
            long r2 = r1.endPosition
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 != 0) goto L4
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r1 = r1.next
            r5.readAllocationNode = r1
            goto L4
        L2f:
            return
    }

    private void readEncryptionData(com.google.android.exoplayer2.decoder.DecoderInputBuffer r19, com.google.android.exoplayer2.source.SampleQueue.SampleExtrasHolder r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            long r3 = r2.offset
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            r6 = 1
            r5.reset(r6)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            byte[] r5 = r5.data
            r0.readData(r3, r5, r6)
            r7 = 1
            long r3 = r3 + r7
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            byte[] r5 = r5.data
            r7 = 0
            r5 = r5[r7]
            r8 = r5 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L25
            r8 = r6
            goto L26
        L25:
            r8 = r7
        L26:
            r5 = r5 & 127(0x7f, float:1.78E-43)
            com.google.android.exoplayer2.decoder.CryptoInfo r9 = r1.cryptoInfo
            byte[] r10 = r9.iv
            if (r10 != 0) goto L34
            r10 = 16
            byte[] r10 = new byte[r10]
            r9.iv = r10
        L34:
            byte[] r9 = r9.iv
            r0.readData(r3, r9, r5)
            long r9 = (long) r5
            long r3 = r3 + r9
            if (r8 == 0) goto L53
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            r6 = 2
            r5.reset(r6)
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            byte[] r5 = r5.data
            r0.readData(r3, r5, r6)
            r5 = 2
            long r3 = r3 + r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            int r6 = r5.readUnsignedShort()
        L53:
            r10 = r6
            com.google.android.exoplayer2.decoder.CryptoInfo r5 = r1.cryptoInfo
            int[] r6 = r5.numBytesOfClearData
            if (r6 == 0) goto L60
            int r9 = r6.length
            if (r9 >= r10) goto L5e
            goto L60
        L5e:
            r11 = r6
            goto L63
        L60:
            int[] r6 = new int[r10]
            goto L5e
        L63:
            int[] r5 = r5.numBytesOfEncryptedData
            if (r5 == 0) goto L6d
            int r6 = r5.length
            if (r6 >= r10) goto L6b
            goto L6d
        L6b:
            r12 = r5
            goto L70
        L6d:
            int[] r5 = new int[r10]
            goto L6b
        L70:
            if (r8 == 0) goto L9c
            int r5 = r10 * 6
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r0.scratch
            r6.reset(r5)
            com.google.android.exoplayer2.util.ParsableByteArray r6 = r0.scratch
            byte[] r6 = r6.data
            r0.readData(r3, r6, r5)
            long r5 = (long) r5
            long r3 = r3 + r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            r5.setPosition(r7)
        L87:
            if (r7 >= r10) goto La8
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            int r5 = r5.readUnsignedShort()
            r11[r7] = r5
            com.google.android.exoplayer2.util.ParsableByteArray r5 = r0.scratch
            int r5 = r5.readUnsignedIntToInt()
            r12[r7] = r5
            int r7 = r7 + 1
            goto L87
        L9c:
            r11[r7] = r7
            int r0 = r2.size
            long r5 = r2.offset
            long r5 = r3 - r5
            int r5 = (int) r5
            int r0 = r0 - r5
            r12[r7] = r0
        La8:
            com.google.android.exoplayer2.extractor.TrackOutput$CryptoData r0 = r2.cryptoData
            com.google.android.exoplayer2.decoder.CryptoInfo r9 = r1.cryptoInfo
            byte[] r13 = r0.encryptionKey
            byte[] r14 = r9.iv
            int r15 = r0.cryptoMode
            int r1 = r0.encryptedBlocks
            int r0 = r0.clearBlocks
            r17 = r0
            r16 = r1
            r9.set(r10, r11, r12, r13, r14, r15, r16, r17)
            long r0 = r2.offset
            long r3 = r3 - r0
            int r3 = (int) r3
            long r4 = (long) r3
            long r0 = r0 + r4
            r2.offset = r0
            int r0 = r2.size
            int r0 = r0 - r3
            r2.size = r0
            return
    }

    public void discardDownstreamTo(long r4) {
            r3 = this;
            r0 = -1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            goto L2b
        L7:
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r3.firstAllocationNode
            long r1 = r0.endPosition
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 < 0) goto L1f
            com.google.android.exoplayer2.upstream.Allocator r1 = r3.allocator
            com.google.android.exoplayer2.upstream.Allocation r0 = r0.allocation
            r1.release(r0)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r3.firstAllocationNode
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r0.clear()
            r3.firstAllocationNode = r0
            goto L7
        L1f:
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r4 = r3.readAllocationNode
            long r4 = r4.startPosition
            long r1 = r0.startPosition
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 >= 0) goto L2b
            r3.readAllocationNode = r0
        L2b:
            return
    }

    public void discardUpstreamSampleBytes(long r6) {
            r5 = this;
            r5.totalBytesWritten = r6
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 == 0) goto L3e
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r5.firstAllocationNode
            long r1 = r0.startPosition
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 != 0) goto L11
            goto L3e
        L11:
            long r6 = r5.totalBytesWritten
            long r1 = r0.endPosition
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r6 <= 0) goto L1c
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r0.next
            goto L11
        L1c:
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r6 = r0.next
            r5.clearAllocationNodes(r6)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r7 = new com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode
            long r1 = r0.endPosition
            int r3 = r5.allocationLength
            r7.<init>(r1, r3)
            r0.next = r7
            long r1 = r5.totalBytesWritten
            long r3 = r0.endPosition
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L35
            r0 = r7
        L35:
            r5.writeAllocationNode = r0
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r5.readAllocationNode
            if (r0 != r6) goto L3d
            r5.readAllocationNode = r7
        L3d:
            return
        L3e:
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r6 = r5.firstAllocationNode
            r5.clearAllocationNodes(r6)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r6 = new com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode
            long r0 = r5.totalBytesWritten
            int r7 = r5.allocationLength
            r6.<init>(r0, r7)
            r5.firstAllocationNode = r6
            r5.readAllocationNode = r6
            r5.writeAllocationNode = r6
            return
    }

    public long getTotalBytesWritten() {
            r2 = this;
            long r0 = r2.totalBytesWritten
            return r0
    }

    public void readToBuffer(com.google.android.exoplayer2.decoder.DecoderInputBuffer r7, com.google.android.exoplayer2.source.SampleQueue.SampleExtrasHolder r8) {
            r6 = this;
            boolean r0 = r7.isEncrypted()
            if (r0 == 0) goto L9
            r6.readEncryptionData(r7, r8)
        L9:
            boolean r0 = r7.hasSupplementalData()
            if (r0 == 0) goto L52
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.scratch
            r1 = 4
            r0.reset(r1)
            long r2 = r8.offset
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.scratch
            byte[] r0 = r0.data
            r6.readData(r2, r0, r1)
            com.google.android.exoplayer2.util.ParsableByteArray r0 = r6.scratch
            int r0 = r0.readUnsignedIntToInt()
            long r2 = r8.offset
            r4 = 4
            long r2 = r2 + r4
            r8.offset = r2
            int r2 = r8.size
            int r2 = r2 - r1
            r8.size = r2
            r7.ensureSpaceForWrite(r0)
            long r1 = r8.offset
            java.nio.ByteBuffer r3 = r7.data
            r6.readData(r1, r3, r0)
            long r1 = r8.offset
            long r3 = (long) r0
            long r1 = r1 + r3
            r8.offset = r1
            int r1 = r8.size
            int r1 = r1 - r0
            r8.size = r1
            r7.resetSupplementalData(r1)
            long r0 = r8.offset
            java.nio.ByteBuffer r7 = r7.supplementalData
            int r8 = r8.size
            r6.readData(r0, r7, r8)
            return
        L52:
            int r0 = r8.size
            r7.ensureSpaceForWrite(r0)
            long r0 = r8.offset
            java.nio.ByteBuffer r7 = r7.data
            int r8 = r8.size
            r6.readData(r0, r7, r8)
            return
    }

    public void reset() {
            r4 = this;
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r4.firstAllocationNode
            r4.clearAllocationNodes(r0)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = new com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode
            int r1 = r4.allocationLength
            r2 = 0
            r0.<init>(r2, r1)
            r4.firstAllocationNode = r0
            r4.readAllocationNode = r0
            r4.writeAllocationNode = r0
            r4.totalBytesWritten = r2
            com.google.android.exoplayer2.upstream.Allocator r4 = r4.allocator
            r4.trim()
            return
    }

    public void rewind() {
            r1 = this;
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r1.firstAllocationNode
            r1.readAllocationNode = r0
            return
    }

    public int sampleData(com.google.android.exoplayer2.extractor.ExtractorInput r5, int r6, boolean r7) throws java.io.IOException, java.lang.InterruptedException {
            r4 = this;
            int r6 = r4.preAppend(r6)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r0 = r4.writeAllocationNode
            com.google.android.exoplayer2.upstream.Allocation r1 = r0.allocation
            byte[] r1 = r1.data
            long r2 = r4.totalBytesWritten
            int r0 = r0.translateOffset(r2)
            int r5 = r5.read(r1, r0, r6)
            r6 = -1
            if (r5 != r6) goto L20
            if (r7 == 0) goto L1a
            return r6
        L1a:
            java.io.EOFException r4 = new java.io.EOFException
            r4.<init>()
            throw r4
        L20:
            r4.postAppend(r5)
            return r5
    }

    public void sampleData(com.google.android.exoplayer2.util.ParsableByteArray r6, int r7) {
            r5 = this;
        L0:
            if (r7 <= 0) goto L1a
            int r0 = r5.preAppend(r7)
            com.google.android.exoplayer2.source.SampleDataQueue$AllocationNode r1 = r5.writeAllocationNode
            com.google.android.exoplayer2.upstream.Allocation r2 = r1.allocation
            byte[] r2 = r2.data
            long r3 = r5.totalBytesWritten
            int r1 = r1.translateOffset(r3)
            r6.readBytes(r2, r1, r0)
            int r7 = r7 - r0
            r5.postAppend(r0)
            goto L0
        L1a:
            return
    }
}
