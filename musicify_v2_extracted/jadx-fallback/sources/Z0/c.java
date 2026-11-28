package Z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V0.C2543i f27503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public V0.C2559z f27505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f27506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public O1.n f27507e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<X0.e, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Z0.c f27508a;

        public a(Z0.c r1) {
                r0 = this;
                r0.f27508a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(X0.e r1) {
                r0 = this;
                X0.e r1 = (X0.e) r1
                Z0.c r0 = r0.f27508a
                r0.i(r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public c() {
            r1 = this;
            r1.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r1.f27506d = r0
            O1.n r0 = O1.n.Ltr
            r1.f27507e = r0
            Z0.c$a r0 = new Z0.c$a
            r0.<init>(r1)
            return
    }

    public boolean a(float r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean b(V0.C2559z r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    public void c(O1.n r1) {
            r0 = this;
            boolean r0 = r0 instanceof p004a1.d
            return
    }

    public final void g(X0.e r9, long r10, float r12, V0.C2559z r13) {
            r8 = this;
            float r0 = r8.f27506d
            int r0 = (r0 > r12 ? 1 : (r0 == r12 ? 0 : -1))
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L9
            goto L30
        L9:
            boolean r0 = r8.a(r12)
            if (r0 != 0) goto L2e
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 != 0) goto L1f
            V0.i r0 = r8.f27503a
            if (r0 == 0) goto L1c
            r0.r(r12)
        L1c:
            r8.f27504b = r2
            goto L2e
        L1f:
            V0.i r0 = r8.f27503a
            if (r0 != 0) goto L29
            V0.i r0 = V0.C2544j.a()
            r8.f27503a = r0
        L29:
            r0.r(r12)
            r8.f27504b = r1
        L2e:
            r8.f27506d = r12
        L30:
            V0.z r0 = r8.f27505c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r13)
            if (r0 != 0) goto L5c
            boolean r0 = r8.b(r13)
            if (r0 != 0) goto L5a
            if (r13 != 0) goto L4b
            V0.i r0 = r8.f27503a
            if (r0 == 0) goto L48
            r1 = 0
            r0.l(r1)
        L48:
            r8.f27504b = r2
            goto L5a
        L4b:
            V0.i r0 = r8.f27503a
            if (r0 != 0) goto L55
            V0.i r0 = V0.C2544j.a()
            r8.f27503a = r0
        L55:
            r0.l(r13)
            r8.f27504b = r1
        L5a:
            r8.f27505c = r13
        L5c:
            O1.n r13 = r9.getLayoutDirection()
            O1.n r0 = r8.f27507e
            if (r0 == r13) goto L69
            r8.c(r13)
            r8.f27507e = r13
        L69:
            long r0 = r9.c()
            r13 = 32
            long r0 = r0 >> r13
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            long r1 = r10 >> r13
            int r1 = (int) r1
            float r2 = java.lang.Float.intBitsToFloat(r1)
            float r0 = r0 - r2
            long r2 = r9.c()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r10 = r10 & r4
            int r10 = (int) r10
            float r11 = java.lang.Float.intBitsToFloat(r10)
            float r2 = r2 - r11
            X0.a$b r11 = r9.E1()
            X0.b r11 = r11.f25374a
            r3 = 0
            r11.h(r3, r3, r0, r2)
            int r11 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            r12 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 <= 0) goto L105
            float r11 = java.lang.Float.intBitsToFloat(r1)     // Catch: java.lang.Throwable -> Lee
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 <= 0) goto L105
            float r11 = java.lang.Float.intBitsToFloat(r10)     // Catch: java.lang.Throwable -> Lee
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 <= 0) goto L105
            boolean r11 = r8.f27504b     // Catch: java.lang.Throwable -> Lee
            if (r11 == 0) goto Lf5
            float r11 = java.lang.Float.intBitsToFloat(r1)     // Catch: java.lang.Throwable -> Lee
            float r10 = java.lang.Float.intBitsToFloat(r10)     // Catch: java.lang.Throwable -> Lee
            int r11 = java.lang.Float.floatToRawIntBits(r11)     // Catch: java.lang.Throwable -> Lee
            long r6 = (long) r11     // Catch: java.lang.Throwable -> Lee
            int r10 = java.lang.Float.floatToRawIntBits(r10)     // Catch: java.lang.Throwable -> Lee
            long r10 = (long) r10     // Catch: java.lang.Throwable -> Lee
            long r6 = r6 << r13
            long r10 = r10 & r4
            long r10 = r10 | r6
            r3 = 0
            U0.d r10 = L0.a.e(r3, r10)     // Catch: java.lang.Throwable -> Lee
            X0.a$b r11 = r9.E1()     // Catch: java.lang.Throwable -> Lee
            V0.x r11 = r11.a()     // Catch: java.lang.Throwable -> Lee
            V0.i r13 = r8.f27503a     // Catch: java.lang.Throwable -> Lee
            if (r13 != 0) goto Le4
            V0.i r13 = V0.C2544j.a()     // Catch: java.lang.Throwable -> Lee
            r8.f27503a = r13     // Catch: java.lang.Throwable -> Lee
        Le4:
            r11.n(r10, r13)     // Catch: java.lang.Throwable -> Lf0
            r8.i(r9)     // Catch: java.lang.Throwable -> Lf0
            r11.g()     // Catch: java.lang.Throwable -> Lee
            goto L105
        Lee:
            r8 = move-exception
            goto Lf9
        Lf0:
            r8 = move-exception
            r11.g()     // Catch: java.lang.Throwable -> Lee
            throw r8     // Catch: java.lang.Throwable -> Lee
        Lf5:
            r8.i(r9)     // Catch: java.lang.Throwable -> Lee
            goto L105
        Lf9:
            X0.a$b r9 = r9.E1()
            X0.b r9 = r9.f25374a
            float r10 = -r0
            float r11 = -r2
            r9.h(r12, r12, r10, r11)
            throw r8
        L105:
            X0.a$b r8 = r9.E1()
            X0.b r8 = r8.f25374a
            float r9 = -r0
            float r10 = -r2
            r8.h(r12, r12, r9, r10)
            return
    }

    public abstract long h();

    public abstract void i(X0.e r1);
}
