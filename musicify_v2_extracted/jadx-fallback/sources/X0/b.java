package X0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements X0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X0.a.b f25377a;

    public b(X0.a.b r1) {
            r0 = this;
            r0.<init>()
            r0.f25377a = r1
            return
    }

    @Override // X0.g
    public final void a(float r1, float r2) {
            r0 = this;
            X0.a$b r0 = r0.f25377a
            V0.x r0 = r0.a()
            r0.a(r1, r2)
            return
    }

    @Override // X0.g
    public final void b(float r5, float r6, long r7) {
            r4 = this;
            X0.a$b r4 = r4.f25377a
            V0.x r4 = r4.a()
            r0 = 32
            long r0 = r7 >> r0
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            float r8 = java.lang.Float.intBitsToFloat(r7)
            r4.a(r1, r8)
            r4.b(r5, r6)
            float r5 = java.lang.Float.intBitsToFloat(r0)
            float r5 = -r5
            float r6 = java.lang.Float.intBitsToFloat(r7)
            float r6 = -r6
            r4.a(r5, r6)
            return
    }

    @Override // X0.g
    public final long c() {
            r2 = this;
            X0.a$b r2 = r2.f25377a
            long r0 = r2.d()
            return r0
    }

    @Override // X0.g
    public final void d(long r5, float r7) {
            r4 = this;
            X0.a$b r4 = r4.f25377a
            V0.x r4 = r4.a()
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            float r1 = java.lang.Float.intBitsToFloat(r0)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
            float r6 = java.lang.Float.intBitsToFloat(r5)
            r4.a(r1, r6)
            r4.m(r7)
            float r6 = java.lang.Float.intBitsToFloat(r0)
            float r6 = -r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r5 = -r5
            r4.a(r6, r5)
            return
    }

    public final void f(V0.C2545k r1, int r2) {
            r0 = this;
            X0.a$b r0 = r0.f25377a
            V0.x r0 = r0.a()
            r0.j(r1, r2)
            return
    }

    public final void g(float r7, float r8, float r9, float r10, int r11) {
            r6 = this;
            X0.a$b r6 = r6.f25377a
            V0.x r0 = r6.a()
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.f(r1, r2, r3, r4, r5)
            return
    }

    public final void h(float r9, float r10, float r11, float r12) {
            r8 = this;
            X0.a$b r8 = r8.f25377a
            V0.x r0 = r8.a()
            long r1 = r8.d()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r11 = r11 + r9
            float r1 = r1 - r11
            long r4 = r8.d()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r11 = (int) r4
            float r11 = java.lang.Float.intBitsToFloat(r11)
            float r12 = r12 + r10
            float r11 = r11 - r12
            int r12 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r12
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r11 = (long) r11
            long r1 = r1 << r3
            long r11 = r11 & r6
            long r11 = r11 | r1
            long r1 = r11 >> r3
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L4a
            long r3 = r11 & r6
            int r1 = (int) r3
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L4a
            goto L4f
        L4a:
            java.lang.String r1 = "Width and height must be greater than or equal to zero"
            V0.Q.a(r1)
        L4f:
            r8.h(r11)
            r0.a(r9, r10)
            return
    }

    @Override // X0.g
    public final long t() {
            r2 = this;
            X0.a$b r2 = r2.f25377a
            long r0 = r2.d()
            long r0 = J2.a.g(r0)
            return r0
    }
}
