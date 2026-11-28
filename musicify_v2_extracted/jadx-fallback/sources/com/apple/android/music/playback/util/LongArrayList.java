package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LongArrayList {
    private static final int DEFAULT_CAPACITY = 10;
    private static final long[] EMPTY_ELEMENTS = null;
    private static final int MAX_CAPACITY = 2147483639;
    private long[] elements;
    private int size;

    static {
            r0 = 0
            long[] r0 = new long[r0]
            com.apple.android.music.playback.util.LongArrayList.EMPTY_ELEMENTS = r0
            return
    }

    public LongArrayList() {
            r1 = this;
            r1.<init>()
            long[] r0 = com.apple.android.music.playback.util.LongArrayList.EMPTY_ELEMENTS
            r1.elements = r0
            r0 = 0
            r1.size = r0
            return
    }

    public LongArrayList(int r1) {
            r0 = this;
            r0.<init>()
            long[] r1 = new long[r1]
            r0.elements = r1
            r1 = 0
            r0.size = r1
            return
    }

    public void add(int r4, long r5) {
            r3 = this;
            if (r4 < 0) goto L20
            int r0 = r3.size
            if (r4 > r0) goto L20
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            long[] r0 = r3.elements
            int r1 = r4 + 1
            int r2 = r3.size
            int r2 = r2 - r4
            java.lang.System.arraycopy(r0, r4, r0, r1, r2)
            long[] r0 = r3.elements
            r0[r4] = r5
            int r4 = r3.size
            int r4 = r4 + 1
            r3.size = r4
            return
        L20:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            r3.<init>()
            throw r3
    }

    public void add(long r4) {
            r3 = this;
            int r0 = r3.size
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            long[] r0 = r3.elements
            int r1 = r3.size
            int r2 = r1 + 1
            r3.size = r2
            r0[r1] = r4
            return
    }

    public void clear() {
            r1 = this;
            r0 = 0
            r1.size = r0
            return
    }

    public com.apple.android.music.playback.util.LongArrayList clone() {
            r2 = this;
            com.apple.android.music.playback.util.LongArrayList r0 = new com.apple.android.music.playback.util.LongArrayList
            long[] r1 = r2.elements
            int r1 = r1.length
            r0.<init>(r1)
            long[] r1 = r2.elements
            java.lang.Object r1 = r1.clone()
            long[] r1 = (long[]) r1
            r0.elements = r1
            int r2 = r2.size
            r0.size = r2
            return r0
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object m24clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.playback.util.LongArrayList r0 = r0.clone()
            return r0
    }

    public void ensureCapacity(int r4) {
            r3 = this;
            long[] r0 = r3.elements
            long[] r1 = com.apple.android.music.playback.util.LongArrayList.EMPTY_ELEMENTS
            if (r0 != r1) goto Lb
            r1 = 10
            if (r4 >= r1) goto Lb
            r4 = r1
        Lb:
            int r1 = r0.length
            int r1 = r4 - r1
            if (r1 <= 0) goto L28
            int r1 = r0.length
            int r2 = r1 >> 1
            int r1 = r1 + r2
            int r2 = r1 - r4
            if (r2 >= 0) goto L19
            goto L1a
        L19:
            r4 = r1
        L1a:
            r1 = 2147483639(0x7ffffff7, float:NaN)
            int r2 = r4 - r1
            if (r2 <= 0) goto L22
            r4 = r1
        L22:
            long[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.elements = r4
        L28:
            return
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.android.music.playback.util.LongArrayList
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.util.LongArrayList r8 = (com.apple.android.music.playback.util.LongArrayList) r8
            int r1 = r7.size
            int r3 = r8.size
            if (r1 == r3) goto L13
            return r2
        L13:
            long[] r8 = r8.elements
            r1 = r2
        L16:
            int r3 = r7.size
            if (r1 >= r3) goto L28
            long[] r3 = r7.elements
            r3 = r3[r1]
            r5 = r8[r1]
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L25
            return r2
        L25:
            int r1 = r1 + 1
            goto L16
        L28:
            return r0
    }

    public long get(int r2) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.size
            if (r2 >= r0) goto Lb
            long[] r1 = r1.elements
            r1 = r1[r2]
            return r1
        Lb:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            r1.<init>()
            throw r1
    }

    public int hashCode() {
            r6 = this;
            r0 = 1
            r1 = 0
        L2:
            int r2 = r6.size
            if (r1 >= r2) goto L16
            long[] r2 = r6.elements
            r2 = r2[r1]
            int r0 = r0 * 31
            r4 = 32
            long r4 = r2 >>> r4
            long r2 = r2 ^ r4
            int r2 = (int) r2
            int r0 = r0 + r2
            int r1 = r1 + 1
            goto L2
        L16:
            return r0
    }

    public int indexOf(long r4) {
            r3 = this;
            r0 = 0
        L1:
            int r1 = r3.size
            if (r0 >= r1) goto L11
            long[] r1 = r3.elements
            r1 = r1[r0]
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto Le
            return r0
        Le:
            int r0 = r0 + 1
            goto L1
        L11:
            r3 = -1
            return r3
    }

    public long remove(int r6) {
            r5 = this;
            if (r6 < 0) goto L1b
            int r0 = r5.size
            if (r6 >= r0) goto L1b
            long[] r1 = r5.elements
            r2 = r1[r6]
            int r0 = r0 - r6
            int r0 = r0 + (-1)
            if (r0 <= 0) goto L14
            int r4 = r6 + 1
            java.lang.System.arraycopy(r1, r4, r1, r6, r0)
        L14:
            int r6 = r5.size
            int r6 = r6 + (-1)
            r5.size = r6
            return r2
        L1b:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            r5.<init>()
            throw r5
    }

    public void set(int r2, long r3) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.size
            if (r2 >= r0) goto Lb
            long[] r1 = r1.elements
            r1[r2] = r3
            return
        Lb:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            r1.<init>()
            throw r1
    }

    public int size() {
            r0 = this;
            int r0 = r0.size
            return r0
    }

    public void trimToSize() {
            r3 = this;
            int r0 = r3.size
            long[] r1 = r3.elements
            int r2 = r1.length
            if (r0 >= r2) goto Ld
            long[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.elements = r0
        Ld:
            return
    }
}
