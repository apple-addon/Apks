package p509z3;

/* JADX INFO: renamed from: z3.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7052o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p509z3.C7052o f86807e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.String f86808f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.lang.String f86809g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f86810h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f86811i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f86815d;

    /* JADX INFO: renamed from: z3.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f86816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f86817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f86818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f86819d;

        public a(int r1) {
                r0 = this;
                r0.<init>()
                r0.f86816a = r1
                return
        }

        public final p509z3.C7052o a() {
                r2 = this;
                int r0 = r2.f86817b
                int r1 = r2.f86818c
                if (r0 > r1) goto L8
                r0 = 1
                goto L9
            L8:
                r0 = 0
            L9:
                F3.m.n(r0)
                z3.o r0 = new z3.o
                r0.<init>(r2)
                return r0
        }
    }

    static {
            z3.o$a r0 = new z3.o$a
            r1 = 0
            r0.<init>(r1)
            z3.o r0 = r0.a()
            p509z3.C7052o.f86807e = r0
            int r0 = C3.d0.f1720a
            r0 = 36
            java.lang.String r1 = java.lang.Integer.toString(r1, r0)
            p509z3.C7052o.f86808f = r1
            r1 = 1
            java.lang.String r1 = java.lang.Integer.toString(r1, r0)
            p509z3.C7052o.f86809g = r1
            r1 = 2
            java.lang.String r1 = java.lang.Integer.toString(r1, r0)
            p509z3.C7052o.f86810h = r1
            r1 = 3
            java.lang.String r0 = java.lang.Integer.toString(r1, r0)
            p509z3.C7052o.f86811i = r0
            return
    }

    public C7052o(p509z3.C7052o.a r2) {
            r1 = this;
            r1.<init>()
            int r0 = r2.f86816a
            r1.f86812a = r0
            int r0 = r2.f86817b
            r1.f86813b = r0
            int r0 = r2.f86818c
            r1.f86814c = r0
            java.lang.String r2 = r2.f86819d
            r1.f86815d = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p509z3.C7052o
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z3.o r5 = (p509z3.C7052o) r5
            int r1 = r5.f86812a
            int r3 = r4.f86812a
            if (r3 != r1) goto L29
            int r1 = r4.f86813b
            int r3 = r5.f86813b
            if (r1 != r3) goto L29
            int r1 = r4.f86814c
            int r3 = r5.f86814c
            if (r1 != r3) goto L29
            java.lang.String r4 = r4.f86815d
            java.lang.String r5 = r5.f86815d
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L29
            return r0
        L29:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.f86812a
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86813b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86814c
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.String r2 = r2.f86815d
            if (r2 != 0) goto L17
            r2 = 0
            goto L1b
        L17:
            int r2 = r2.hashCode()
        L1b:
            int r0 = r0 + r2
            return r0
    }
}
