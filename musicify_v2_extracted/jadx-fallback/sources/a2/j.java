package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a2.d {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28741a = null;

        static {
                Z1.f$a[] r0 = Z1.f.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a2.j.a.f28741a = r0
                Z1.f$a r1 = Z1.f.a.SPREAD     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = a2.j.a.f28741a     // Catch: java.lang.NoSuchFieldError -> L1d
                Z1.f$a r1 = Z1.f.a.SPREAD_INSIDE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = a2.j.a.f28741a     // Catch: java.lang.NoSuchFieldError -> L28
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
            r2.h()
            goto L6
        L1a:
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L20:
            boolean r4 = r0.hasNext()
            r5 = 0
            if (r4 == 0) goto Lee
            java.lang.Object r4 = r0.next()
            Z1.a r6 = r3.b(r4)
            if (r2 != 0) goto L7f
            java.lang.Object r2 = r10.f27526R
            if (r2 == 0) goto L44
            r6.p(r2)
            int r2 = r10.f27557n
            Z1.a r2 = r6.k(r2)
            int r5 = r10.f27563t
            r2.m(r5)
            goto L7e
        L44:
            java.lang.Object r2 = r10.f27527S
            if (r2 == 0) goto L5a
            Z1.f$b r5 = Z1.f.b.TOP_TO_BOTTOM
            r6.f27542d0 = r5
            r6.f27527S = r2
            int r2 = r10.f27557n
            Z1.a r2 = r6.k(r2)
            int r5 = r10.f27563t
            r2.m(r5)
            goto L7e
        L5a:
            java.lang.Object r2 = r6.f27535a
            java.lang.String r2 = r2.toString()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.p(r5)
            float r5 = r10.w(r2)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            Z1.a r5 = r6.l(r5)
            float r2 = r10.v(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r5.n(r2)
        L7e:
            r2 = r6
        L7f:
            if (r1 == 0) goto Lcb
            java.lang.Object r5 = r1.f27535a
            java.lang.String r5 = r5.toString()
            java.lang.Object r7 = r6.f27535a
            java.lang.String r7 = r7.toString()
            java.lang.Object r8 = r6.f27535a
            Z1.f$b r9 = Z1.f.b.BOTTOM_TO_TOP
            r1.f27542d0 = r9
            r1.f27529U = r8
            float r8 = r10.u(r5)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            Z1.a r8 = r1.l(r8)
            float r5 = r10.t(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r8.n(r5)
            java.lang.Object r1 = r1.f27535a
            Z1.f$b r5 = Z1.f.b.TOP_TO_BOTTOM
            r6.f27542d0 = r5
            r6.f27527S = r1
            float r1 = r10.w(r7)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            Z1.a r1 = r6.l(r1)
            float r5 = r10.v(r7)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r1.n(r5)
        Lcb:
            java.lang.String r1 = r4.toString()
            java.util.HashMap<java.lang.String, java.lang.Float> r4 = r10.f28687o0
            boolean r5 = r4.containsKey(r1)
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r5 == 0) goto Le4
            java.lang.Object r1 = r4.get(r1)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto Le5
        Le4:
            r1 = r7
        Le5:
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 == 0) goto Leb
            r6.f27547g = r1
        Leb:
            r1 = r6
            goto L20
        Lee:
            if (r1 == 0) goto L13d
            java.lang.Object r0 = r10.f27529U
            if (r0 == 0) goto L106
            Z1.f$b r3 = Z1.f.b.BOTTOM_TO_TOP
            r1.f27542d0 = r3
            r1.f27529U = r0
            int r0 = r10.f27558o
            Z1.a r0 = r1.k(r0)
            int r1 = r10.f27564u
            r0.m(r1)
            goto L13d
        L106:
            java.lang.Object r0 = r10.f27530V
            if (r0 == 0) goto L119
            r1.e(r0)
            int r0 = r10.f27558o
            Z1.a r0 = r1.k(r0)
            int r1 = r10.f27564u
            r0.m(r1)
            goto L13d
        L119:
            java.lang.Object r0 = r1.f27535a
            java.lang.String r0 = r0.toString()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            r1.e(r3)
            float r3 = r10.u(r0)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            Z1.a r1 = r1.l(r3)
            float r0 = r10.t(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1.n(r0)
        L13d:
            if (r2 != 0) goto L140
            goto L15d
        L140:
            float r0 = r10.f28686n0
            r1 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 == 0) goto L14a
            r2.f27551i = r0
        L14a:
            int[] r0 = a2.j.a.f28741a
            Z1.f$a r10 = r10.f28692t0
            int r10 = r10.ordinal()
            r10 = r0[r10]
            r0 = 1
            if (r10 == r0) goto L164
            r1 = 2
            if (r10 == r1) goto L161
            r0 = 3
            if (r10 == r0) goto L15e
        L15d:
            return
        L15e:
            r2.f27543e = r1
            return
        L161:
            r2.f27543e = r0
            return
        L164:
            r2.f27543e = r5
            return
    }
}
