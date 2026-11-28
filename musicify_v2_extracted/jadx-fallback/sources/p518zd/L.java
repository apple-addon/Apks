package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, p303od.l<?>> f87379a = null;

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class a extends p518zd.AbstractC7060a<boolean[]> {
        static {
                Ad.n r0 = Ad.n.f463c
                r0.getClass()
                java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
                Ad.n.i(r0)
                return
        }

        @Override // p303od.l
        public final boolean d(java.lang.Object r1, p303od.w r2) {
                r0 = this;
                boolean[] r1 = (boolean[]) r1
                int r0 = r1.length
                if (r0 != 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // p303od.l
        public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
                r3 = this;
                boolean[] r4 = (boolean[]) r4
                int r0 = r4.length
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L19
                boolean r3 = r3.p(r6)
                if (r3 == 0) goto L19
                int r3 = r4.length
            Le:
                if (r1 >= r3) goto L18
                boolean r6 = r4[r1]
                r5.k(r6)
                int r1 = r1 + 1
                goto Le
            L18:
                return
            L19:
                r5.e0()
                r5.h(r4)
                int r3 = r4.length
            L20:
                if (r1 >= r3) goto L2a
                boolean r6 = r4[r1]
                r5.k(r6)
                int r1 = r1 + 1
                goto L20
            L2a:
                r5.l()
                return
        }

        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d r1) {
                r0 = this;
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final p303od.l<?> q(p303od.c r2, java.lang.Boolean r3) {
                r1 = this;
                zd.L$a r0 = new zd.L$a
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final void r(boolean[] r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
                r1 = this;
                boolean[] r2 = (boolean[]) r2
                int r1 = r2.length
                r4 = 0
            L4:
                if (r4 >= r1) goto Le
                boolean r0 = r2[r4]
                r3.k(r0)
                int r4 = r4 + 1
                goto L4
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class b extends p518zd.U<char[]> {
        @Override // p303od.l
        public final boolean d(java.lang.Object r1, p303od.w r2) {
                r0 = this;
                char[] r1 = (char[]) r1
                int r0 = r1.length
                if (r0 != 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // p303od.l
        public final void f(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
                r1 = this;
                char[] r2 = (char[]) r2
                od.v r1 = p303od.v.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS
                od.u r4 = r4.f67407a
                boolean r1 = r4.j(r1)
                r4 = 0
                if (r1 == 0) goto L22
                int r1 = r2.length
                r3.e0()
                r3.h(r2)
                int r1 = r2.length
            L15:
                if (r4 >= r1) goto L1e
                r0 = 1
                r3.z0(r2, r4, r0)
                int r4 = r4 + 1
                goto L15
            L1e:
                r3.l()
                return
            L22:
                int r1 = r2.length
                r3.z0(r2, r4, r1)
                return
        }

        @Override // p303od.l
        public final void g(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5, p440vd.d r6) throws java.io.IOException {
                r2 = this;
                char[] r3 = (char[]) r3
                od.v r2 = p303od.v.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS
                od.u r5 = r5.f67407a
                boolean r2 = r5.j(r2)
                r5 = 0
                if (r2 == 0) goto L21
                com.fasterxml.jackson.core.k r2 = com.fasterxml.jackson.core.k.START_ARRAY
                md.a r2 = r6.d(r3, r2)
                md.a r2 = r6.e(r4, r2)
                int r0 = r3.length
            L18:
                if (r5 >= r0) goto L2f
                r1 = 1
                r4.z0(r3, r5, r1)
                int r5 = r5 + 1
                goto L18
            L21:
                com.fasterxml.jackson.core.k r2 = com.fasterxml.jackson.core.k.VALUE_STRING
                md.a r2 = r6.d(r3, r2)
                md.a r2 = r6.e(r4, r2)
                int r0 = r3.length
                r4.z0(r3, r5, r0)
            L2f:
                r6.f(r4, r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class c extends p518zd.AbstractC7060a<double[]> {
        static {
                Ad.n r0 = Ad.n.f463c
                r0.getClass()
                java.lang.Class r0 = java.lang.Double.TYPE
                Ad.n.i(r0)
                return
        }

        @Override // p303od.l
        public final boolean d(java.lang.Object r1, p303od.w r2) {
                r0 = this;
                double[] r1 = (double[]) r1
                int r0 = r1.length
                if (r0 != 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // p303od.l
        public final void f(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.io.IOException {
                r4 = this;
                double[] r5 = (double[]) r5
                int r0 = r5.length
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L19
                boolean r4 = r4.p(r7)
                if (r4 == 0) goto L19
                int r4 = r5.length
            Le:
                if (r1 >= r4) goto L18
                r2 = r5[r1]
                r6.r(r2)
                int r1 = r1 + 1
                goto Le
            L18:
                return
            L19:
                r6.h(r5)
                int r4 = r5.length
                int r7 = r5.length
                com.fasterxml.jackson.core.f.b(r7, r4)
                r6.e0()
            L24:
                if (r1 >= r4) goto L2e
                r2 = r5[r1]
                r6.r(r2)
                int r1 = r1 + 1
                goto L24
            L2e:
                r6.l()
                return
        }

        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d r1) {
                r0 = this;
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final p303od.l<?> q(p303od.c r2, java.lang.Boolean r3) {
                r1 = this;
                zd.L$c r0 = new zd.L$c
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final void r(double[] r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
                r2 = this;
                double[] r3 = (double[]) r3
                int r2 = r3.length
                r5 = 0
            L4:
                if (r5 >= r2) goto Le
                r0 = r3[r5]
                r4.r(r0)
                int r5 = r5 + 1
                goto L4
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class d extends zd.L.h<float[]> {
        static {
                Ad.n r0 = Ad.n.f463c
                r0.getClass()
                java.lang.Class r0 = java.lang.Float.TYPE
                Ad.n.i(r0)
                return
        }

        @Override // p303od.l
        public final boolean d(java.lang.Object r1, p303od.w r2) {
                r0 = this;
                float[] r1 = (float[]) r1
                int r0 = r1.length
                if (r0 != 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // p303od.l
        public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
                r3 = this;
                float[] r4 = (float[]) r4
                int r0 = r4.length
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L19
                boolean r3 = r3.p(r6)
                if (r3 == 0) goto L19
                int r3 = r4.length
            Le:
                if (r1 >= r3) goto L18
                r6 = r4[r1]
                r5.t(r6)
                int r1 = r1 + 1
                goto Le
            L18:
                return
            L19:
                r5.e0()
                r5.h(r4)
                int r3 = r4.length
            L20:
                if (r1 >= r3) goto L2a
                r6 = r4[r1]
                r5.t(r6)
                int r1 = r1 + 1
                goto L20
            L2a:
                r5.l()
                return
        }

        @Override // p518zd.AbstractC7060a
        public final p303od.l<?> q(p303od.c r2, java.lang.Boolean r3) {
                r1 = this;
                zd.L$d r0 = new zd.L$d
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final void r(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
                r1 = this;
                float[] r2 = (float[]) r2
                int r1 = r2.length
                r4 = 0
            L4:
                if (r4 >= r1) goto Le
                r0 = r2[r4]
                r3.t(r0)
                int r4 = r4 + 1
                goto L4
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class e extends p518zd.AbstractC7060a<int[]> {
        static {
                Ad.n r0 = Ad.n.f463c
                r0.getClass()
                java.lang.Class r0 = java.lang.Integer.TYPE
                Ad.n.i(r0)
                return
        }

        @Override // p303od.l
        public final boolean d(java.lang.Object r1, p303od.w r2) {
                r0 = this;
                int[] r1 = (int[]) r1
                int r0 = r1.length
                if (r0 != 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // p303od.l
        public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
                r3 = this;
                int[] r4 = (int[]) r4
                int r0 = r4.length
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L19
                boolean r3 = r3.p(r6)
                if (r3 == 0) goto L19
                int r3 = r4.length
            Le:
                if (r1 >= r3) goto L18
                r6 = r4[r1]
                r5.u(r6)
                int r1 = r1 + 1
                goto Le
            L18:
                return
            L19:
                r5.h(r4)
                int r3 = r4.length
                int r6 = r4.length
                com.fasterxml.jackson.core.f.b(r6, r3)
                r5.e0()
            L24:
                if (r1 >= r3) goto L2e
                r6 = r4[r1]
                r5.u(r6)
                int r1 = r1 + 1
                goto L24
            L2e:
                r5.l()
                return
        }

        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d r1) {
                r0 = this;
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final p303od.l<?> q(p303od.c r2, java.lang.Boolean r3) {
                r1 = this;
                zd.L$e r0 = new zd.L$e
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final void r(int[] r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
                r1 = this;
                int[] r2 = (int[]) r2
                int r1 = r2.length
                r4 = 0
            L4:
                if (r4 >= r1) goto Le
                r0 = r2[r4]
                r3.u(r0)
                int r4 = r4 + 1
                goto L4
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class f extends zd.L.h<long[]> {
        static {
                Ad.n r0 = Ad.n.f463c
                r0.getClass()
                java.lang.Class r0 = java.lang.Long.TYPE
                Ad.n.i(r0)
                return
        }

        @Override // p303od.l
        public final boolean d(java.lang.Object r1, p303od.w r2) {
                r0 = this;
                long[] r1 = (long[]) r1
                int r0 = r1.length
                if (r0 != 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // p303od.l
        public final void f(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.io.IOException {
                r4 = this;
                long[] r5 = (long[]) r5
                int r0 = r5.length
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L19
                boolean r4 = r4.p(r7)
                if (r4 == 0) goto L19
                int r4 = r5.length
            Le:
                if (r1 >= r4) goto L18
                r2 = r5[r1]
                r6.v(r2)
                int r1 = r1 + 1
                goto Le
            L18:
                return
            L19:
                r6.h(r5)
                int r4 = r5.length
                int r7 = r5.length
                com.fasterxml.jackson.core.f.b(r7, r4)
                r6.e0()
            L24:
                if (r1 >= r4) goto L2e
                r2 = r5[r1]
                r6.v(r2)
                int r1 = r1 + 1
                goto L24
            L2e:
                r6.l()
                return
        }

        @Override // p518zd.AbstractC7060a
        public final p303od.l<?> q(p303od.c r2, java.lang.Boolean r3) {
                r1 = this;
                zd.L$f r0 = new zd.L$f
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final void r(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
                r2 = this;
                long[] r3 = (long[]) r3
                int r2 = r3.length
                r5 = 0
            L4:
                if (r5 >= r2) goto Le
                r0 = r3[r5]
                r4.v(r0)
                int r5 = r5 + 1
                goto L4
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p323pd.a
    public static class g extends zd.L.h<short[]> {
        static {
                Ad.n r0 = Ad.n.f463c
                r0.getClass()
                java.lang.Class r0 = java.lang.Short.TYPE
                Ad.n.i(r0)
                return
        }

        @Override // p303od.l
        public final boolean d(java.lang.Object r1, p303od.w r2) {
                r0 = this;
                short[] r1 = (short[]) r1
                int r0 = r1.length
                if (r0 != 0) goto L7
                r0 = 1
                return r0
            L7:
                r0 = 0
                return r0
        }

        @Override // p303od.l
        public final void f(java.lang.Object r4, com.fasterxml.jackson.core.f r5, p303od.w r6) throws java.io.IOException {
                r3 = this;
                short[] r4 = (short[]) r4
                int r0 = r4.length
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L19
                boolean r3 = r3.p(r6)
                if (r3 == 0) goto L19
                int r3 = r4.length
            Le:
                if (r1 >= r3) goto L18
                short r6 = r4[r1]
                r5.u(r6)
                int r1 = r1 + 1
                goto Le
            L18:
                return
            L19:
                r5.e0()
                r5.h(r4)
                int r3 = r4.length
            L20:
                if (r1 >= r3) goto L2a
                short r6 = r4[r1]
                r5.u(r6)
                int r1 = r1 + 1
                goto L20
            L2a:
                r5.l()
                return
        }

        @Override // p518zd.AbstractC7060a
        public final p303od.l<?> q(p303od.c r2, java.lang.Boolean r3) {
                r1 = this;
                zd.L$g r0 = new zd.L$g
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p518zd.AbstractC7060a
        public final void r(java.lang.Object r2, com.fasterxml.jackson.core.f r3, p303od.w r4) throws java.io.IOException {
                r1 = this;
                short[] r2 = (short[]) r2
                int r1 = r2.length
                r4 = 0
            L4:
                if (r4 >= r1) goto Le
                short r0 = r2[r4]
                r3.u(r0)
                int r4 = r4 + 1
                goto L4
            Le:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class h<T> extends p518zd.AbstractC7060a<T> {
        @Override // p478xd.g
        public final p478xd.g<?> o(p440vd.d r1) {
                r0 = this;
                return r0
        }
    }

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            p518zd.L.f87379a = r0
            java.lang.Class<boolean[]> r1 = boolean[].class
            java.lang.String r1 = r1.getName()
            zd.L$a r2 = new zd.L$a
            java.lang.Class<boolean[]> r3 = boolean[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            java.lang.Class<byte[]> r1 = byte[].class
            java.lang.String r1 = r1.getName()
            zd.f r2 = new zd.f
            java.lang.Class<byte[]> r3 = byte[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            java.lang.Class<char[]> r1 = char[].class
            java.lang.String r1 = r1.getName()
            zd.L$b r2 = new zd.L$b
            java.lang.Class<char[]> r3 = char[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            java.lang.Class<short[]> r1 = short[].class
            java.lang.String r1 = r1.getName()
            zd.L$g r2 = new zd.L$g
            java.lang.Class<short[]> r3 = short[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            java.lang.Class<int[]> r1 = int[].class
            java.lang.String r1 = r1.getName()
            zd.L$e r2 = new zd.L$e
            java.lang.Class<int[]> r3 = int[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            java.lang.Class<long[]> r1 = long[].class
            java.lang.String r1 = r1.getName()
            zd.L$f r2 = new zd.L$f
            java.lang.Class<long[]> r3 = long[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            java.lang.Class<float[]> r1 = float[].class
            java.lang.String r1 = r1.getName()
            zd.L$d r2 = new zd.L$d
            java.lang.Class<float[]> r3 = float[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            java.lang.Class<double[]> r1 = double[].class
            java.lang.String r1 = r1.getName()
            zd.L$c r2 = new zd.L$c
            java.lang.Class<double[]> r3 = double[].class
            r2.<init>(r3)
            r0.put(r1, r2)
            return
    }
}
