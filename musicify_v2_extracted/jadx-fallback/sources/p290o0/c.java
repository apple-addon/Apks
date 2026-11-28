package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static p290o0.c f66313h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O1.n f66314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f66315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O1.d f66316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.f.a f66317d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p507z1.X f66318e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f66319f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f66320g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p290o0.c a(p290o0.c r2, O1.n r3, p507z1.X r4, O1.c r5, D1.f.a r6) {
                if (r2 == 0) goto L23
                O1.n r0 = r2.f66314a
                if (r3 != r0) goto L23
                z1.X r0 = p507z1.Y.a(r4, r3)
                z1.X r1 = r2.f66315b
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L23
                float r0 = r5.getDensity()
                O1.d r1 = r2.f66316c
                float r1 = r1.f14392a
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L23
                D1.f$a r0 = r2.f66317d
                if (r6 != r0) goto L23
                return r2
            L23:
                o0.c r2 = p290o0.c.f66313h
                if (r2 == 0) goto L48
                O1.n r0 = r2.f66314a
                if (r3 != r0) goto L48
                z1.X r0 = p507z1.Y.a(r4, r3)
                z1.X r1 = r2.f66315b
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L48
                float r0 = r5.getDensity()
                O1.d r1 = r2.f66316c
                float r1 = r1.f14392a
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 != 0) goto L48
                D1.f$a r0 = r2.f66317d
                if (r6 != r0) goto L48
                return r2
            L48:
                o0.c r2 = new o0.c
                z1.X r4 = p507z1.Y.a(r4, r3)
                float r0 = r5.getDensity()
                float r5 = r5.y1()
                O1.d r1 = new O1.d
                r1.<init>(r0, r5)
                r2.<init>(r3, r4, r1, r6)
                p290o0.c.f66313h = r2
                return r2
        }
    }

    public c(O1.n r1, p507z1.X r2, O1.d r3, D1.f.a r4) {
            r0 = this;
            r0.<init>()
            r0.f66314a = r1
            r0.f66315b = r2
            r0.f66316c = r3
            r0.f66317d = r4
            z1.X r1 = p507z1.Y.a(r2, r1)
            r0.f66318e = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f66319f = r1
            r0.f66320g = r1
            return
    }

    public final long a(int r20, long r21) {
            r19 = this;
            r0 = r19
            r1 = r20
            float r2 = r0.f66320g
            float r3 = r0.f66319f
            boolean r4 = java.lang.Float.isNaN(r2)
            r5 = 0
            if (r4 != 0) goto L15
            boolean r4 = java.lang.Float.isNaN(r3)
            if (r4 == 0) goto L4f
        L15:
            java.lang.String r6 = p290o0.d.f66321a
            r2 = 15
            long r8 = O1.b.b(r5, r5, r2)
            O1.d r14 = r0.f66316c
            D1.f$a r11 = r0.f66317d
            r12 = 1
            z1.X r7 = r0.f66318e
            r13 = 96
            r10 = r14
            z1.b r3 = p507z1.C7035x.a(r6, r7, r8, r10, r11, r12, r13)
            float r3 = r3.d()
            java.lang.String r10 = p290o0.d.f66322b
            long r12 = O1.b.b(r5, r5, r2)
            D1.f$a r15 = r0.f66317d
            r16 = 2
            z1.X r11 = r0.f66318e
            r17 = 96
            z1.b r2 = p507z1.C7035x.a(r10, r11, r12, r14, r15, r16, r17)
            float r2 = r2.d()
            float r2 = r2 - r3
            r0.f66320g = r3
            r0.f66319f = r2
            r18 = r3
            r3 = r2
            r2 = r18
        L4f:
            r0 = 1
            if (r1 == r0) goto L67
            int r0 = r1 + (-1)
            float r0 = (float) r0
            float r3 = r3 * r0
            float r3 = r3 + r2
            int r0 = java.lang.Math.round(r3)
            if (r0 >= 0) goto L5e
            goto L5f
        L5e:
            r5 = r0
        L5f:
            int r0 = O1.a.g(r21)
            if (r5 <= r0) goto L6b
            r5 = r0
            goto L6b
        L67:
            int r5 = O1.a.i(r21)
        L6b:
            int r0 = O1.a.g(r21)
            int r1 = O1.a.j(r21)
            int r2 = O1.a.h(r21)
            long r0 = O1.b.a(r1, r2, r5, r0)
            return r0
    }
}
