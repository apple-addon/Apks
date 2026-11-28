package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Z0.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V0.f0 f28644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p004a1.j f28645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p004a1.f f28646h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f28647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public V0.C2559z f28648k;

    public d(V0.f0 r1, p004a1.j r2, p004a1.f r3) {
            r0 = this;
            r0.<init>()
            r0.f28644f = r1
            r0.f28645g = r2
            r0.f28646h = r3
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f28647j = r1
            O1.n r0 = O1.n.Ltr
            return
    }

    @Override // Z0.c
    public final boolean a(float r1) {
            r0 = this;
            r0.f28647j = r1
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final boolean b(V0.C2559z r1) {
            r0 = this;
            r0.f28648k = r1
            r0 = 1
            return r0
    }

    @Override // Z0.c
    public final long h() {
            r2 = this;
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            return r0
    }

    @Override // Z0.c
    public final void i(X0.e r13) {
            r12 = this;
            long r3 = r13.c()
            O1.n r5 = r13.getLayoutDirection()
            a1.f r1 = r12.f28646h
            V0.f0 r2 = r12.f28644f
            a1.j r7 = r12.f28645g
            r6 = r13
            a1.e r1 = r1.d(r2, r3, r5, r6, r7)
            a1.j r2 = r1.f28649i
            a1.j r3 = r12.f28645g
            long r4 = r3.f28668c
            r7 = 32
            long r4 = r4 >> r7
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r9 = r13.A1(r4)
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r3.f28668c
            long r3 = r7 & r4
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r10 = r13.A1(r3)
            X0.a$b r3 = r13.E1()
            X0.b r3 = r3.f25374a
            r3.a(r9, r10)
            V0.z r3 = r12.f28648k     // Catch: java.lang.Throwable -> L6b
            r5 = r3
            long r3 = r13.c()     // Catch: java.lang.Throwable -> L6b
            r7 = r5
            long r5 = r2.f28670e     // Catch: java.lang.Throwable -> L6b
            float r0 = r12.f28647j     // Catch: java.lang.Throwable -> L6b
            float r8 = r2.f28671f     // Catch: java.lang.Throwable -> L6b
            float r0 = r0 * r8
            r8 = 0
            r11 = 1065353216(0x3f800000, float:1.0)
            float r0 = p425ui.j.g(r0, r8, r11)     // Catch: java.lang.Throwable -> L6b
            int r8 = r2.f28669d     // Catch: java.lang.Throwable -> L6b
            r2 = r7
            r7 = r0
            r0 = r1
            r1 = r13
            r0.b(r1, r2, r3, r5, r7, r8)     // Catch: java.lang.Throwable -> L6b
            X0.a$b r0 = r13.E1()
            X0.b r0 = r0.f25374a
            float r1 = -r9
            float r2 = -r10
            r0.a(r1, r2)
            return
        L6b:
            r0 = move-exception
            X0.a$b r1 = r13.E1()
            X0.b r1 = r1.f25374a
            float r2 = -r9
            float r3 = -r10
            r1.a(r2, r3)
            throw r0
    }
}
