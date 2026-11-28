package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p025b1.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V0.AbstractC2555v f34853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f34854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f34855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f34856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f34857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V0.AbstractC2555v f34858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f34860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f34861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34862k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34863m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f34864n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f34865o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f34866p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public X0.j f34867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final V0.C2545k f34868r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public V0.C2545k f34869s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public V0.C2545k f34870t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final java.lang.Object f34871u;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<V0.Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b1.f.a f34872a = null;

        static {
                b1.f$a r0 = new b1.f$a
                r1 = 0
                r0.<init>(r1)
                b1.f.a.f34872a = r0
                return
        }

        @Override // p308oi.a
        public final V0.Y invoke() {
                r1 = this;
                V0.l r1 = new V0.l
                android.graphics.PathMeasure r0 = new android.graphics.PathMeasure
                r0.<init>()
                r1.<init>(r0)
                return r1
        }
    }

    public f() {
            r2 = this;
            r2.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.f34854c = r0
            int r1 = p025b1.l.f34960a
            bi.x r1 = p042bi.x.f36258a
            r2.f34855d = r1
            r2.f34856e = r0
            r1 = 0
            r2.f34859h = r1
            r2.f34860i = r1
            r1 = 1082130432(0x40800000, float:4.0)
            r2.f34861j = r1
            r2.l = r0
            r0 = 1
            r2.f34864n = r0
            r2.f34865o = r0
            V0.k r0 = V0.C2547m.a()
            r2.f34868r = r0
            r2.f34869s = r0
            ai.m r0 = p020ai.m.NONE
            b1.f$a r1 = b1.f.a.f34872a
            ai.k r0 = p020ai.l.a(r0, r1)
            r2.f34871u = r0
            return
    }

    @Override // p025b1.i
    public final void a(X0.e r19) {
            r18 = this;
            r0 = r18
            boolean r1 = r0.f34864n
            if (r1 == 0) goto L11
            java.lang.Object r1 = r0.f34855d
            V0.k r2 = r0.f34868r
            p025b1.h.b(r1, r2)
            r0.e()
            goto L18
        L11:
            boolean r1 = r0.f34866p
            if (r1 == 0) goto L18
            r0.e()
        L18:
            r1 = 0
            r0.f34864n = r1
            r0.f34866p = r1
            V0.v r4 = r0.f34853b
            if (r4 == 0) goto L2f
            V0.k r3 = r0.f34869s
            float r5 = r0.f34854c
            r7 = 0
            r8 = 0
            r6 = 0
            r9 = 56
            r2 = r19
            X0.e.A(r2, r3, r4, r5, r6, r7, r8, r9)
        L2f:
            V0.v r12 = r0.f34858g
            if (r12 == 0) goto L60
            X0.j r2 = r0.f34867q
            boolean r3 = r0.f34865o
            if (r3 != 0) goto L3e
            if (r2 != 0) goto L3c
            goto L3e
        L3c:
            r14 = r2
            goto L52
        L3e:
            X0.j r4 = new X0.j
            float r7 = r0.f34857f
            float r8 = r0.f34861j
            int r5 = r0.f34859h
            int r6 = r0.f34860i
            r9 = 16
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f34867q = r4
            r0.f34865o = r1
            r14 = r4
        L52:
            V0.k r11 = r0.f34869s
            float r13 = r0.f34856e
            r15 = 0
            r16 = 0
            r17 = 48
            r10 = r19
            X0.e.A(r10, r11, r12, r13, r14, r15, r16, r17)
        L60:
            return
    }

    public final void e() {
            r7 = this;
            float r0 = r7.f34862k
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            V0.k r2 = r7.f34868r
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L14
            float r0 = r7.l
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L14
            r7.f34869s = r2
            return
        L14:
            V0.k r0 = r7.f34869s
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L23
            V0.k r0 = V0.C2547m.a()
            r7.f34869s = r0
            goto L33
        L23:
            V0.k r0 = r7.f34869s
            int r0 = r0.I()
            V0.k r4 = r7.f34869s
            r4.t()
            V0.k r4 = r7.f34869s
            r4.y(r0)
        L33:
            java.lang.Object r0 = r7.f34871u
            java.lang.Object r4 = r0.getValue()
            V0.Y r4 = (V0.Y) r4
            r4.b(r2)
            java.lang.Object r2 = r0.getValue()
            V0.Y r2 = (V0.Y) r2
            float r2 = r2.getLength()
            float r4 = r7.f34862k
            float r5 = r7.f34863m
            float r4 = r4 + r5
            float r4 = r4 % r3
            float r4 = r4 * r2
            float r6 = r7.l
            float r6 = r6 + r5
            float r6 = r6 % r3
            float r6 = r6 * r2
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 <= 0) goto L86
            V0.k r3 = r7.f34870t
            if (r3 == 0) goto L5d
            goto L63
        L5d:
            V0.k r3 = V0.C2547m.a()
            r7.f34870t = r3
        L63:
            r3.reset()
            java.lang.Object r5 = r0.getValue()
            V0.Y r5 = (V0.Y) r5
            r5.a(r4, r2, r3)
            V0.k r2 = r7.f34869s
            V0.X.B(r2, r3)
            r3.reset()
            java.lang.Object r0 = r0.getValue()
            V0.Y r0 = (V0.Y) r0
            r0.a(r1, r6, r3)
            V0.k r7 = r7.f34869s
            V0.X.B(r7, r3)
            return
        L86:
            java.lang.Object r0 = r0.getValue()
            V0.Y r0 = (V0.Y) r0
            V0.k r7 = r7.f34869s
            r0.a(r4, r6, r7)
            return
    }

    public final java.lang.String toString() {
            r0 = this;
            V0.k r0 = r0.f34868r
            java.lang.String r0 = r0.toString()
            return r0
    }
}
