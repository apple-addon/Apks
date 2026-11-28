package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J implements I.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.B f6615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f6617d;

    public J(int r5, int r6, I.B r7) {
            r4 = this;
            r4.<init>()
            r4.f6614a = r5
            r4.f6615b = r7
            long r0 = (long) r5
            r2 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r2
            r4.f6616c = r0
            long r5 = (long) r6
            long r5 = r5 * r2
            r4.f6617d = r5
            return
    }

    @Override // I.F
    public final float c(long r3, float r5, float r6, float r7) {
            r2 = this;
            long r0 = r2.f6617d
            long r3 = r3 - r0
            r0 = 0
            int r7 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r7 >= 0) goto La
            r3 = r0
        La:
            long r0 = r2.f6616c
            int r7 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r7 <= 0) goto L11
            r3 = r0
        L11:
            int r7 = r2.f6614a
            if (r7 != 0) goto L18
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L1b
        L18:
            float r3 = (float) r3
            float r4 = (float) r0
            float r3 = r3 / r4
        L1b:
            I.B r2 = r2.f6615b
            float r2 = r2.a(r3)
            r3 = 1
            float r3 = (float) r3
            float r3 = r3 - r2
            float r3 = r3 * r5
            float r6 = r6 * r2
            float r6 = r6 + r3
            return r6
    }

    @Override // I.F
    public final float d(long r10, float r12, float r13, float r14) {
            r9 = this;
            long r1 = r9.f6617d
            long r1 = r10 - r1
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lb
            r1 = r3
        Lb:
            long r5 = r9.f6616c
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 <= 0) goto L13
            r6 = r5
            goto L14
        L13:
            r6 = r1
        L14:
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 != 0) goto L19
            return r14
        L19:
            r1 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r6 - r1
            r0 = r9
            r3 = r12
            r4 = r13
            r5 = r14
            float r8 = r0.c(r1, r3, r4, r5)
            r1 = r6
            float r0 = r0.c(r1, r3, r4, r5)
            float r0 = r0 - r8
            r1 = 1148846080(0x447a0000, float:1000.0)
            float r0 = r0 * r1
            return r0
    }

    @Override // I.F
    public final long e(float r3, float r4, float r5) {
            r2 = this;
            long r3 = r2.f6617d
            long r0 = r2.f6616c
            long r3 = r3 + r0
            return r3
    }
}
