package Yf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends p082de.AbstractC4927f {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends java.util.AbstractList<java.lang.Integer> implements java.util.RandomAccess, java.io.Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f26978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f26979b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f26980c;

        public a(int r1, int r2, int[] r3) {
                r0 = this;
                r0.<init>()
                r0.f26978a = r3
                r0.f26979b = r1
                r0.f26980c = r2
                return
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean contains(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof java.lang.Integer
                if (r0 == 0) goto L19
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r3 = r3.intValue()
                int[] r0 = r2.f26978a
                int r1 = r2.f26979b
                int r2 = r2.f26980c
                int r2 = Yf.b.l1(r3, r0, r1, r2)
                r3 = -1
                if (r2 == r3) goto L19
                r2 = 1
                return r2
            L19:
                r2 = 0
                return r2
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r8 != r7) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof Yf.b.a
                if (r1 == 0) goto L2e
                Yf.b$a r8 = (Yf.b.a) r8
                int r1 = r7.size()
                int r2 = r8.size()
                r3 = 0
                if (r2 == r1) goto L16
                return r3
            L16:
                r2 = r3
            L17:
                if (r2 >= r1) goto L2d
                int r4 = r7.f26979b
                int r4 = r4 + r2
                int[] r5 = r7.f26978a
                r4 = r5[r4]
                int r5 = r8.f26979b
                int r5 = r5 + r2
                int[] r6 = r8.f26978a
                r5 = r6[r5]
                if (r4 == r5) goto L2a
                return r3
            L2a:
                int r2 = r2 + 1
                goto L17
            L2d:
                return r0
            L2e:
                boolean r7 = super.equals(r8)
                return r7
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.lang.Object get(int r2) {
                r1 = this;
                int r0 = r1.size()
                F3.m.s(r2, r0)
                int r0 = r1.f26979b
                int r0 = r0 + r2
                int[] r1 = r1.f26978a
                r1 = r1[r0]
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public final int hashCode() {
                r3 = this;
                r0 = 1
                int r1 = r3.f26979b
            L3:
                int r2 = r3.f26980c
                if (r1 >= r2) goto L11
                int r0 = r0 * 31
                int[] r2 = r3.f26978a
                r2 = r2[r1]
                int r0 = r0 + r2
                int r1 = r1 + 1
                goto L3
            L11:
                return r0
        }

        @Override // java.util.AbstractList, java.util.List
        public final int indexOf(java.lang.Object r3) {
                r2 = this;
                boolean r0 = r3 instanceof java.lang.Integer
                if (r0 == 0) goto L18
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r3 = r3.intValue()
                int[] r0 = r2.f26978a
                int r1 = r2.f26979b
                int r2 = r2.f26980c
                int r2 = Yf.b.l1(r3, r0, r1, r2)
                if (r2 < 0) goto L18
                int r2 = r2 - r1
                return r2
            L18:
                r2 = -1
                return r2
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final boolean isEmpty() {
                r0 = this;
                r0 = 0
                return r0
        }

        @Override // java.util.AbstractList, java.util.List
        public final int lastIndexOf(java.lang.Object r5) {
                r4 = this;
                boolean r0 = r5 instanceof java.lang.Integer
                r1 = -1
                if (r0 == 0) goto L22
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                int r0 = r4.f26980c
                int r0 = r0 + (-1)
            Lf:
                int r2 = r4.f26979b
                if (r0 < r2) goto L1d
                int[] r3 = r4.f26978a
                r3 = r3[r0]
                if (r3 != r5) goto L1a
                goto L1e
            L1a:
                int r0 = r0 + (-1)
                goto Lf
            L1d:
                r0 = r1
            L1e:
                if (r0 < 0) goto L22
                int r0 = r0 - r2
                return r0
            L22:
                return r1
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.lang.Object set(int r2, java.lang.Object r3) {
                r1 = this;
                java.lang.Integer r3 = (java.lang.Integer) r3
                int r0 = r1.size()
                F3.m.s(r2, r0)
                int r0 = r1.f26979b
                int r0 = r0 + r2
                int[] r1 = r1.f26978a
                r2 = r1[r0]
                r3.getClass()
                int r3 = r3.intValue()
                r1[r0] = r3
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                return r1
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public final int size() {
                r1 = this;
                int r0 = r1.f26980c
                int r1 = r1.f26979b
                int r0 = r0 - r1
                return r0
        }

        @Override // java.util.AbstractList, java.util.List
        public final java.util.List<java.lang.Integer> subList(int r3, int r4) {
                r2 = this;
                int r0 = r2.size()
                F3.m.w(r3, r4, r0)
                if (r3 != r4) goto Lc
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                return r2
            Lc:
                Yf.b$a r0 = new Yf.b$a
                int r1 = r2.f26979b
                int r3 = r3 + r1
                int r1 = r1 + r4
                int[] r2 = r2.f26978a
                r0.<init>(r3, r1, r2)
                return r0
        }

        @Override // java.util.AbstractCollection
        public final java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                int r1 = r4.size()
                int r1 = r1 * 5
                r0.<init>(r1)
                r1 = 91
                r0.append(r1)
                int[] r1 = r4.f26978a
                int r2 = r4.f26979b
                r3 = r1[r2]
                r0.append(r3)
            L19:
                int r2 = r2 + 1
                int r3 = r4.f26980c
                if (r2 >= r3) goto L2a
                java.lang.String r3 = ", "
                r0.append(r3)
                r3 = r1[r2]
                r0.append(r3)
                goto L19
            L2a:
                r4 = 93
                r0.append(r4)
                java.lang.String r4 = r0.toString()
                return r4
        }
    }

    public static java.util.List<java.lang.Integer> h1(int... r3) {
            int r0 = r3.length
            if (r0 != 0) goto L6
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
        L6:
            Yf.b$a r0 = new Yf.b$a
            int r1 = r3.length
            r2 = 0
            r0.<init>(r2, r1, r3)
            return r0
    }

    public static int i1(long r3) {
            int r0 = (int) r3
            long r1 = (long) r0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            java.lang.String r2 = "Out of range: %s"
            F3.m.o(r1, r2, r3)
            return r0
    }

    public static int j1(int r3, int r4) {
            r0 = 1073741823(0x3fffffff, float:1.9999999)
            if (r4 > r0) goto L7
            r1 = 1
            goto L8
        L7:
            r1 = 0
        L8:
            java.lang.String r2 = "min (%s) must be less than or equal to max (%s)"
            F3.m.l(r2, r4, r0, r1)
            int r3 = java.lang.Math.max(r3, r4)
            int r3 = java.lang.Math.min(r3, r0)
            return r3
    }

    public static int k1(byte r0, byte r1, byte r2, byte r3) {
            int r0 = r0 << 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 16
            r0 = r0 | r1
            r1 = r2 & 255(0xff, float:3.57E-43)
            int r1 = r1 << 8
            r0 = r0 | r1
            r1 = r3 & 255(0xff, float:3.57E-43)
            r0 = r0 | r1
            return r0
    }

    public static int l1(int r1, int[] r2, int r3, int r4) {
        L0:
            if (r3 >= r4) goto La
            r0 = r2[r3]
            if (r0 != r1) goto L7
            return r3
        L7:
            int r3 = r3 + 1
            goto L0
        La:
            r1 = -1
            return r1
    }

    public static int m1(long r2) {
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto Lb
            r2 = 2147483647(0x7fffffff, float:NaN)
            return r2
        Lb:
            r0 = -2147483648(0xffffffff80000000, double:NaN)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L15
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            return r2
        L15:
            int r2 = (int) r2
            return r2
    }

    public static int[] n1(java.util.Collection<? extends java.lang.Number> r4) {
            boolean r0 = r4 instanceof Yf.b.a
            if (r0 == 0) goto L11
            Yf.b$a r4 = (Yf.b.a) r4
            int r0 = r4.f26979b
            int r1 = r4.f26980c
            int[] r4 = r4.f26978a
            int[] r4 = java.util.Arrays.copyOfRange(r4, r0, r1)
            return r4
        L11:
            java.lang.Object[] r4 = r4.toArray()
            int r0 = r4.length
            int[] r1 = new int[r0]
            r2 = 0
        L19:
            if (r2 >= r0) goto L2b
            r3 = r4[r2]
            r3.getClass()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r1[r2] = r3
            int r2 = r2 + 1
            goto L19
        L2b:
            return r1
    }

    public static java.lang.Integer o1(java.lang.String r21) {
            r0 = r21
            r1 = 1
            r0.getClass()
            boolean r2 = r0.isEmpty()
            r3 = 0
            if (r2 == 0) goto L10
        Ld:
            r0 = r3
            goto L85
        L10:
            r2 = 0
            char r4 = r0.charAt(r2)
            r5 = 45
            if (r4 != r5) goto L1a
            r2 = r1
        L1a:
            int r4 = r0.length()
            if (r2 != r4) goto L21
            goto Ld
        L21:
            int r4 = r2 + 1
            char r5 = r0.charAt(r2)
            r6 = -1
            r7 = 128(0x80, float:1.8E-43)
            if (r5 >= r7) goto L31
            byte[] r8 = Yf.c.a.f26981a
            r5 = r8[r5]
            goto L34
        L31:
            byte[] r5 = Yf.c.a.f26981a
            r5 = r6
        L34:
            if (r5 < 0) goto Ld
            r8 = 10
            if (r5 < r8) goto L3b
            goto Ld
        L3b:
            int r5 = -r5
            long r9 = (long) r5
            long r11 = (long) r8
            r13 = -9223372036854775808
            long r15 = r13 / r11
        L42:
            int r5 = r0.length()
            if (r4 >= r5) goto L72
            int r5 = r4 + 1
            char r4 = r0.charAt(r4)
            if (r4 >= r7) goto L55
            byte[] r17 = Yf.c.a.f26981a
            r4 = r17[r4]
            goto L58
        L55:
            byte[] r4 = Yf.c.a.f26981a
            r4 = r6
        L58:
            if (r4 < 0) goto Ld
            if (r4 >= r8) goto Ld
            int r17 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r17 >= 0) goto L61
            goto Ld
        L61:
            long r9 = r9 * r11
            r18 = r2
            long r1 = (long) r4
            long r19 = r1 + r13
            int r4 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r4 >= 0) goto L6c
            goto Ld
        L6c:
            long r9 = r9 - r1
            r4 = r5
            r2 = r18
            r1 = 1
            goto L42
        L72:
            r18 = r2
            if (r18 == 0) goto L7b
            java.lang.Long r0 = java.lang.Long.valueOf(r9)
            goto L85
        L7b:
            int r0 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r0 != 0) goto L80
            goto Ld
        L80:
            long r0 = -r9
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L85:
            if (r0 == 0) goto L9e
            long r1 = r0.longValue()
            int r4 = r0.intValue()
            long r4 = (long) r4
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L95
            goto L9e
        L95:
            int r0 = r0.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L9e:
            return r3
    }
}
