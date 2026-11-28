package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends a2.d {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28740a = null;

        static {
                Z1.f$a[] r0 = Z1.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a2.i.a.f28740a = r0
                Z1.f$a r1 = Z1.f.a.SPREAD     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = a2.i.a.f28740a     // Catch: java.lang.NoSuchFieldError -> L1d
                Z1.f$a r1 = Z1.f.a.SPREAD_INSIDE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = a2.i.a.f28740a     // Catch: java.lang.NoSuchFieldError -> L28
                Z1.f$a r1 = Z1.f.a.PACKED     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    @Override // Z1.d, Z1.a, Z1.e
    public final void apply() {
            r10 = this;
            java.util.ArrayList<java.lang.Object> r0 = r10.f27594m0
            java.util.Iterator r1 = r0.iterator()
        L6:
            boolean r2 = r1.hasNext()
            Z1.f r3 = r10.f27592k0
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r1.next()
            Z1.a r2 = r3.b(r2)
            r2.g()
            goto L6
        L1a:
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L20:
            boolean r4 = r0.hasNext()
            r5 = 0
            if (r4 == 0) goto L117
            java.lang.Object r4 = r0.next()
            Z1.a r6 = r3.b(r4)
            if (r2 != 0) goto La8
            java.lang.Object r2 = r10.f27522N
            if (r2 == 0) goto L44
            r6.o(r2)
            int r2 = r10.l
            Z1.a r2 = r6.k(r2)
            int r5 = r10.f27561r
            r2.m(r5)
            goto La7
        L44:
            java.lang.Object r2 = r10.f27523O
            if (r2 == 0) goto L5a
            Z1.f$b r5 = Z1.f.b.START_TO_END
            r6.f27542d0 = r5
            r6.f27523O = r2
            int r2 = r10.l
            Z1.a r2 = r6.k(r2)
            int r5 = r10.f27561r
            r2.m(r5)
            goto La7
        L5a:
            java.lang.Object r2 = r10.f27518J
            if (r2 == 0) goto L6d
            r6.o(r2)
            int r2 = r10.f27553j
            Z1.a r2 = r6.k(r2)
            int r5 = r10.f27559p
            r2.m(r5)
            goto La7
        L6d:
            java.lang.Object r2 = r10.f27519K
            if (r2 == 0) goto L83
            Z1.f$b r5 = Z1.f.b.START_TO_END
            r6.f27542d0 = r5
            r6.f27523O = r2
            int r2 = r10.f27553j
            Z1.a r2 = r6.k(r2)
            int r5 = r10.f27559p
            r2.m(r5)
            goto La7
        L83:
            java.lang.Object r2 = r6.f27535a
            java.lang.String r2 = r2.toString()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.o(r5)
            float r5 = r10.w(r2)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            Z1.a r5 = r6.l(r5)
            float r2 = r10.v(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r5.n(r2)
        La7:
            r2 = r6
        La8:
            if (r1 == 0) goto Lf4
            java.lang.Object r5 = r1.f27535a
            java.lang.String r5 = r5.toString()
            java.lang.Object r7 = r6.f27535a
            java.lang.String r7 = r7.toString()
            java.lang.Object r8 = r6.f27535a
            Z1.f$b r9 = Z1.f.b.END_TO_START
            r1.f27542d0 = r9
            r1.f27524P = r8
            float r8 = r10.u(r5)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            Z1.a r8 = r1.l(r8)
            float r5 = r10.t(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r8.n(r5)
            java.lang.Object r1 = r1.f27535a
            Z1.f$b r5 = Z1.f.b.START_TO_END
            r6.f27542d0 = r5
            r6.f27523O = r1
            float r1 = r10.w(r7)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            Z1.a r1 = r6.l(r1)
            float r5 = r10.v(r7)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r1.n(r5)
        Lf4:
            java.lang.String r1 = r4.toString()
            java.util.HashMap<java.lang.String, java.lang.Float> r4 = r10.f28687o0
            boolean r5 = r4.containsKey(r1)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r5 == 0) goto L10d
            java.lang.Object r1 = r4.get(r1)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L10e
        L10d:
            r1 = r7
        L10e:
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 == 0) goto L114
            r6.f27545f = r1
        L114:
            r1 = r6
            goto L20
        L117:
            if (r1 == 0) goto L18f
            java.lang.Object r0 = r10.f27524P
            if (r0 == 0) goto L12f
            Z1.f$b r3 = Z1.f.b.END_TO_START
            r1.f27542d0 = r3
            r1.f27524P = r0
            int r0 = r10.f27556m
            Z1.a r0 = r1.k(r0)
            int r1 = r10.f27562s
            r0.m(r1)
            goto L18f
        L12f:
            java.lang.Object r0 = r10.f27525Q
            if (r0 == 0) goto L142
            r1.i(r0)
            int r0 = r10.f27556m
            Z1.a r0 = r1.k(r0)
            int r1 = r10.f27562s
            r0.m(r1)
            goto L18f
        L142:
            java.lang.Object r0 = r10.f27520L
            if (r0 == 0) goto L158
            Z1.f$b r3 = Z1.f.b.END_TO_START
            r1.f27542d0 = r3
            r1.f27524P = r0
            int r0 = r10.f27555k
            Z1.a r0 = r1.k(r0)
            int r1 = r10.f27560q
            r0.m(r1)
            goto L18f
        L158:
            java.lang.Object r0 = r10.f27521M
            if (r0 == 0) goto L16b
            r1.i(r0)
            int r0 = r10.f27555k
            Z1.a r0 = r1.k(r0)
            int r1 = r10.f27560q
            r0.m(r1)
            goto L18f
        L16b:
            java.lang.Object r0 = r1.f27535a
            java.lang.String r0 = r0.toString()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r1.i(r3)
            float r3 = r10.u(r0)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            Z1.a r1 = r1.l(r3)
            float r0 = r10.t(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1.n(r0)
        L18f:
            if (r2 != 0) goto L192
            goto L1af
        L192:
            float r0 = r10.f28686n0
            r1 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 == 0) goto L19c
            r2.f27549h = r0
        L19c:
            int[] r0 = a2.i.a.f28740a
            Z1.f$a r10 = r10.f28692t0
            int r10 = r10.ordinal()
            r10 = r0[r10]
            r0 = 1
            if (r10 == r0) goto L1b6
            r1 = 2
            if (r10 == r1) goto L1b3
            r0 = 3
            if (r10 == r0) goto L1b0
        L1af:
            return
        L1b0:
            r2.f27541d = r1
            return
        L1b3:
            r2.f27541d = r0
            return
        L1b6:
            r2.f27541d = r5
            return
    }
}
