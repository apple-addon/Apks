package p478xd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.u f83815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p422ud.n f83816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p303od.a f83817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f83818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hd.p.b f83819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f83820f;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f83821a = null;

        static {
                hd.p$a[] r0 = hd.p.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                xd.j.a.f83821a = r0
                hd.p$a r1 = hd.p.a.NON_DEFAULT     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = xd.j.a.f83821a     // Catch: java.lang.NoSuchFieldError -> L1d
                hd.p$a r1 = hd.p.a.NON_ABSENT     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = xd.j.a.f83821a     // Catch: java.lang.NoSuchFieldError -> L28
                hd.p$a r1 = hd.p.a.NON_EMPTY     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = xd.j.a.f83821a     // Catch: java.lang.NoSuchFieldError -> L33
                hd.p$a r1 = hd.p.a.CUSTOM     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = xd.j.a.f83821a     // Catch: java.lang.NoSuchFieldError -> L3e
                hd.p$a r1 = hd.p.a.NON_NULL     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = xd.j.a.f83821a     // Catch: java.lang.NoSuchFieldError -> L49
                hd.p$a r1 = hd.p.a.ALWAYS     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                return
        }
    }

    public j(p303od.u r4, p422ud.n r5) {
            r3 = this;
            r3.<init>()
            r3.f83815a = r4
            r3.f83816b = r5
            hd.p$b r0 = hd.p.b.f59216e
            od.a r1 = r5.f76801d
            if (r1 == 0) goto L1d
            ud.a r2 = r5.f76802e
            hd.p$b r1 = r1.y(r2)
            if (r1 == 0) goto L1d
            if (r0 != 0) goto L18
            goto L1e
        L18:
            hd.p$b r1 = r0.a(r1)
            goto L1e
        L1d:
            r1 = r0
        L1e:
            od.g r5 = r5.f67365a
            java.lang.Class<?> r5 = r5.f67370b
            qd.c r5 = r4.h(r5)
            r5.getClass()
            if (r1 != 0) goto L2c
            goto L30
        L2c:
            hd.p$b r0 = r1.a(r0)
        L30:
            qd.d r5 = r4.f74290h
            hd.p$b r5 = r5.f74276a
            if (r5 != 0) goto L38
            r5 = r0
            goto L3c
        L38:
            hd.p$b r5 = r5.a(r0)
        L3c:
            r3.f83819e = r5
            hd.p$a r5 = r0.f59217a
            hd.p$a r0 = hd.p.a.NON_DEFAULT
            if (r5 != r0) goto L46
            r5 = 1
            goto L47
        L46:
            r5 = 0
        L47:
            r3.f83820f = r5
            od.a r4 = r4.c()
            r3.f83817c = r4
            return
    }

    public final p303od.g a(p422ud.g r4, boolean r5, p303od.g r6) throws p303od.i {
            r3 = this;
            od.a r0 = r3.f83817c
            od.u r3 = r3.f83815a
            od.g r3 = r0.a0(r3, r4, r6)
            r1 = 1
            if (r3 == r6) goto L4f
            java.lang.Class<?> r5 = r3.f67370b
            java.lang.Class<?> r6 = r6.f67370b
            boolean r2 = r5.isAssignableFrom(r6)
            if (r2 == 0) goto L16
            goto L1c
        L16:
            boolean r2 = r6.isAssignableFrom(r5)
            if (r2 == 0) goto L1f
        L1c:
            r6 = r3
            r5 = r1
            goto L4f
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Illegal concrete-type annotation for method '"
            r0.<init>(r1)
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = "': class "
            r0.append(r4)
            java.lang.String r4 = r5.getName()
            r0.append(r4)
            java.lang.String r4 = " not a super-type of (declared) class "
            r0.append(r4)
            java.lang.String r4 = r6.getName()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
        L4f:
            pd.e$b r3 = r0.H(r4)
            if (r3 == 0) goto L60
            pd.e$b r4 = pd.e.b.DEFAULT_TYPING
            if (r3 == r4) goto L60
            pd.e$b r4 = pd.e.b.STATIC
            if (r3 != r4) goto L5e
            goto L5f
        L5e:
            r1 = 0
        L5f:
            r5 = r1
        L60:
            if (r5 == 0) goto L67
            od.g r3 = r6.E1()
            return r3
        L67:
            r3 = 0
            return r3
    }
}
