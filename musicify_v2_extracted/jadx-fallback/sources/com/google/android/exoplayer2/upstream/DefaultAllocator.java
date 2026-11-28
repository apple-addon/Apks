package com.google.android.exoplayer2.upstream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DefaultAllocator implements com.google.android.exoplayer2.upstream.Allocator {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private com.google.android.exoplayer2.upstream.Allocation[] availableAllocations;
    private int availableCount;
    private final int individualAllocationSize;
    private final byte[] initialAllocationBlock;
    private final com.google.android.exoplayer2.upstream.Allocation[] singleAllocationReleaseHolder;
    private int targetBufferSize;
    private final boolean trimOnReset;

    public DefaultAllocator(boolean r2, int r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public DefaultAllocator(boolean r6, int r7, int r8) {
            r5 = this;
            r5.<init>()
            r0 = 0
            r1 = 1
            if (r7 <= 0) goto L9
            r2 = r1
            goto La
        L9:
            r2 = r0
        La:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            if (r8 < 0) goto L11
            r2 = r1
            goto L12
        L11:
            r2 = r0
        L12:
            com.google.android.exoplayer2.util.Assertions.checkArgument(r2)
            r5.trimOnReset = r6
            r5.individualAllocationSize = r7
            r5.availableCount = r8
            int r6 = r8 + 100
            com.google.android.exoplayer2.upstream.Allocation[] r6 = new com.google.android.exoplayer2.upstream.Allocation[r6]
            r5.availableAllocations = r6
            if (r8 <= 0) goto L3b
            int r6 = r8 * r7
            byte[] r6 = new byte[r6]
            r5.initialAllocationBlock = r6
        L29:
            if (r0 >= r8) goto L3e
            int r6 = r0 * r7
            com.google.android.exoplayer2.upstream.Allocation[] r2 = r5.availableAllocations
            com.google.android.exoplayer2.upstream.Allocation r3 = new com.google.android.exoplayer2.upstream.Allocation
            byte[] r4 = r5.initialAllocationBlock
            r3.<init>(r4, r6)
            r2[r0] = r3
            int r0 = r0 + 1
            goto L29
        L3b:
            r6 = 0
            r5.initialAllocationBlock = r6
        L3e:
            com.google.android.exoplayer2.upstream.Allocation[] r6 = new com.google.android.exoplayer2.upstream.Allocation[r1]
            r5.singleAllocationReleaseHolder = r6
            return
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized com.google.android.exoplayer2.upstream.Allocation allocate() {
            r4 = this;
            monitor-enter(r4)
            int r0 = r4.allocatedCount     // Catch: java.lang.Throwable -> L17
            int r0 = r0 + 1
            r4.allocatedCount = r0     // Catch: java.lang.Throwable -> L17
            int r0 = r4.availableCount     // Catch: java.lang.Throwable -> L17
            if (r0 <= 0) goto L19
            com.google.android.exoplayer2.upstream.Allocation[] r1 = r4.availableAllocations     // Catch: java.lang.Throwable -> L17
            int r0 = r0 + (-1)
            r4.availableCount = r0     // Catch: java.lang.Throwable -> L17
            r2 = r1[r0]     // Catch: java.lang.Throwable -> L17
            r3 = 0
            r1[r0] = r3     // Catch: java.lang.Throwable -> L17
            goto L23
        L17:
            r0 = move-exception
            goto L25
        L19:
            com.google.android.exoplayer2.upstream.Allocation r2 = new com.google.android.exoplayer2.upstream.Allocation     // Catch: java.lang.Throwable -> L17
            int r0 = r4.individualAllocationSize     // Catch: java.lang.Throwable -> L17
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L17
            r1 = 0
            r2.<init>(r0, r1)     // Catch: java.lang.Throwable -> L17
        L23:
            monitor-exit(r4)
            return r2
        L25:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public int getIndividualAllocationLength() {
            r0 = this;
            int r0 = r0.individualAllocationSize
            return r0
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized int getTotalBytesAllocated() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.allocatedCount     // Catch: java.lang.Throwable -> L8
            int r1 = r2.individualAllocationSize     // Catch: java.lang.Throwable -> L8
            int r0 = r0 * r1
            monitor-exit(r2)
            return r0
        L8:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L8
            throw r0
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized void release(com.google.android.exoplayer2.upstream.Allocation r3) {
            r2 = this;
            monitor-enter(r2)
            com.google.android.exoplayer2.upstream.Allocation[] r0 = r2.singleAllocationReleaseHolder     // Catch: java.lang.Throwable -> Lb
            r1 = 0
            r0[r1] = r3     // Catch: java.lang.Throwable -> Lb
            r2.release(r0)     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r2)
            return
        Lb:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lb
            throw r3
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized void release(com.google.android.exoplayer2.upstream.Allocation[] r7) {
            r6 = this;
            monitor-enter(r6)
            int r0 = r6.availableCount     // Catch: java.lang.Throwable -> L1c
            int r1 = r7.length     // Catch: java.lang.Throwable -> L1c
            int r1 = r1 + r0
            com.google.android.exoplayer2.upstream.Allocation[] r2 = r6.availableAllocations     // Catch: java.lang.Throwable -> L1c
            int r3 = r2.length     // Catch: java.lang.Throwable -> L1c
            if (r1 < r3) goto L1e
            int r1 = r2.length     // Catch: java.lang.Throwable -> L1c
            int r1 = r1 * 2
            int r3 = r7.length     // Catch: java.lang.Throwable -> L1c
            int r0 = r0 + r3
            int r0 = java.lang.Math.max(r1, r0)     // Catch: java.lang.Throwable -> L1c
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.Allocation[] r0 = (com.google.android.exoplayer2.upstream.Allocation[]) r0     // Catch: java.lang.Throwable -> L1c
            r6.availableAllocations = r0     // Catch: java.lang.Throwable -> L1c
            goto L1e
        L1c:
            r7 = move-exception
            goto L3c
        L1e:
            int r0 = r7.length     // Catch: java.lang.Throwable -> L1c
            r1 = 0
        L20:
            if (r1 >= r0) goto L31
            r2 = r7[r1]     // Catch: java.lang.Throwable -> L1c
            com.google.android.exoplayer2.upstream.Allocation[] r3 = r6.availableAllocations     // Catch: java.lang.Throwable -> L1c
            int r4 = r6.availableCount     // Catch: java.lang.Throwable -> L1c
            int r5 = r4 + 1
            r6.availableCount = r5     // Catch: java.lang.Throwable -> L1c
            r3[r4] = r2     // Catch: java.lang.Throwable -> L1c
            int r1 = r1 + 1
            goto L20
        L31:
            int r0 = r6.allocatedCount     // Catch: java.lang.Throwable -> L1c
            int r7 = r7.length     // Catch: java.lang.Throwable -> L1c
            int r0 = r0 - r7
            r6.allocatedCount = r0     // Catch: java.lang.Throwable -> L1c
            r6.notifyAll()     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r6)
            return
        L3c:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1c
            throw r7
    }

    public synchronized void reset() {
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.trimOnReset     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Lc
            r0 = 0
            r1.setTargetBufferSize(r0)     // Catch: java.lang.Throwable -> La
            goto Lc
        La:
            r0 = move-exception
            goto Le
        Lc:
            monitor-exit(r1)
            return
        Le:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r0
    }

    public synchronized void setTargetBufferSize(int r2) {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.targetBufferSize     // Catch: java.lang.Throwable -> L10
            if (r2 >= r0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            r1.targetBufferSize = r2     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto L12
            r1.trim()     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r2 = move-exception
            goto L14
        L12:
            monitor-exit(r1)
            return
        L14:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    @Override // com.google.android.exoplayer2.upstream.Allocator
    public synchronized void trim() {
            r8 = this;
            monitor-enter(r8)
            int r0 = r8.targetBufferSize     // Catch: java.lang.Throwable -> L40
            int r1 = r8.individualAllocationSize     // Catch: java.lang.Throwable -> L40
            int r0 = com.google.android.exoplayer2.util.Util.ceilDivide(r0, r1)     // Catch: java.lang.Throwable -> L40
            int r1 = r8.allocatedCount     // Catch: java.lang.Throwable -> L40
            int r0 = r0 - r1
            r1 = 0
            int r0 = java.lang.Math.max(r1, r0)     // Catch: java.lang.Throwable -> L40
            int r2 = r8.availableCount     // Catch: java.lang.Throwable -> L40
            if (r0 < r2) goto L17
            monitor-exit(r8)
            return
        L17:
            byte[] r3 = r8.initialAllocationBlock     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L4c
            int r2 = r2 + (-1)
        L1d:
            if (r1 > r2) goto L42
            com.google.android.exoplayer2.upstream.Allocation[] r3 = r8.availableAllocations     // Catch: java.lang.Throwable -> L40
            r4 = r3[r1]     // Catch: java.lang.Throwable -> L40
            byte[] r5 = r4.data     // Catch: java.lang.Throwable -> L40
            byte[] r6 = r8.initialAllocationBlock     // Catch: java.lang.Throwable -> L40
            if (r5 != r6) goto L2c
            int r1 = r1 + 1
            goto L1d
        L2c:
            r5 = r3[r2]     // Catch: java.lang.Throwable -> L40
            byte[] r7 = r5.data     // Catch: java.lang.Throwable -> L40
            if (r7 == r6) goto L35
            int r2 = r2 + (-1)
            goto L1d
        L35:
            int r6 = r1 + 1
            r3[r1] = r5     // Catch: java.lang.Throwable -> L40
            int r1 = r2 + (-1)
            r3[r2] = r4     // Catch: java.lang.Throwable -> L40
            r2 = r1
            r1 = r6
            goto L1d
        L40:
            r0 = move-exception
            goto L58
        L42:
            int r0 = java.lang.Math.max(r0, r1)     // Catch: java.lang.Throwable -> L40
            int r1 = r8.availableCount     // Catch: java.lang.Throwable -> L40
            if (r0 < r1) goto L4c
            monitor-exit(r8)
            return
        L4c:
            com.google.android.exoplayer2.upstream.Allocation[] r1 = r8.availableAllocations     // Catch: java.lang.Throwable -> L40
            int r2 = r8.availableCount     // Catch: java.lang.Throwable -> L40
            r3 = 0
            java.util.Arrays.fill(r1, r0, r2, r3)     // Catch: java.lang.Throwable -> L40
            r8.availableCount = r0     // Catch: java.lang.Throwable -> L40
            monitor-exit(r8)
            return
        L58:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L40
            throw r0
    }
}
