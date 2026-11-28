package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface L {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements R3.L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Random f16640a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f16641b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f16642c;

        public a() {
                r1 = this;
                java.util.Random r0 = new java.util.Random
                r0.<init>()
                r1.<init>(r0)
                return
        }

        public a(java.util.Random r2) {
                r1 = this;
                r0 = 0
                int[] r0 = new int[r0]
                r1.<init>(r0, r2)
                return
        }

        public a(int[] r3, java.util.Random r4) {
                r2 = this;
                r2.<init>()
                r2.f16641b = r3
                r2.f16640a = r4
                int r4 = r3.length
                int[] r4 = new int[r4]
                r2.f16642c = r4
                r4 = 0
            Ld:
                int r0 = r3.length
                if (r4 >= r0) goto L19
                int[] r0 = r2.f16642c
                r1 = r3[r4]
                r0[r1] = r4
                int r4 = r4 + 1
                goto Ld
            L19:
                return
        }

        @Override // R3.L
        public final R3.L.a cloneAndClear() {
                r4 = this;
                R3.L$a r0 = new R3.L$a
                java.util.Random r1 = new java.util.Random
                java.util.Random r4 = r4.f16640a
                long r2 = r4.nextLong()
                r1.<init>(r2)
                r0.<init>(r1)
                return r0
        }

        @Override // R3.L
        public final R3.L.a cloneAndInsert(int r9, int r10) {
                r8 = this;
                int[] r0 = new int[r10]
                int[] r1 = new int[r10]
                r2 = 0
                r3 = r2
            L6:
                java.util.Random r4 = r8.f16640a
                int[] r5 = r8.f16641b
                if (r3 >= r10) goto L24
                int r5 = r5.length
                int r5 = r5 + 1
                int r5 = r4.nextInt(r5)
                r0[r3] = r5
                int r5 = r3 + 1
                int r4 = r4.nextInt(r5)
                r6 = r1[r4]
                r1[r3] = r6
                int r3 = r3 + r9
                r1[r4] = r3
                r3 = r5
                goto L6
            L24:
                java.util.Arrays.sort(r0)
                int r8 = r5.length
                int r8 = r8 + r10
                int[] r8 = new int[r8]
                r3 = r2
                r6 = r3
            L2d:
                int r7 = r5.length
                int r7 = r7 + r10
                if (r2 >= r7) goto L4e
                if (r3 >= r10) goto L3f
                r7 = r0[r3]
                if (r6 != r7) goto L3f
                int r7 = r3 + 1
                r3 = r1[r3]
                r8[r2] = r3
                r3 = r7
                goto L4b
            L3f:
                int r7 = r6 + 1
                r6 = r5[r6]
                r8[r2] = r6
                if (r6 < r9) goto L4a
                int r6 = r6 + r10
                r8[r2] = r6
            L4a:
                r6 = r7
            L4b:
                int r2 = r2 + 1
                goto L2d
            L4e:
                R3.L$a r9 = new R3.L$a
                java.util.Random r10 = new java.util.Random
                long r0 = r4.nextLong()
                r10.<init>(r0)
                r9.<init>(r8, r10)
                return r9
        }

        @Override // R3.L
        public final R3.L.a cloneAndRemove(int r8, int r9) {
                r7 = this;
                int r0 = r9 - r8
                int[] r1 = r7.f16641b
                int r2 = r1.length
                int r2 = r2 - r0
                int[] r2 = new int[r2]
                r3 = 0
                r4 = r3
            La:
                int r5 = r1.length
                if (r3 >= r5) goto L20
                r5 = r1[r3]
                if (r5 < r8) goto L16
                if (r5 >= r9) goto L16
                int r4 = r4 + 1
                goto L1d
            L16:
                int r6 = r3 - r4
                if (r5 < r8) goto L1b
                int r5 = r5 - r0
            L1b:
                r2[r6] = r5
            L1d:
                int r3 = r3 + 1
                goto La
            L20:
                R3.L$a r8 = new R3.L$a
                java.util.Random r9 = new java.util.Random
                java.util.Random r7 = r7.f16640a
                long r0 = r7.nextLong()
                r9.<init>(r0)
                r8.<init>(r2, r9)
                return r8
        }

        @Override // R3.L
        public final int getFirstIndex() {
                r1 = this;
                int[] r1 = r1.f16641b
                int r0 = r1.length
                if (r0 <= 0) goto L9
                r0 = 0
                r1 = r1[r0]
                return r1
            L9:
                r1 = -1
                return r1
        }

        @Override // R3.L
        public final int getLastIndex() {
                r1 = this;
                int[] r1 = r1.f16641b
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

        @Override // R3.L
        public final int getLength() {
                r0 = this;
                int[] r0 = r0.f16641b
                int r0 = r0.length
                return r0
        }

        @Override // R3.L
        public final int getNextIndex(int r2) {
                r1 = this;
                int[] r0 = r1.f16642c
                r2 = r0[r2]
                int r2 = r2 + 1
                int[] r1 = r1.f16641b
                int r0 = r1.length
                if (r2 >= r0) goto Le
                r1 = r1[r2]
                return r1
            Le:
                r1 = -1
                return r1
        }

        @Override // R3.L
        public final int getPreviousIndex(int r2) {
                r1 = this;
                int[] r0 = r1.f16642c
                r2 = r0[r2]
                r0 = -1
                int r2 = r2 + r0
                if (r2 < 0) goto Ld
                int[] r1 = r1.f16641b
                r1 = r1[r2]
                return r1
            Ld:
                return r0
        }
    }

    default R3.L a() {
            r0 = this;
            return r0
    }

    default R3.L b(int r2) {
            r1 = this;
            R3.L$a r1 = r1.cloneAndClear()
            r0 = 0
            R3.L$a r1 = r1.cloneAndInsert(r0, r2)
            return r1
    }

    R3.L.a cloneAndClear();

    R3.L.a cloneAndInsert(int r1, int r2);

    R3.L.a cloneAndRemove(int r1, int r2);

    int getFirstIndex();

    int getLastIndex();

    int getLength();

    int getNextIndex(int r1);

    int getPreviousIndex(int r1);
}
