package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends p025b1.i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p025b1.c f34935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.String f34936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p025b1.a f34938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public kotlin.jvm.internal.n f34939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f34940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public V0.r f34941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p506z0.C0 f34942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f34943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f34944k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b1.j.b f34945m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<p025b1.i, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p025b1.j f34946a;

        public a(p025b1.j r1) {
                r0 = this;
                r0.f34946a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p025b1.i r1) {
                r0 = this;
                b1.i r1 = (p025b1.i) r1
                r1 = 1
                b1.j r0 = r0.f34946a
                r0.f34937d = r1
                kotlin.jvm.internal.n r0 = r0.f34939f
                r0.invoke()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<X0.e, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p025b1.j f34947a;

        public b(p025b1.j r1) {
                r0 = this;
                r0.f34947a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(X0.e r9) {
                r8 = this;
                X0.e r9 = (X0.e) r9
                b1.j r8 = r8.f34947a
                b1.c r0 = r8.f34935b
                float r1 = r8.f34944k
                float r8 = r8.l
                X0.a$b r2 = r9.E1()
                long r3 = r2.d()
                V0.x r5 = r2.a()
                r5.save()
                X0.b r5 = r2.f25374a     // Catch: java.lang.Throwable -> L29
                r6 = 0
                r5.b(r1, r8, r6)     // Catch: java.lang.Throwable -> L29
                r0.a(r9)     // Catch: java.lang.Throwable -> L29
                H.C1151a.i(r2, r3)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L29:
                r8 = move-exception
                H.C1151a.i(r2, r3)
                throw r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b1.j.c f34948a = null;

        static {
                b1.j$c r0 = new b1.j$c
                r1 = 0
                r0.<init>(r1)
                b1.j.c.f34948a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                r0 = this;
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public j(p025b1.c r3) {
            r2 = this;
            r2.<init>()
            r2.f34935b = r3
            b1.j$a r0 = new b1.j$a
            r0.<init>(r2)
            r3.f34809i = r0
            java.lang.String r3 = ""
            r2.f34936c = r3
            r3 = 1
            r2.f34937d = r3
            b1.a r3 = new b1.a
            r3.<init>()
            r2.f34938e = r3
            b1.j$c r3 = b1.j.c.f34948a
            r2.f34939f = r3
            r3 = 0
            z0.C0 r3 = C4.f.h(r3)
            r2.f34940g = r3
            U0.f r3 = new U0.f
            r0 = 0
            r3.<init>(r0)
            z0.C0 r3 = C4.f.h(r3)
            r2.f34942i = r3
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f34943j = r0
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.f34944k = r3
            r2.l = r3
            b1.j$b r3 = new b1.j$b
            r3.<init>(r2)
            r2.f34945m = r3
            return
    }

    @Override // p025b1.i
    public final void a(X0.e r3) {
            r2 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = 0
            r2.e(r3, r0, r1)
            return
    }

    public final void e(X0.e r24, float r25, V0.C2559z r26) {
            r23 = this;
            r0 = r23
            r1 = r24
            r2 = r26
            b1.c r3 = r0.f34935b
            boolean r4 = r3.f34804d
            r5 = 5
            z0.C0 r6 = r0.f34940g
            r7 = 1
            if (r4 == 0) goto L44
            long r9 = r3.f34805e
            r11 = 16
            int r4 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r4 == 0) goto L44
            java.lang.Object r4 = r6.getValue()
            V0.z r4 = (V0.C2559z) r4
            int r9 = p025b1.l.f34960a
            boolean r9 = r4 instanceof V0.r
            r10 = 3
            if (r9 == 0) goto L2f
            V0.r r4 = (V0.r) r4
            int r4 = r4.f23295c
            if (r4 != r5) goto L2c
            goto L31
        L2c:
            if (r4 != r10) goto L44
            goto L31
        L2f:
            if (r4 != 0) goto L44
        L31:
            boolean r4 = r2 instanceof V0.r
            if (r4 == 0) goto L40
            r4 = r2
            V0.r r4 = (V0.r) r4
            int r4 = r4.f23295c
            if (r4 != r5) goto L3d
            goto L42
        L3d:
            if (r4 != r10) goto L44
            goto L42
        L40:
            if (r2 != 0) goto L44
        L42:
            r4 = r7
            goto L45
        L44:
            r4 = 0
        L45:
            boolean r9 = r0.f34937d
            b1.a r10 = r0.f34938e
            if (r9 != 0) goto L65
            long r11 = r0.f34943j
            long r13 = r1.c()
            boolean r9 = U0.f.a(r11, r13)
            if (r9 == 0) goto L65
            V0.g r9 = r10.f34794a
            if (r9 == 0) goto L60
            int r9 = r9.a()
            goto L61
        L60:
            r9 = 0
        L61:
            if (r4 != r9) goto L65
            goto L177
        L65:
            if (r4 != r7) goto L80
            long r11 = r3.f34805e
            int r3 = p025b1.l.f34960a
            float r3 = V0.C2558y.d(r11)
            r7 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 != 0) goto L76
            goto L7a
        L76:
            long r11 = V0.C2558y.b(r11, r7)
        L7a:
            V0.r r3 = new V0.r
            r3.<init>(r11, r5)
            goto L81
        L80:
            r3 = 0
        L81:
            r0.f34941h = r3
            long r11 = r1.c()
            r3 = 32
            long r11 = r11 >> r3
            int r5 = (int) r11
            float r5 = java.lang.Float.intBitsToFloat(r5)
            z0.C0 r7 = r0.f34942i
            java.lang.Object r9 = r7.getValue()
            U0.f r9 = (U0.f) r9
            long r11 = r9.f21757a
            long r11 = r11 >> r3
            int r9 = (int) r11
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r5 = r5 / r9
            r0.f34944k = r5
            long r11 = r1.c()
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r13
            int r5 = (int) r11
            float r5 = java.lang.Float.intBitsToFloat(r5)
            java.lang.Object r7 = r7.getValue()
            U0.f r7 = (U0.f) r7
            long r11 = r7.f21757a
            long r11 = r11 & r13
            int r7 = (int) r11
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r5 = r5 / r7
            r0.l = r5
            long r11 = r1.c()
            long r11 = r11 >> r3
            int r5 = (int) r11
            float r5 = java.lang.Float.intBitsToFloat(r5)
            double r11 = (double) r5
            double r11 = java.lang.Math.ceil(r11)
            float r5 = (float) r11
            int r5 = (int) r5
            long r11 = r1.c()
            long r11 = r11 & r13
            int r7 = (int) r11
            float r7 = java.lang.Float.intBitsToFloat(r7)
            double r11 = (double) r7
            double r11 = java.lang.Math.ceil(r11)
            float r7 = (float) r11
            int r7 = (int) r7
            long r11 = (long) r5
            long r11 = r11 << r3
            r15 = r13
            long r13 = (long) r7
            long r13 = r13 & r15
            long r11 = r11 | r13
            O1.n r5 = r1.getLayoutDirection()
            r10.f34796c = r1
            V0.g r7 = r10.f34794a
            V0.b r9 = r10.f34795b
            if (r7 == 0) goto L115
            if (r9 == 0) goto L115
            long r13 = r11 >> r3
            int r13 = (int) r13
            android.graphics.Bitmap r14 = r7.f23254a
            r17 = r3
            int r3 = r14.getWidth()
            if (r13 > r3) goto L117
            r13 = r9
            long r8 = r11 & r15
            int r8 = (int) r8
            int r9 = r14.getHeight()
            if (r8 > r9) goto L117
            int r8 = r10.f34798e
            if (r8 != r4) goto L117
            r9 = r13
            goto L12b
        L115:
            r17 = r3
        L117:
            long r7 = r11 >> r17
            int r7 = (int) r7
            long r8 = r11 & r15
            int r8 = (int) r8
            V0.g r7 = com.apple.android.music.library3.librarypin.o.b(r7, r8, r4)
            V0.b r9 = p242la.C5335f0.b(r7)
            r10.f34794a = r7
            r10.f34795b = r9
            r10.f34798e = r4
        L12b:
            r10.f34797d = r11
            long r11 = O1.m.c(r11)
            X0.a r13 = r10.f34799f
            X0.a$a r4 = r13.f25366a
            O1.c r8 = r4.f25370a
            O1.n r14 = r4.f25371b
            V0.x r15 = r4.f25372c
            long r2 = r4.f25373d
            r4.f25370a = r1
            r4.f25371b = r5
            r4.f25372c = r9
            r4.f25373d = r11
            r9.save()
            r4 = r14
            r5 = r15
            long r14 = V0.C2558y.f23304b
            r20 = 0
            r21 = 0
            r16 = 0
            r18 = 0
            r22 = 62
            X0.e.u1(r13, r14, r16, r18, r20, r21, r22)
            b1.j$b r11 = r0.f34945m
            r11.invoke(r13)
            r9.g()
            X0.a$a r9 = r13.f25366a
            r9.f25370a = r8
            r9.f25371b = r4
            r9.f25372c = r5
            r9.f25373d = r2
            r7.b()
            r3 = 0
            r0.f34937d = r3
            long r2 = r1.c()
            r0.f34943j = r2
        L177:
            if (r26 == 0) goto L17c
            r12 = r26
            goto L18f
        L17c:
            java.lang.Object r2 = r6.getValue()
            V0.z r2 = (V0.C2559z) r2
            if (r2 == 0) goto L18c
            java.lang.Object r0 = r6.getValue()
            V0.z r0 = (V0.C2559z) r0
        L18a:
            r12 = r0
            goto L18f
        L18c:
            V0.r r0 = r0.f34941h
            goto L18a
        L18f:
            V0.g r1 = r10.f34794a
            if (r1 == 0) goto L194
            goto L199
        L194:
            java.lang.String r0 = "drawCachedImage must be invoked first before attempting to draw the result into another destination"
            p234l1.a.b(r0)
        L199:
            long r4 = r10.f34797d
            r11 = 0
            r15 = 858(0x35a, float:1.202E-42)
            r2 = 0
            r6 = 0
            r8 = 0
            r13 = 0
            r14 = 0
            r0 = r24
            r10 = r25
            X0.e.b1(r0, r1, r2, r4, r6, r8, r10, r11, r12, r13, r14, r15)
            return
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Params: \tname: "
            r0.<init>(r1)
            java.lang.String r1 = r5.f34936c
            r0.append(r1)
            java.lang.String r1 = "\n\tviewportWidth: "
            r0.append(r1)
            z0.C0 r5 = r5.f34942i
            java.lang.Object r1 = r5.getValue()
            U0.f r1 = (U0.f) r1
            long r1 = r1.f21757a
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r0.append(r1)
            java.lang.String r1 = "\n\tviewportHeight: "
            r0.append(r1)
            java.lang.Object r5 = r5.getValue()
            U0.f r5 = (U0.f) r5
            long r1 = r5.f21757a
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            int r5 = (int) r1
            float r5 = java.lang.Float.intBitsToFloat(r5)
            r0.append(r5)
            java.lang.String r5 = "\n"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            return r5
    }
}
