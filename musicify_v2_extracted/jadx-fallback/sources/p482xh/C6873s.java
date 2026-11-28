package p482xh;

/* JADX INFO: renamed from: xh.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6873s implements p154h1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.C6870o<java.lang.Object> f84091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.J f84092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O.D0 f84093c;

    public C6873s(p482xh.C6870o r1, p482xh.J r2, O.D0 r3) {
            r0 = this;
            r0.<init>()
            r0.f84091a = r1
            r0.f84092b = r2
            r0.f84093c = r3
            return
    }

    @Override // p154h1.a
    public final java.lang.Object F1(long r4, kotlin.coroutines.Continuation<? super O1.s> r6) {
            r3 = this;
            O.D0 r6 = r3.f84093c
            O.D0 r0 = O.D0.Horizontal
            if (r6 != r0) goto Lb
            float r6 = O1.s.b(r4)
            goto Lf
        Lb:
            float r6 = O1.s.c(r4)
        Lf:
            xh.o<java.lang.Object> r0 = r3.f84091a
            float r1 = r0.g()
            xh.Y r0 = r0.e()
            float r0 = r0.d()
            r2 = 0
            int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r2 >= 0) goto L31
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L31
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r6)
            xh.J r3 = r3.f84092b
            r3.invoke(r0)
            goto L33
        L31:
            r4 = 0
        L33:
            O1.s r3 = new O1.s
            r3.<init>(r4)
            return r3
    }

    @Override // p154h1.a
    public final long V(int r7, long r8) {
            r6 = this;
            O.D0 r0 = r6.f84093c
            O.D0 r1 = O.D0.Horizontal
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            if (r0 != r1) goto L14
            long r8 = r8 >> r4
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            goto L1a
        L14:
            long r8 = r8 & r2
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
        L1a:
            r9 = 0
            int r5 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r5 >= 0) goto L40
            r5 = 1
            if (r7 != r5) goto L40
            xh.o<java.lang.Object> r6 = r6.f84091a
            float r6 = r6.d(r8)
            if (r0 != r1) goto L2c
            r7 = r6
            goto L2d
        L2c:
            r7 = r9
        L2d:
            O.D0 r8 = O.D0.Vertical
            if (r0 != r8) goto L32
            r9 = r6
        L32:
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            int r8 = java.lang.Float.floatToRawIntBits(r9)
            long r8 = (long) r8
            long r6 = r6 << r4
            long r8 = r8 & r2
            long r6 = r6 | r8
            return r6
        L40:
            r6 = 0
            return r6
    }

    @Override // p154h1.a
    public final long w0(int r3, long r4, long r6) {
            r2 = this;
            r4 = 1
            if (r3 != r4) goto L3f
            O.D0 r3 = r2.f84093c
            O.D0 r4 = O.D0.Horizontal
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            if (r3 != r4) goto L17
            long r6 = r6 >> r5
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            goto L1d
        L17:
            long r6 = r6 & r0
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
        L1d:
            xh.o<java.lang.Object> r2 = r2.f84091a
            float r2 = r2.d(r6)
            r6 = 0
            if (r3 != r4) goto L28
            r4 = r2
            goto L29
        L28:
            r4 = r6
        L29:
            O.D0 r7 = O.D0.Vertical
            if (r3 != r7) goto L2e
            goto L2f
        L2e:
            r2 = r6
        L2f:
            int r3 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r3
            int r2 = java.lang.Float.floatToRawIntBits(r2)
            long r6 = (long) r2
            long r2 = r3 << r5
            long r4 = r6 & r0
            long r2 = r2 | r4
            return r2
        L3f:
            r2 = 0
            return r2
    }

    @Override // p154h1.a
    public final java.lang.Object z(long r1, long r3, kotlin.coroutines.Continuation<? super O1.s> r5) {
            r0 = this;
            O.D0 r1 = r0.f84093c
            O.D0 r2 = O.D0.Horizontal
            if (r1 != r2) goto Lb
            float r1 = O1.s.b(r3)
            goto Lf
        Lb:
            float r1 = O1.s.c(r3)
        Lf:
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r1)
            xh.J r0 = r0.f84092b
            r0.invoke(r2)
            O1.s r0 = new O1.s
            r0.<init>(r3)
            return r0
    }
}
