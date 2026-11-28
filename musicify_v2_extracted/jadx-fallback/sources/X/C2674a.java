package X;

/* JADX INFO: renamed from: X.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2674a implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final X.C2677d f25275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.D0 f25276b;

    public C2674a(X.C2677d r1, O.D0 r2) {
            r0 = this;
            r0.<init>()
            r0.f25275a = r1
            r0.f25276b = r2
            return
    }

    @Override // p154h1.a
    public final long V(int r11, long r12) {
            r10 = this;
            r0 = 1
            if (r11 != r0) goto La8
            X.d r11 = r10.f25275a
            float r0 = r11.m()
            float r0 = java.lang.Math.abs(r0)
            double r0 = (double) r0
            r2 = 4517329193108106637(0x3eb0c6f7a0b5ed8d, double:1.0E-6)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto La8
            O.D0 r0 = O.D0.Horizontal
            O.D0 r10 = r10.f25276b
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r3 = 32
            if (r10 != r0) goto L2c
            long r4 = r12 >> r3
        L26:
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            goto L2f
        L2c:
            long r4 = r12 & r1
            goto L26
        L2f:
            float r4 = java.lang.Math.abs(r4)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto La8
            float r4 = r11.m()
            int r6 = r11.p()
            float r6 = (float) r6
            float r4 = r4 * r6
            X.B r6 = r11.n()
            int r6 = r6.h()
            X.B r7 = r11.n()
            int r7 = r7.k()
            int r7 = r7 + r6
            float r6 = (float) r7
            float r7 = r11.m()
            float r7 = java.lang.Math.signum(r7)
            float r7 = -r7
            float r6 = r6 * r7
            float r6 = r6 + r4
            float r7 = r11.m()
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 <= 0) goto L6a
            r9 = r6
            r6 = r4
            r4 = r9
        L6a:
            if (r10 != r0) goto L74
            long r7 = r12 >> r3
        L6e:
            int r5 = (int) r7
            float r5 = java.lang.Float.intBitsToFloat(r5)
            goto L77
        L74:
            long r7 = r12 & r1
            goto L6e
        L77:
            float r4 = p425ui.j.g(r5, r4, r6)
            float r4 = -r4
            O.D r11 = r11.f25242k
            float r11 = r11.e(r4)
            float r11 = -r11
            if (r10 != r0) goto L87
            r0 = r11
            goto L8e
        L87:
            long r4 = r12 >> r3
            int r0 = (int) r4
            float r0 = java.lang.Float.intBitsToFloat(r0)
        L8e:
            O.D0 r4 = O.D0.Vertical
            if (r10 != r4) goto L93
            goto L9a
        L93:
            long r10 = r12 & r1
            int r10 = (int) r10
            float r11 = java.lang.Float.intBitsToFloat(r10)
        L9a:
            int r10 = java.lang.Float.floatToRawIntBits(r0)
            long r12 = (long) r10
            int r10 = java.lang.Float.floatToRawIntBits(r11)
            long r10 = (long) r10
            long r12 = r12 << r3
            long r10 = r10 & r1
            long r10 = r10 | r12
            return r10
        La8:
            r10 = 0
            return r10
    }

    @Override // p154h1.a
    public final long w0(int r1, long r2, long r4) {
            r0 = this;
            r2 = 2
            if (r1 != r2) goto L28
            O.D0 r0 = r0.f25276b
            O.D0 r1 = O.D0.Horizontal
            if (r0 != r1) goto L13
            r0 = 32
            long r0 = r4 >> r0
        Ld:
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            goto L1a
        L13:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            goto Ld
        L1a:
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L20
            goto L28
        L20:
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            java.lang.String r1 = "Scroll cancelled"
            r0.<init>(r1)
            throw r0
        L28:
            r0 = 0
            return r0
    }

    @Override // p154h1.a
    public final java.lang.Object z(long r1, long r3, kotlin.coroutines.Continuation<? super O1.s> r5) {
            r0 = this;
            O.D0 r1 = O.D0.Vertical
            O.D0 r0 = r0.f25276b
            r2 = 0
            if (r0 != r1) goto Ld
            r0 = 2
            long r0 = O1.s.a(r2, r2, r0, r3)
            goto L12
        Ld:
            r0 = 1
            long r0 = O1.s.a(r2, r2, r0, r3)
        L12:
            O1.s r2 = new O1.s
            r2.<init>(r0)
            return r2
    }
}
