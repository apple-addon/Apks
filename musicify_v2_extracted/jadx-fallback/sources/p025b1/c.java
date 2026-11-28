package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends p025b1.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f34802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f34803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f34805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<? extends p025b1.g> f34806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public V0.C2545k f34808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public kotlin.jvm.internal.n f34809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b1.c.a f34810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.String f34811k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f34813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f34814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f34815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f34816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f34817r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f34818s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<p025b1.i, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p025b1.c f34819a;

        public a(p025b1.c r1) {
                r0 = this;
                r0.f34819a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p025b1.i r1) {
                r0 = this;
                b1.i r1 = (p025b1.i) r1
                b1.c r0 = r0.f34819a
                r0.g(r1)
                kotlin.jvm.internal.n r0 = r0.f34809i
                if (r0 == 0) goto Le
                r0.invoke(r1)
            Le:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public c() {
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f34803c = r0
            r0 = 1
            r3.f34804d = r0
            long r1 = V0.C2558y.f23311i
            r3.f34805e = r1
            int r1 = p025b1.l.f34960a
            bi.x r1 = p042bi.x.f36258a
            r3.f34806f = r1
            r3.f34807g = r0
            b1.c$a r1 = new b1.c$a
            r1.<init>(r3)
            r3.f34810j = r1
            java.lang.String r1 = ""
            r3.f34811k = r1
            r1 = 1065353216(0x3f800000, float:1.0)
            r3.f34814o = r1
            r3.f34815p = r1
            r3.f34818s = r0
            return
    }

    @Override // p025b1.i
    public final void a(X0.e r25) {
            r24 = this;
            r0 = r24
            boolean r1 = r0.f34818s
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Lef
            float[] r1 = r0.f34802b
            if (r1 != 0) goto L13
            float[] r1 = V0.T.a()
            r0.f34802b = r1
            goto L16
        L13:
            V0.T.d(r1)
        L16:
            float r4 = r0.f34816q
            float r5 = r0.f34812m
            float r4 = r4 + r5
            float r5 = r0.f34817r
            float r6 = r0.f34813n
            float r5 = r5 + r6
            V0.T.f(r1, r4, r5)
            float r4 = r0.l
            int r5 = r1.length
            r6 = 16
            if (r5 >= r6) goto L2b
            goto L8e
        L2b:
            double r4 = (double) r4
            r6 = 4580687790476533049(0x3f91df46a2529d39, double:0.017453292519943295)
            double r4 = r4 * r6
            double r6 = java.lang.Math.sin(r4)
            float r6 = (float) r6
            double r4 = java.lang.Math.cos(r4)
            float r4 = (float) r4
            r5 = 0
            r7 = r1[r5]
            r8 = 4
            r9 = r1[r8]
            float r10 = r4 * r7
            float r11 = r6 * r9
            float r11 = r11 + r10
            float r10 = -r6
            float r7 = r7 * r10
            float r9 = r9 * r4
            float r9 = r9 + r7
            r7 = 1
            r12 = r1[r7]
            r13 = 5
            r14 = r1[r13]
            float r15 = r4 * r12
            float r16 = r6 * r14
            float r16 = r16 + r15
            float r12 = r12 * r10
            float r14 = r14 * r4
            float r14 = r14 + r12
            r12 = 2
            r15 = r1[r12]
            r17 = 6
            r18 = r1[r17]
            float r19 = r4 * r15
            float r20 = r6 * r18
            float r20 = r20 + r19
            float r15 = r15 * r10
            float r18 = r18 * r4
            float r18 = r18 + r15
            r15 = 3
            r19 = r1[r15]
            r21 = 7
            r22 = r1[r21]
            float r23 = r4 * r19
            float r6 = r6 * r22
            float r6 = r6 + r23
            float r10 = r10 * r19
            float r4 = r4 * r22
            float r4 = r4 + r10
            r1[r5] = r11
            r1[r7] = r16
            r1[r12] = r20
            r1[r15] = r6
            r1[r8] = r9
            r1[r13] = r14
            r1[r17] = r18
            r1[r21] = r4
        L8e:
            float r4 = r0.f34814o
            float r5 = r0.f34815p
            int r6 = r1.length
            r7 = 16
            if (r6 >= r7) goto L98
            goto Le4
        L98:
            r6 = r1[r3]
            float r6 = r6 * r4
            r1[r3] = r6
            r6 = r1[r2]
            float r6 = r6 * r4
            r1[r2] = r6
            r6 = 2
            r7 = r1[r6]
            float r7 = r7 * r4
            r1[r6] = r7
            r6 = 3
            r7 = r1[r6]
            float r7 = r7 * r4
            r1[r6] = r7
            r4 = 4
            r6 = r1[r4]
            float r6 = r6 * r5
            r1[r4] = r6
            r4 = 5
            r6 = r1[r4]
            float r6 = r6 * r5
            r1[r4] = r6
            r4 = 6
            r6 = r1[r4]
            float r6 = r6 * r5
            r1[r4] = r6
            r4 = 7
            r6 = r1[r4]
            float r6 = r6 * r5
            r1[r4] = r6
            r4 = 8
            r5 = r1[r4]
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r6
            r1[r4] = r5
            r4 = 9
            r5 = r1[r4]
            float r5 = r5 * r6
            r1[r4] = r5
            r4 = 10
            r5 = r1[r4]
            float r5 = r5 * r6
            r1[r4] = r5
            r4 = 11
            r5 = r1[r4]
            float r5 = r5 * r6
            r1[r4] = r5
        Le4:
            float r4 = r0.f34812m
            float r4 = -r4
            float r5 = r0.f34813n
            float r5 = -r5
            V0.T.f(r1, r4, r5)
            r0.f34818s = r3
        Lef:
            boolean r1 = r0.f34807g
            if (r1 == 0) goto L10e
            java.util.List<? extends b1.g> r1 = r0.f34806f
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L10c
            V0.k r1 = r0.f34808h
            if (r1 != 0) goto L107
            V0.k r1 = V0.C2547m.a()
            r0.f34808h = r1
        L107:
            java.util.List<? extends b1.g> r4 = r0.f34806f
            p025b1.h.b(r4, r1)
        L10c:
            r0.f34807g = r3
        L10e:
            X0.a$b r1 = r25.E1()
            long r4 = r1.d()
            V0.x r6 = r1.a()
            r6.save()
            X0.b r6 = r1.f25374a     // Catch: java.lang.Throwable -> L153
            float[] r7 = r0.f34802b     // Catch: java.lang.Throwable -> L153
            if (r7 == 0) goto L12c
            X0.a$b r8 = r6.f25377a     // Catch: java.lang.Throwable -> L153
            V0.x r8 = r8.a()     // Catch: java.lang.Throwable -> L153
            r8.q(r7)     // Catch: java.lang.Throwable -> L153
        L12c:
            V0.k r7 = r0.f34808h     // Catch: java.lang.Throwable -> L153
            java.util.List<? extends b1.g> r8 = r0.f34806f     // Catch: java.lang.Throwable -> L153
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> L153
            boolean r8 = r8.isEmpty()     // Catch: java.lang.Throwable -> L153
            if (r8 != 0) goto L13d
            if (r7 == 0) goto L13d
            r6.f(r7, r2)     // Catch: java.lang.Throwable -> L153
        L13d:
            java.util.ArrayList r0 = r0.f34803c     // Catch: java.lang.Throwable -> L153
            int r2 = r0.size()     // Catch: java.lang.Throwable -> L153
        L143:
            if (r3 >= r2) goto L155
            java.lang.Object r6 = r0.get(r3)     // Catch: java.lang.Throwable -> L153
            b1.i r6 = (p025b1.i) r6     // Catch: java.lang.Throwable -> L153
            r7 = r25
            r6.a(r7)     // Catch: java.lang.Throwable -> L153
            int r3 = r3 + 1
            goto L143
        L153:
            r0 = move-exception
            goto L159
        L155:
            H.C1151a.i(r1, r4)
            return
        L159:
            H.C1151a.i(r1, r4)
            throw r0
    }

    @Override // p025b1.i
    public final p308oi.l<p025b1.i, kotlin.Unit> b() {
            r0 = this;
            kotlin.jvm.internal.n r0 = r0.f34809i
            return r0
    }

    @Override // p025b1.i
    public final void d(b1.c.a r1) {
            r0 = this;
            r0.f34809i = r1
            return
    }

    public final void e(int r3, p025b1.i r4) {
            r2 = this;
            java.util.ArrayList r0 = r2.f34803c
            int r1 = r0.size()
            if (r3 >= r1) goto Lc
            r0.set(r3, r4)
            goto Lf
        Lc:
            r0.add(r4)
        Lf:
            r2.g(r4)
            b1.c$a r3 = r2.f34810j
            r4.d(r3)
            r2.c()
            return
    }

    public final void f(long r5) {
            r4 = this;
            boolean r0 = r4.f34804d
            if (r0 != 0) goto L5
            goto L42
        L5:
            r0 = 16
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 == 0) goto L42
            long r2 = r4.f34805e
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L14
            r4.f34805e = r5
            return
        L14:
            int r0 = p025b1.l.f34960a
            float r0 = V0.C2558y.h(r2)
            float r1 = V0.C2558y.h(r5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            float r0 = V0.C2558y.g(r2)
            float r1 = V0.C2558y.g(r5)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L3b
            float r0 = V0.C2558y.e(r2)
            float r5 = V0.C2558y.e(r5)
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L3b
            goto L42
        L3b:
            r5 = 0
            r4.f34804d = r5
            long r5 = V0.C2558y.f23311i
            r4.f34805e = r5
        L42:
            return
    }

    public final void g(p025b1.i r5) {
            r4 = this;
            boolean r0 = r5 instanceof p025b1.f
            r1 = 0
            if (r0 == 0) goto L3e
            b1.f r5 = (p025b1.f) r5
            V0.v r0 = r5.f34853b
            boolean r2 = r4.f34804d
            if (r2 != 0) goto Le
            goto L22
        Le:
            if (r0 == 0) goto L22
            boolean r2 = r0 instanceof V0.i0
            if (r2 == 0) goto L1c
            V0.i0 r0 = (V0.i0) r0
            long r2 = r0.f23277a
            r4.f(r2)
            goto L22
        L1c:
            r4.f34804d = r1
            long r2 = V0.C2558y.f23311i
            r4.f34805e = r2
        L22:
            V0.v r5 = r5.f34858g
            boolean r0 = r4.f34804d
            if (r0 != 0) goto L29
            goto L58
        L29:
            if (r5 == 0) goto L58
            boolean r0 = r5 instanceof V0.i0
            if (r0 == 0) goto L37
            V0.i0 r5 = (V0.i0) r5
            long r0 = r5.f23277a
            r4.f(r0)
            return
        L37:
            r4.f34804d = r1
            long r0 = V0.C2558y.f23311i
            r4.f34805e = r0
            return
        L3e:
            boolean r0 = r5 instanceof p025b1.c
            if (r0 == 0) goto L58
            b1.c r5 = (p025b1.c) r5
            boolean r0 = r5.f34804d
            if (r0 == 0) goto L52
            boolean r0 = r4.f34804d
            if (r0 == 0) goto L52
            long r0 = r5.f34805e
            r4.f(r0)
            return
        L52:
            r4.f34804d = r1
            long r0 = V0.C2558y.f23311i
            r4.f34805e = r0
        L58:
            return
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VGroup: "
            r0.<init>(r1)
            java.lang.String r1 = r5.f34811k
            r0.append(r1)
            java.util.ArrayList r5 = r5.f34803c
            int r1 = r5.size()
            r2 = 0
        L13:
            if (r2 >= r1) goto L2f
            java.lang.Object r3 = r5.get(r2)
            b1.i r3 = (p025b1.i) r3
            java.lang.String r4 = "\t"
            r0.append(r4)
            java.lang.String r3 = r3.toString()
            r0.append(r3)
            java.lang.String r3 = "\n"
            r0.append(r3)
            int r2 = r2 + 1
            goto L13
        L2f:
            java.lang.String r5 = r0.toString()
            return r5
    }
}
