package jk;

/* JADX INFO: renamed from: jk.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5165d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final jk.C5165d f61359n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final jk.C5165d f61360o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f61362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f61364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f61365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f61366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f61367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f61368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f61369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f61370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f61371k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.String f61372m;

    /* JADX INFO: renamed from: jk.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f61373a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f61374b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f61375c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f61376d;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f61375c = r0
                return
        }

        public final jk.C5165d a() {
                r14 = this;
                jk.d r0 = new jk.d
                boolean r1 = r14.f61373a
                boolean r2 = r14.f61374b
                int r8 = r14.f61375c
                boolean r10 = r14.f61376d
                r11 = 0
                r12 = 0
                r3 = -1
                r4 = -1
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = -1
                r13 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r0
        }
    }

    /* JADX INFO: renamed from: jk.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static jk.C5165d a(jk.t r26) {
                r0 = r26
                java.lang.String r1 = "headers"
                kotlin.jvm.internal.l.g(r0, r1)
                int r1 = r0.size()
                r4 = 1
                r7 = r4
                r6 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = -1
                r12 = -1
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = -1
                r17 = -1
                r18 = 0
                r19 = 0
                r20 = 0
            L20:
                if (r6 >= r1) goto L1d7
                java.lang.String r2 = r0.e(r6)
                java.lang.String r5 = r0.q(r6)
                java.lang.String r3 = "Cache-Control"
                boolean r3 = Gj.w.y(r2, r3, r4)
                if (r3 == 0) goto L38
                if (r8 == 0) goto L36
            L34:
                r7 = 0
                goto L41
            L36:
                r8 = r5
                goto L41
            L38:
                java.lang.String r3 = "Pragma"
                boolean r2 = Gj.w.y(r2, r3, r4)
                if (r2 == 0) goto L1c8
                goto L34
            L41:
                r2 = 0
            L42:
                int r3 = r5.length()
                if (r2 >= r3) goto L1c8
                int r3 = r5.length()
                r22 = r4
                r4 = r2
            L4f:
                if (r4 >= r3) goto L67
                char r0 = r5.charAt(r4)
                r23 = r1
                java.lang.String r1 = "=,;"
                boolean r0 = Gj.A.G(r1, r0)
                if (r0 == 0) goto L60
                goto L6d
            L60:
                int r4 = r4 + 1
                r0 = r26
                r1 = r23
                goto L4f
            L67:
                r23 = r1
                int r4 = r5.length()
            L6d:
                java.lang.String r0 = r5.substring(r2, r4)
                java.lang.String r1 = "this as java.lang.String…ing(startIndex, endIndex)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.CharSequence r0 = Gj.A.k0(r0)
                java.lang.String r0 = r0.toString()
                int r2 = r5.length()
                if (r4 == r2) goto L10c
                char r2 = r5.charAt(r4)
                r3 = 44
                if (r2 == r3) goto L10c
                char r2 = r5.charAt(r4)
                r3 = 59
                if (r2 != r3) goto L96
                goto L10c
            L96:
                int r4 = r4 + 1
                byte[] r2 = kk.b.f62957a
                int r2 = r5.length()
            L9e:
                if (r4 >= r2) goto Lb4
                char r3 = r5.charAt(r4)
                r24 = r2
                r2 = 32
                if (r3 == r2) goto Laf
                r2 = 9
                if (r3 == r2) goto Laf
                goto Lb8
            Laf:
                int r4 = r4 + 1
                r2 = r24
                goto L9e
            Lb4:
                int r4 = r5.length()
            Lb8:
                int r2 = r5.length()
                if (r4 >= r2) goto Ld7
                char r2 = r5.charAt(r4)
                r3 = 34
                if (r2 != r3) goto Ld7
                int r4 = r4 + 1
                r2 = 4
                int r2 = Gj.A.N(r5, r3, r4, r2)
                java.lang.String r3 = r5.substring(r4, r2)
                kotlin.jvm.internal.l.f(r3, r1)
                int r2 = r2 + 1
                goto L110
            Ld7:
                int r2 = r5.length()
                r3 = r4
            Ldc:
                if (r3 >= r2) goto Lf6
                r24 = r2
                char r2 = r5.charAt(r3)
                r25 = r3
                java.lang.String r3 = ",;"
                boolean r2 = Gj.A.G(r3, r2)
                if (r2 == 0) goto Lf1
                r3 = r25
                goto Lfa
            Lf1:
                int r3 = r25 + 1
                r2 = r24
                goto Ldc
            Lf6:
                int r3 = r5.length()
            Lfa:
                java.lang.String r2 = r5.substring(r4, r3)
                kotlin.jvm.internal.l.f(r2, r1)
                java.lang.CharSequence r1 = Gj.A.k0(r2)
                java.lang.String r1 = r1.toString()
                r2 = r3
                r3 = r1
                goto L110
            L10c:
                int r4 = r4 + 1
                r2 = r4
                r3 = 0
            L110:
                java.lang.String r1 = "no-cache"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L121
                r0 = r26
                r4 = r22
                r9 = r4
            L11d:
                r1 = r23
                goto L42
            L121:
                java.lang.String r1 = "no-store"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L12f
                r0 = r26
                r4 = r22
                r10 = r4
                goto L11d
            L12f:
                java.lang.String r1 = "max-age"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L141
                r1 = -1
                int r11 = kk.b.y(r1, r3)
            L13c:
                r0 = r26
                r4 = r22
                goto L11d
            L141:
                r1 = -1
                java.lang.String r4 = "s-maxage"
                boolean r4 = r4.equalsIgnoreCase(r0)
                if (r4 == 0) goto L14f
                int r12 = kk.b.y(r1, r3)
                goto L13c
            L14f:
                java.lang.String r1 = "private"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L15d
                r0 = r26
                r4 = r22
                r13 = r4
                goto L11d
            L15d:
                java.lang.String r1 = "public"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L16b
                r0 = r26
                r4 = r22
                r14 = r4
                goto L11d
            L16b:
                java.lang.String r1 = "must-revalidate"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L179
                r0 = r26
                r4 = r22
                r15 = r4
                goto L11d
            L179:
                java.lang.String r1 = "max-stale"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L189
                r0 = 2147483647(0x7fffffff, float:NaN)
                int r16 = kk.b.y(r0, r3)
                goto L13c
            L189:
                java.lang.String r1 = "min-fresh"
                boolean r1 = r1.equalsIgnoreCase(r0)
                if (r1 == 0) goto L197
                r1 = -1
                int r17 = kk.b.y(r1, r3)
                goto L13c
            L197:
                r1 = -1
                java.lang.String r3 = "only-if-cached"
                boolean r3 = r3.equalsIgnoreCase(r0)
                if (r3 == 0) goto L1a8
                r0 = r26
                r4 = r22
                r18 = r4
                goto L11d
            L1a8:
                java.lang.String r3 = "no-transform"
                boolean r3 = r3.equalsIgnoreCase(r0)
                if (r3 == 0) goto L1b8
                r0 = r26
                r4 = r22
                r19 = r4
                goto L11d
            L1b8:
                java.lang.String r3 = "immutable"
                boolean r0 = r3.equalsIgnoreCase(r0)
                if (r0 == 0) goto L13c
                r0 = r26
                r4 = r22
                r20 = r4
                goto L11d
            L1c8:
                r23 = r1
                r22 = r4
                r1 = -1
                int r6 = r6 + 1
                r0 = r26
                r4 = r22
                r1 = r23
                goto L20
            L1d7:
                if (r7 != 0) goto L1dc
                r21 = 0
                goto L1de
            L1dc:
                r21 = r8
            L1de:
                jk.d r8 = new jk.d
                r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                return r8
        }
    }

    static {
            jk.d$a r0 = new jk.d$a
            r0.<init>()
            r1 = 1
            r0.f61373a = r1
            jk.d r0 = r0.a()
            jk.C5165d.f61359n = r0
            jk.d$a r0 = new jk.d$a
            r0.<init>()
            r0.f61376d = r1
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.SECONDS
            java.lang.String r2 = "timeUnit"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = 2147483647(0x7fffffff, float:NaN)
            long r3 = (long) r2
            long r3 = r1.toSeconds(r3)
            r5 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L2c
            goto L2d
        L2c:
            int r2 = (int) r3
        L2d:
            r0.f61375c = r2
            jk.d r0 = r0.a()
            jk.C5165d.f61360o = r0
            return
    }

    public C5165d(boolean r1, boolean r2, int r3, int r4, boolean r5, boolean r6, boolean r7, int r8, int r9, boolean r10, boolean r11, boolean r12, java.lang.String r13) {
            r0 = this;
            r0.<init>()
            r0.f61361a = r1
            r0.f61362b = r2
            r0.f61363c = r3
            r0.f61364d = r4
            r0.f61365e = r5
            r0.f61366f = r6
            r0.f61367g = r7
            r0.f61368h = r8
            r0.f61369i = r9
            r0.f61370j = r10
            r0.f61371k = r11
            r0.l = r12
            r0.f61372m = r13
            return
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.f61372m
            if (r0 != 0) goto Lb1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            boolean r1 = r5.f61361a
            if (r1 == 0) goto L12
            java.lang.String r1 = "no-cache, "
            r0.append(r1)
        L12:
            boolean r1 = r5.f61362b
            if (r1 == 0) goto L1b
            java.lang.String r1 = "no-store, "
            r0.append(r1)
        L1b:
            int r1 = r5.f61363c
            java.lang.String r2 = ", "
            r3 = -1
            if (r1 == r3) goto L2d
            java.lang.String r4 = "max-age="
            r0.append(r4)
            r0.append(r1)
            r0.append(r2)
        L2d:
            int r1 = r5.f61364d
            if (r1 == r3) goto L3c
            java.lang.String r4 = "s-maxage="
            r0.append(r4)
            r0.append(r1)
            r0.append(r2)
        L3c:
            boolean r1 = r5.f61365e
            if (r1 == 0) goto L45
            java.lang.String r1 = "private, "
            r0.append(r1)
        L45:
            boolean r1 = r5.f61366f
            if (r1 == 0) goto L4e
            java.lang.String r1 = "public, "
            r0.append(r1)
        L4e:
            boolean r1 = r5.f61367g
            if (r1 == 0) goto L57
            java.lang.String r1 = "must-revalidate, "
            r0.append(r1)
        L57:
            int r1 = r5.f61368h
            if (r1 == r3) goto L66
            java.lang.String r4 = "max-stale="
            r0.append(r4)
            r0.append(r1)
            r0.append(r2)
        L66:
            int r1 = r5.f61369i
            if (r1 == r3) goto L75
            java.lang.String r3 = "min-fresh="
            r0.append(r3)
            r0.append(r1)
            r0.append(r2)
        L75:
            boolean r1 = r5.f61370j
            if (r1 == 0) goto L7e
            java.lang.String r1 = "only-if-cached, "
            r0.append(r1)
        L7e:
            boolean r1 = r5.f61371k
            if (r1 == 0) goto L87
            java.lang.String r1 = "no-transform, "
            r0.append(r1)
        L87:
            boolean r1 = r5.l
            if (r1 == 0) goto L90
            java.lang.String r1 = "immutable, "
            r0.append(r1)
        L90:
            int r1 = r0.length()
            if (r1 != 0) goto L99
            java.lang.String r5 = ""
            return r5
        L99:
            int r1 = r0.length()
            int r1 = r1 + (-2)
            int r2 = r0.length()
            r0.delete(r1, r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "StringBuilder().apply(builderAction).toString()"
            kotlin.jvm.internal.l.f(r0, r1)
            r5.f61372m = r0
        Lb1:
            return r0
    }
}
