package org.bytedeco.javacpp.indexer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class HyperslabIndex extends org.bytedeco.javacpp.indexer.StrideIndex {
    protected long[] selectionBlocks;
    protected long[] selectionCounts;
    protected long[] selectionOffsets;
    protected long[] selectionStrides;

    public HyperslabIndex(long[] r8, long[] r9, long[] r10, long[] r11, long[] r12) {
            r7 = this;
            long[] r2 = org.bytedeco.javacpp.indexer.StrideIndex.defaultStrides(r8)
            r0 = r7
            r1 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public HyperslabIndex(long[] r3, long[] r4, long[] r5, long[] r6, long[] r7, long[] r8) {
            r2 = this;
            r2.<init>(r3, r4)
            r2.selectionOffsets = r5
            r2.selectionStrides = r6
            r2.selectionCounts = r7
            r2.selectionBlocks = r8
            r3 = 0
        Lc:
            int r4 = r7.length
            if (r3 >= r4) goto L1b
            long[] r4 = r2.sizes
            r5 = r7[r3]
            r0 = r8[r3]
            long r5 = r5 * r0
            r4[r3] = r5
            int r3 = r3 + 1
            goto Lc
        L1b:
            return
    }

    @Override // org.bytedeco.javacpp.indexer.StrideIndex, org.bytedeco.javacpp.indexer.Index
    public long index(long r11) {
            r10 = this;
            long[] r0 = r10.selectionOffsets
            r1 = 0
            r2 = r0[r1]
            long[] r0 = r10.selectionStrides
            r4 = r0[r1]
            long[] r0 = r10.selectionBlocks
            r6 = r0[r1]
            long r8 = r11 / r6
            long r8 = r8 * r4
            long r8 = r8 + r2
            long r11 = r11 % r6
            long r11 = r11 + r8
            long[] r10 = r10.strides
            r0 = r10[r1]
            long r11 = r11 * r0
            return r11
    }

    @Override // org.bytedeco.javacpp.indexer.StrideIndex, org.bytedeco.javacpp.indexer.Index
    public long index(long r15, long r17) {
            r14 = this;
            long[] r0 = r14.selectionOffsets
            r1 = 0
            r2 = r0[r1]
            long[] r4 = r14.selectionStrides
            r5 = r4[r1]
            long[] r7 = r14.selectionBlocks
            r8 = r7[r1]
            long r10 = r15 / r8
            long r10 = r10 * r5
            long r10 = r10 + r2
            long r2 = r15 % r8
            long r2 = r2 + r10
            long[] r14 = r14.strides
            r5 = r14[r1]
            long r2 = r2 * r5
            r1 = 1
            r5 = r0[r1]
            r8 = r4[r1]
            r10 = r7[r1]
            long r12 = r17 / r10
            long r12 = r12 * r8
            long r12 = r12 + r5
            long r4 = r17 % r10
            long r4 = r4 + r12
            r0 = r14[r1]
            long r4 = r4 * r0
            long r4 = r4 + r2
            return r4
    }

    @Override // org.bytedeco.javacpp.indexer.StrideIndex, org.bytedeco.javacpp.indexer.Index
    public long index(long r15, long r17, long r19) {
            r14 = this;
            long[] r0 = r14.selectionOffsets
            r1 = 0
            r2 = r0[r1]
            long[] r4 = r14.selectionStrides
            r5 = r4[r1]
            long[] r7 = r14.selectionBlocks
            r8 = r7[r1]
            long r10 = r15 / r8
            long r10 = r10 * r5
            long r10 = r10 + r2
            long r2 = r15 % r8
            long r2 = r2 + r10
            long[] r14 = r14.strides
            r5 = r14[r1]
            long r2 = r2 * r5
            r1 = 1
            r5 = r0[r1]
            r8 = r4[r1]
            r10 = r7[r1]
            long r12 = r17 / r10
            long r12 = r12 * r8
            long r12 = r12 + r5
            long r5 = r17 % r10
            long r5 = r5 + r12
            r8 = r14[r1]
            long r5 = r5 * r8
            long r5 = r5 + r2
            r1 = 2
            r2 = r0[r1]
            r8 = r4[r1]
            r10 = r7[r1]
            long r12 = r19 / r10
            long r12 = r12 * r8
            long r12 = r12 + r2
            long r2 = r19 % r10
            long r2 = r2 + r12
            r0 = r14[r1]
            long r2 = r2 * r0
            long r2 = r2 + r5
            return r2
    }

    @Override // org.bytedeco.javacpp.indexer.StrideIndex, org.bytedeco.javacpp.indexer.Index
    public long index(long... r14) {
            r13 = this;
            r0 = 0
            r2 = 0
        L3:
            int r3 = r14.length
            if (r2 >= r3) goto L23
            r3 = r14[r2]
            long[] r5 = r13.selectionOffsets
            r5 = r5[r2]
            long[] r7 = r13.selectionStrides
            r7 = r7[r2]
            long[] r9 = r13.selectionBlocks
            r9 = r9[r2]
            long r11 = r3 / r9
            long r11 = r11 * r7
            long r11 = r11 + r5
            long r3 = r3 % r9
            long r3 = r3 + r11
            long[] r5 = r13.strides
            r5 = r5[r2]
            long r3 = r3 * r5
            long r0 = r0 + r3
            int r2 = r2 + 1
            goto L3
        L23:
            return r0
    }
}
