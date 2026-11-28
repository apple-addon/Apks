package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f14649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f14652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f14653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f14655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f14657i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f14658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f14661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f14662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14663f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14664g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14665h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14666i;

        public final O4.L a() {
                r10 = this;
                O4.L r0 = new O4.L
                boolean r1 = r10.f14658a
                boolean r2 = r10.f14659b
                int r3 = r10.f14660c
                boolean r4 = r10.f14661d
                boolean r5 = r10.f14662e
                int r6 = r10.f14663f
                int r7 = r10.f14664g
                int r8 = r10.f14665h
                int r9 = r10.f14666i
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }
    }

    public L() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public L(boolean r1, boolean r2, int r3, boolean r4, boolean r5, int r6, int r7, int r8, int r9) {
            r0 = this;
            r0.<init>()
            r0.f14649a = r1
            r0.f14650b = r2
            r0.f14651c = r3
            r0.f14652d = r4
            r0.f14653e = r5
            r0.f14654f = r6
            r0.f14655g = r7
            r0.f14656h = r8
            r0.f14657i = r9
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L42
        L3:
            if (r3 == 0) goto L44
            boolean r0 = r3 instanceof O4.L
            if (r0 != 0) goto La
            goto L44
        La:
            O4.L r3 = (O4.L) r3
            boolean r0 = r3.f14649a
            boolean r1 = r2.f14649a
            if (r1 != r0) goto L44
            boolean r0 = r2.f14650b
            boolean r1 = r3.f14650b
            if (r0 != r1) goto L44
            int r0 = r2.f14651c
            int r1 = r3.f14651c
            if (r0 != r1) goto L44
            boolean r0 = r2.f14652d
            boolean r1 = r3.f14652d
            if (r0 != r1) goto L44
            boolean r0 = r2.f14653e
            boolean r1 = r3.f14653e
            if (r0 != r1) goto L44
            int r0 = r2.f14654f
            int r1 = r3.f14654f
            if (r0 != r1) goto L44
            int r0 = r2.f14655g
            int r1 = r3.f14655g
            if (r0 != r1) goto L44
            int r0 = r2.f14656h
            int r1 = r3.f14656h
            if (r0 != r1) goto L44
            int r2 = r2.f14657i
            int r3 = r3.f14657i
            if (r2 != r3) goto L44
        L42:
            r2 = 1
            return r2
        L44:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.f14649a
            int r0 = r0 * 31
            boolean r1 = r2.f14650b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f14651c
            int r0 = r0 + r1
            r1 = 923521(0xe1781, float:1.294129E-39)
            int r0 = r0 * r1
            boolean r1 = r2.f14652d
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.f14653e
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f14654f
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f14655g
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f14656h
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r2 = r2.f14657i
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<O4.L> r1 = O4.L.class
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            java.lang.String r1 = "("
            r0.append(r1)
            boolean r1 = r5.f14649a
            if (r1 == 0) goto L1c
            java.lang.String r1 = "launchSingleTop "
            r0.append(r1)
        L1c:
            boolean r1 = r5.f14650b
            if (r1 == 0) goto L25
            java.lang.String r1 = "restoreState "
            r0.append(r1)
        L25:
            r1 = -1
            int r2 = r5.f14657i
            int r3 = r5.f14656h
            int r4 = r5.f14655g
            int r5 = r5.f14654f
            if (r5 != r1) goto L36
            if (r4 != r1) goto L36
            if (r3 != r1) goto L36
            if (r2 == r1) goto L6b
        L36:
            java.lang.String r1 = "anim(enterAnim=0x"
            r0.append(r1)
            java.lang.String r5 = java.lang.Integer.toHexString(r5)
            r0.append(r5)
            java.lang.String r5 = " exitAnim=0x"
            r0.append(r5)
            java.lang.String r5 = java.lang.Integer.toHexString(r4)
            r0.append(r5)
            java.lang.String r5 = " popEnterAnim=0x"
            r0.append(r5)
            java.lang.String r5 = java.lang.Integer.toHexString(r3)
            r0.append(r5)
            java.lang.String r5 = " popExitAnim=0x"
            r0.append(r5)
            java.lang.String r5 = java.lang.Integer.toHexString(r2)
            r0.append(r5)
            java.lang.String r5 = ")"
            r0.append(r5)
        L6b:
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }
}
