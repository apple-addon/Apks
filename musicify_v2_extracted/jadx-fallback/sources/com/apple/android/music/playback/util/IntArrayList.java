package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class IntArrayList {
    private static final int DEFAULT_CAPACITY = 10;
    private static final int[] EMPTY_ELEMENTS = null;
    private static final int MAX_CAPACITY = 2147483639;
    private int[] elements;
    private int size;

    static {
            r0 = 0
            int[] r0 = new int[r0]
            com.apple.android.music.playback.util.IntArrayList.EMPTY_ELEMENTS = r0
            return
    }

    public IntArrayList() {
            r1 = this;
            r1.<init>()
            int[] r0 = com.apple.android.music.playback.util.IntArrayList.EMPTY_ELEMENTS
            r1.elements = r0
            r0 = 0
            r1.size = r0
            return
    }

    public IntArrayList(int r1) {
            r0 = this;
            r0.<init>()
            int[] r1 = new int[r1]
            r0.elements = r1
            r1 = 0
            r0.size = r1
            return
    }

    public void add(int r4) {
            r3 = this;
            int r0 = r3.size
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            int[] r0 = r3.elements
            int r1 = r3.size
            int r2 = r1 + 1
            r3.size = r2
            r0[r1] = r4
            return
    }

    public void add(int r4, int r5) {
            r3 = this;
            if (r4 < 0) goto L20
            int r0 = r3.size
            if (r4 > r0) goto L20
            int r0 = r0 + 1
            r3.ensureCapacity(r0)
            int[] r0 = r3.elements
            int r1 = r4 + 1
            int r2 = r3.size
            int r2 = r2 - r4
            java.lang.System.arraycopy(r0, r4, r0, r1, r2)
            int[] r0 = r3.elements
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

    public void clear() {
            r1 = this;
            r0 = 0
            r1.size = r0
            return
    }

    public void ensureCapacity(int r4) {
            r3 = this;
            int[] r0 = r3.elements
            int[] r1 = com.apple.android.music.playback.util.IntArrayList.EMPTY_ELEMENTS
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
            int[] r4 = java.util.Arrays.copyOf(r0, r4)
            r3.elements = r4
        L28:
            return
    }

    public boolean equals(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof com.apple.android.music.playback.util.IntArrayList
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.util.IntArrayList r6 = (com.apple.android.music.playback.util.IntArrayList) r6
            int r1 = r5.size
            int r3 = r6.size
            if (r1 == r3) goto L13
            return r2
        L13:
            int[] r6 = r6.elements
            r1 = r2
        L16:
            int r3 = r5.size
            if (r1 >= r3) goto L26
            int[] r3 = r5.elements
            r3 = r3[r1]
            r4 = r6[r1]
            if (r3 == r4) goto L23
            return r2
        L23:
            int r1 = r1 + 1
            goto L16
        L26:
            return r0
    }

    public int get(int r2) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.size
            if (r2 >= r0) goto Lb
            int[] r1 = r1.elements
            r1 = r1[r2]
            return r1
        Lb:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            r1.<init>()
            throw r1
    }

    public int hashCode() {
            r3 = this;
            r0 = 1
            r1 = 0
        L2:
            int r2 = r3.size
            if (r1 >= r2) goto L10
            int r0 = r0 * 31
            int[] r2 = r3.elements
            r2 = r2[r1]
            int r0 = r0 + r2
            int r1 = r1 + 1
            goto L2
        L10:
            return r0
    }

    public int indexOf(int r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.size
            if (r0 >= r1) goto Lf
            int[] r1 = r2.elements
            r1 = r1[r0]
            if (r1 != r3) goto Lc
            return r0
        Lc:
            int r0 = r0 + 1
            goto L1
        Lf:
            r2 = -1
            return r2
    }

    public int remove(int r5) {
            r4 = this;
            if (r5 < 0) goto L1b
            int r0 = r4.size
            if (r5 >= r0) goto L1b
            int[] r1 = r4.elements
            r2 = r1[r5]
            int r0 = r0 - r5
            int r0 = r0 + (-1)
            if (r0 <= 0) goto L14
            int r3 = r5 + 1
            java.lang.System.arraycopy(r1, r3, r1, r5, r0)
        L14:
            int r5 = r4.size
            int r5 = r5 + (-1)
            r4.size = r5
            return r2
        L1b:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            r4.<init>()
            throw r4
    }

    public void set(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto Lb
            int r0 = r1.size
            if (r2 >= r0) goto Lb
            int[] r1 = r1.elements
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
            int[] r1 = r3.elements
            int r2 = r1.length
            if (r0 >= r2) goto Ld
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            r3.elements = r0
        Ld:
            return
    }
}
