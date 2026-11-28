package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends Z0.c {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final p506z0.C7012z0 f26769H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final p506z0.C0 f26770L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Z0.c f26771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Z0.c f26772g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p252m1.InterfaceC5453k f26773h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f26774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f26775k;
    public final p506z0.A0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f26776x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f26777y;

    public l(Z0.c r1, Z0.c r2, p252m1.InterfaceC5453k r3, int r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f26771f = r1
            r0.f26772g = r2
            r0.f26773h = r3
            r0.f26774j = r4
            r0.f26775k = r5
            z0.A0 r1 = new z0.A0
            r2 = 0
            r1.<init>(r2)
            r0.l = r1
            r1 = -1
            r0.f26776x = r1
            z0.z0 r1 = new z0.z0
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r2)
            r0.f26769H = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f26770L = r1
            return
    }

    @Override // Z0.c
    public final boolean a(float r1) {
            r0 = this;
            z0.z0 r0 = r0.f26769H
            r0.o(r1)
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final boolean b(V0.C2559z r1) {
            r0 = this;
            z0.C0 r0 = r0.f26770L
            r0.setValue(r1)
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final long h() {
            r9 = this;
            Z0.c r0 = r9.f26771f
            r1 = 0
            if (r0 == 0) goto Lb
            long r3 = r0.h()
            goto Lc
        Lb:
            r3 = r1
        Lc:
            Z0.c r9 = r9.f26772g
            if (r9 == 0) goto L14
            long r1 = r9.h()
        L14:
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r0 = 0
            r7 = 1
            if (r9 == 0) goto L21
            r9 = r7
            goto L22
        L21:
            r9 = r0
        L22:
            int r8 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r8 == 0) goto L27
            r0 = r7
        L27:
            if (r9 == 0) goto L48
            if (r0 == 0) goto L48
            float r9 = U0.f.d(r3)
            float r0 = U0.f.d(r1)
            float r9 = java.lang.Math.max(r9, r0)
            float r0 = U0.f.b(r3)
            float r1 = U0.f.b(r1)
            float r0 = java.lang.Math.max(r0, r1)
            long r0 = J2.a.b(r9, r0)
            return r0
        L48:
            return r5
    }

    @Override // Z0.c
    public final void i(X0.e r10) {
            r9 = this;
            boolean r0 = r9.f26777y
            Z0.c r1 = r9.f26772g
            z0.z0 r2 = r9.f26769H
            if (r0 == 0) goto L10
            float r0 = r2.a()
            r9.j(r10, r1, r0)
            return
        L10:
            long r3 = android.os.SystemClock.uptimeMillis()
            long r5 = r9.f26776x
            r7 = -1
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 != 0) goto L1e
            r9.f26776x = r3
        L1e:
            long r5 = r9.f26776x
            long r3 = r3 - r5
            float r0 = (float) r3
            int r3 = r9.f26774j
            float r3 = (float) r3
            float r0 = r0 / r3
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            float r3 = p425ui.j.g(r0, r3, r4)
            float r5 = r2.a()
            float r5 = r5 * r3
            boolean r3 = r9.f26775k
            if (r3 == 0) goto L3c
            float r2 = r2.a()
            float r2 = r2 - r5
            goto L40
        L3c:
            float r2 = r2.a()
        L40:
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r3 = 1
            if (r0 < 0) goto L47
            r0 = r3
            goto L48
        L47:
            r0 = 0
        L48:
            r9.f26777y = r0
            Z0.c r0 = r9.f26771f
            r9.j(r10, r0, r2)
            r9.j(r10, r1, r5)
            boolean r10 = r9.f26777y
            if (r10 == 0) goto L5a
            r10 = 0
            r9.f26771f = r10
            return
        L5a:
            z0.A0 r9 = r9.l
            int r10 = r9.p()
            int r10 = r10 + r3
            r9.f(r10)
            return
    }

    public final void j(X0.e r13, Z0.c r14, float r15) {
            r12 = this;
            if (r14 == 0) goto L8c
            r0 = 0
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 > 0) goto L9
            goto L8c
        L9:
            long r0 = r13.c()
            long r2 = r14.h()
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L1c
        L1a:
            r8 = r0
            goto L3a
        L1c:
            boolean r6 = U0.f.e(r2)
            if (r6 == 0) goto L23
            goto L2e
        L23:
            int r6 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r6 != 0) goto L28
            goto L1a
        L28:
            boolean r6 = U0.f.e(r0)
            if (r6 == 0) goto L2f
        L2e:
            goto L1a
        L2f:
            m1.k r6 = r12.f26773h
            long r6 = r6.a(r2, r0)
            long r2 = F2.a.o(r2, r6)
            r8 = r2
        L3a:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            z0.C0 r12 = r12.f26770L
            if (r2 != 0) goto L41
            goto L47
        L41:
            boolean r2 = U0.f.e(r0)
            if (r2 == 0) goto L55
        L47:
            java.lang.Object r12 = r12.getValue()
            r11 = r12
            V0.z r11 = (V0.C2559z) r11
            r7 = r13
            r6 = r14
            r10 = r15
            r6.g(r7, r8, r10, r11)
            return
        L55:
            r7 = r13
            r6 = r14
            r10 = r15
            float r13 = U0.f.d(r0)
            float r14 = U0.f.d(r8)
            float r13 = r13 - r14
            r14 = 2
            float r14 = (float) r14
            float r13 = r13 / r14
            float r15 = U0.f.b(r0)
            float r0 = U0.f.b(r8)
            float r15 = r15 - r0
            float r15 = r15 / r14
            X0.a$b r14 = r7.E1()
            X0.b r14 = r14.f25374a
            r14.h(r13, r15, r13, r15)
            java.lang.Object r12 = r12.getValue()
            r11 = r12
            V0.z r11 = (V0.C2559z) r11
            r6.g(r7, r8, r10, r11)
            X0.a$b r12 = r7.E1()
            X0.b r12 = r12.f25374a
            float r13 = -r13
            float r14 = -r15
            r12.h(r13, r14, r13, r14)
        L8c:
            return
    }
}
