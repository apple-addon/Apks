package com.google.android.exoplayer2.source;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface ShuffleOrder {

    /* JADX INFO: compiled from: MusicApp */
    public static class DefaultShuffleOrder implements com.google.android.exoplayer2.source.ShuffleOrder {
        private final int[] indexInShuffled;
        private final java.util.Random random;
        private final int[] shuffled;

        public DefaultShuffleOrder(int r2) {
                r1 = this;
                java.util.Random r0 = new java.util.Random
                r0.<init>()
                r1.<init>(r2, r0)
                return
        }

        public DefaultShuffleOrder(int r2, long r3) {
                r1 = this;
                java.util.Random r0 = new java.util.Random
                r0.<init>(r3)
                r1.<init>(r2, r0)
                return
        }

        private DefaultShuffleOrder(int r1, java.util.Random r2) {
                r0 = this;
                int[] r1 = createShuffledList(r1, r2)
                r0.<init>(r1, r2)
                return
        }

        public DefaultShuffleOrder(int[] r2, long r3) {
                r1 = this;
                int r0 = r2.length
                int[] r2 = java.util.Arrays.copyOf(r2, r0)
                java.util.Random r0 = new java.util.Random
                r0.<init>(r3)
                r1.<init>(r2, r0)
                return
        }

        private DefaultShuffleOrder(int[] r3, java.util.Random r4) {
                r2 = this;
                r2.<init>()
                r2.shuffled = r3
                r2.random = r4
                int r4 = r3.length
                int[] r4 = new int[r4]
                r2.indexInShuffled = r4
                r4 = 0
            Ld:
                int r0 = r3.length
                if (r4 >= r0) goto L19
                int[] r0 = r2.indexInShuffled
                r1 = r3[r4]
                r0[r1] = r4
                int r4 = r4 + 1
                goto Ld
            L19:
                return
        }

        private static int[] createShuffledList(int r5, java.util.Random r6) {
                int[] r0 = new int[r5]
                r1 = 0
            L3:
                if (r1 >= r5) goto L13
                int r2 = r1 + 1
                int r3 = r6.nextInt(r2)
                r4 = r0[r3]
                r0[r1] = r4
                r0[r3] = r1
                r1 = r2
                goto L3
            L13:
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public com.google.android.exoplayer2.source.ShuffleOrder cloneAndClear() {
                r4 = this;
                com.google.android.exoplayer2.source.ShuffleOrder$DefaultShuffleOrder r0 = new com.google.android.exoplayer2.source.ShuffleOrder$DefaultShuffleOrder
                java.util.Random r1 = new java.util.Random
                java.util.Random r4 = r4.random
                long r2 = r4.nextLong()
                r1.<init>(r2)
                r4 = 0
                r0.<init>(r4, r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public com.google.android.exoplayer2.source.ShuffleOrder cloneAndInsert(int r9, int r10) {
                r8 = this;
                int[] r0 = new int[r10]
                int[] r1 = new int[r10]
                r2 = 0
                r3 = r2
            L6:
                if (r3 >= r10) goto L26
                java.util.Random r4 = r8.random
                int[] r5 = r8.shuffled
                int r5 = r5.length
                int r5 = r5 + 1
                int r4 = r4.nextInt(r5)
                r0[r3] = r4
                java.util.Random r4 = r8.random
                int r5 = r3 + 1
                int r4 = r4.nextInt(r5)
                r6 = r1[r4]
                r1[r3] = r6
                int r3 = r3 + r9
                r1[r4] = r3
                r3 = r5
                goto L6
            L26:
                java.util.Arrays.sort(r0)
                int[] r3 = r8.shuffled
                int r3 = r3.length
                int r3 = r3 + r10
                int[] r3 = new int[r3]
                r4 = r2
                r5 = r4
            L31:
                int[] r6 = r8.shuffled
                int r7 = r6.length
                int r7 = r7 + r10
                if (r2 >= r7) goto L54
                if (r4 >= r10) goto L45
                r7 = r0[r4]
                if (r5 != r7) goto L45
                int r6 = r4 + 1
                r4 = r1[r4]
                r3[r2] = r4
                r4 = r6
                goto L51
            L45:
                int r7 = r5 + 1
                r5 = r6[r5]
                r3[r2] = r5
                if (r5 < r9) goto L50
                int r5 = r5 + r10
                r3[r2] = r5
            L50:
                r5 = r7
            L51:
                int r2 = r2 + 1
                goto L31
            L54:
                com.google.android.exoplayer2.source.ShuffleOrder$DefaultShuffleOrder r9 = new com.google.android.exoplayer2.source.ShuffleOrder$DefaultShuffleOrder
                java.util.Random r10 = new java.util.Random
                java.util.Random r8 = r8.random
                long r0 = r8.nextLong()
                r10.<init>(r0)
                r9.<init>(r3, r10)
                return r9
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public com.google.android.exoplayer2.source.ShuffleOrder cloneAndRemove(int r7, int r8) {
                r6 = this;
                int r0 = r8 - r7
                int[] r1 = r6.shuffled
                int r1 = r1.length
                int r1 = r1 - r0
                int[] r1 = new int[r1]
                r2 = 0
                r3 = r2
            La:
                int[] r4 = r6.shuffled
                int r5 = r4.length
                if (r2 >= r5) goto L22
                r4 = r4[r2]
                if (r4 < r7) goto L18
                if (r4 >= r8) goto L18
                int r3 = r3 + 1
                goto L1f
            L18:
                int r5 = r2 - r3
                if (r4 < r7) goto L1d
                int r4 = r4 - r0
            L1d:
                r1[r5] = r4
            L1f:
                int r2 = r2 + 1
                goto La
            L22:
                com.google.android.exoplayer2.source.ShuffleOrder$DefaultShuffleOrder r7 = new com.google.android.exoplayer2.source.ShuffleOrder$DefaultShuffleOrder
                java.util.Random r8 = new java.util.Random
                java.util.Random r6 = r6.random
                long r2 = r6.nextLong()
                r8.<init>(r2)
                r7.<init>(r1, r8)
                return r7
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
                r1 = this;
                int[] r1 = r1.shuffled
                int r0 = r1.length
                if (r0 <= 0) goto L9
                r0 = 0
                r1 = r1[r0]
                return r1
            L9:
                r1 = -1
                return r1
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
                r1 = this;
                int[] r1 = r1.shuffled
                int r0 = r1.length
                if (r0 <= 0) goto Lb
                int r0 = r1.length
                int r0 = r0 + (-1)
                r1 = r1[r0]
                return r1
            Lb:
                r1 = -1
                return r1
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
                r0 = this;
                int[] r0 = r0.shuffled
                int r0 = r0.length
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int r2) {
                r1 = this;
                int[] r0 = r1.indexInShuffled
                r2 = r0[r2]
                int r2 = r2 + 1
                int[] r1 = r1.shuffled
                int r0 = r1.length
                if (r2 >= r0) goto Le
                r1 = r1[r2]
                return r1
            Le:
                r1 = -1
                return r1
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int r2) {
                r1 = this;
                int[] r0 = r1.indexInShuffled
                r2 = r0[r2]
                r0 = -1
                int r2 = r2 + r0
                if (r2 < 0) goto Ld
                int[] r1 = r1.shuffled
                r1 = r1[r2]
                return r1
            Ld:
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class UnshuffledShuffleOrder implements com.google.android.exoplayer2.source.ShuffleOrder {
        private final int length;

        public UnshuffledShuffleOrder(int r1) {
                r0 = this;
                r0.<init>()
                r0.length = r1
                return
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public com.google.android.exoplayer2.source.ShuffleOrder cloneAndClear() {
                r1 = this;
                com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder r1 = new com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder
                r0 = 0
                r1.<init>(r0)
                return r1
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public com.google.android.exoplayer2.source.ShuffleOrder cloneAndInsert(int r1, int r2) {
                r0 = this;
                com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder r1 = new com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder
                int r0 = r0.length
                int r0 = r0 + r2
                r1.<init>(r0)
                return r1
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public com.google.android.exoplayer2.source.ShuffleOrder cloneAndRemove(int r2, int r3) {
                r1 = this;
                com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder r0 = new com.google.android.exoplayer2.source.ShuffleOrder$UnshuffledShuffleOrder
                int r1 = r1.length
                int r1 = r1 - r3
                int r1 = r1 + r2
                r0.<init>(r1)
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getFirstIndex() {
                r0 = this;
                int r0 = r0.length
                if (r0 <= 0) goto L6
                r0 = 0
                return r0
            L6:
                r0 = -1
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLastIndex() {
                r0 = this;
                int r0 = r0.length
                if (r0 <= 0) goto L7
                int r0 = r0 + (-1)
                return r0
            L7:
                r0 = -1
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getLength() {
                r0 = this;
                int r0 = r0.length
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getNextIndex(int r1) {
                r0 = this;
                int r1 = r1 + 1
                int r0 = r0.length
                if (r1 >= r0) goto L7
                return r1
            L7:
                r0 = -1
                return r0
        }

        @Override // com.google.android.exoplayer2.source.ShuffleOrder
        public int getPreviousIndex(int r1) {
                r0 = this;
                r0 = -1
                int r1 = r1 + r0
                if (r1 < 0) goto L5
                return r1
            L5:
                return r0
        }
    }

    com.google.android.exoplayer2.source.ShuffleOrder cloneAndClear();

    com.google.android.exoplayer2.source.ShuffleOrder cloneAndInsert(int r1, int r2);

    com.google.android.exoplayer2.source.ShuffleOrder cloneAndRemove(int r1, int r2);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int r1);

    int getPreviousIndex(int r1);
}
