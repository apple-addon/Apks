package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f78663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f78664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f78666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f78667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f78668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f78669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f78670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f78671i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f78672j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f78673k;
    public final long l;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78674a = null;

        static {
                y1.a[] r0 = p487y1.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                y1.a r1 = p487y1.a.On     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                y1.a r1 = p487y1.a.Indeterminate     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                y1.a r1 = p487y1.a.Off     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                w0.V.a.f78674a = r0
                return
        }
    }

    public V(long r1, long r3, long r5, long r7, long r9, long r11, long r13, long r15, long r17, long r19, long r21, long r23) {
            r0 = this;
            r0.<init>()
            r0.f78663a = r1
            r0.f78664b = r3
            r0.f78665c = r5
            r0.f78666d = r7
            r0.f78667e = r9
            r0.f78668f = r11
            r0.f78669g = r13
            r1 = r15
            r0.f78670h = r1
            r1 = r17
            r0.f78671i = r1
            r1 = r19
            r0.f78672j = r1
            r1 = r21
            r0.f78673k = r1
            r1 = r23
            r0.l = r1
            return
    }

    public static I.E a(p487y1.a r1, p506z0.InterfaceC6988n r2) {
            y1.a r0 = p487y1.a.Off
            if (r1 != r0) goto L14
            r1 = 1539262271(0x5bbf473f, float:1.0768011E17)
            r2.P(r1)
            y0.A r1 = p486y0.A.FastEffects
            I.E r1 = p446w0.U2.b(r1, r2)
            r2.J()
            return r1
        L14:
            r1 = 1539355581(0x5bc0b3bd, float:1.0848164E17)
            r2.P(r1)
            y0.A r1 = p486y0.A.DefaultEffects
            I.E r1 = p446w0.U2.b(r1, r2)
            r2.J()
            return r1
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L94
            boolean r2 = r7 instanceof p446w0.V
            if (r2 != 0) goto Ld
            goto L94
        Ld:
            w0.V r7 = (p446w0.V) r7
            long r2 = r7.f78663a
            long r4 = r6.f78663a
            boolean r2 = V0.C2558y.c(r4, r2)
            if (r2 != 0) goto L1a
            return r1
        L1a:
            long r2 = r6.f78664b
            long r4 = r7.f78664b
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L25
            return r1
        L25:
            long r2 = r6.f78665c
            long r4 = r7.f78665c
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L30
            return r1
        L30:
            long r2 = r6.f78666d
            long r4 = r7.f78666d
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L3b
            return r1
        L3b:
            long r2 = r6.f78667e
            long r4 = r7.f78667e
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L46
            return r1
        L46:
            long r2 = r6.f78668f
            long r4 = r7.f78668f
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L51
            return r1
        L51:
            long r2 = r6.f78669g
            long r4 = r7.f78669g
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            long r2 = r6.f78670h
            long r4 = r7.f78670h
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L67
            return r1
        L67:
            long r2 = r6.f78671i
            long r4 = r7.f78671i
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L72
            return r1
        L72:
            long r2 = r6.f78672j
            long r4 = r7.f78672j
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L7d
            return r1
        L7d:
            long r2 = r6.f78673k
            long r4 = r7.f78673k
            boolean r2 = V0.C2558y.c(r2, r4)
            if (r2 != 0) goto L88
            return r1
        L88:
            long r2 = r6.l
            long r6 = r7.l
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L93
            return r1
        L93:
            return r0
        L94:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            int r0 = V0.C2558y.f23312j
            long r0 = r4.f78663a
            int r0 = java.lang.Long.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            long r2 = r4.f78664b
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78665c
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78666d
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78667e
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78668f
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78669g
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78670h
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78671i
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78672j
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f78673k
            int r0 = F9.h.b(r0, r1, r2)
            long r1 = r4.l
            int r4 = java.lang.Long.hashCode(r1)
            int r4 = r4 + r0
            return r4
    }
}
