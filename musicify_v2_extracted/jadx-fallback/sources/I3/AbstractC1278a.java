package I3;

/* JADX INFO: renamed from: I3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1278a extends p509z3.M {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f7012g = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final R3.L f7014f;

    public AbstractC1278a(R3.L r1) {
            r0 = this;
            r0.<init>()
            r0.f7014f = r1
            int r1 = r1.getLength()
            r0.f7013e = r1
            return
    }

    @Override // p509z3.M
    public final int a(boolean r6) {
            r5 = this;
            int r0 = r5.f7013e
            r1 = -1
            if (r0 != 0) goto L6
            goto L23
        L6:
            if (r6 == 0) goto Lf
            R3.L r0 = r5.f7014f
            int r0 = r0.getFirstIndex()
            goto L10
        Lf:
            r0 = 0
        L10:
            r2 = r5
            I3.v0 r2 = (I3.v0) r2
            z3.M[] r3 = r2.l
            r4 = r3[r0]
            boolean r4 = r4.p()
            if (r4 == 0) goto L24
            int r0 = r5.q(r0, r6)
            if (r0 != r1) goto L10
        L23:
            return r1
        L24:
            int[] r5 = r2.f7171k
            r5 = r5[r0]
            r0 = r3[r0]
            int r6 = r0.a(r6)
            int r6 = r6 + r5
            return r6
    }

    @Override // p509z3.M
    public final int b(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof android.util.Pair
            r1 = -1
            if (r0 != 0) goto L6
            goto L2b
        L6:
            android.util.Pair r4 = (android.util.Pair) r4
            java.lang.Object r0 = r4.first
            java.lang.Object r4 = r4.second
            I3.v0 r3 = (I3.v0) r3
            java.util.HashMap<java.lang.Object, java.lang.Integer> r2 = r3.f7173n
            java.lang.Object r0 = r2.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L1a
            r0 = r1
            goto L1e
        L1a:
            int r0 = r0.intValue()
        L1e:
            if (r0 != r1) goto L21
            goto L2b
        L21:
            z3.M[] r2 = r3.l
            r2 = r2[r0]
            int r4 = r2.b(r4)
            if (r4 != r1) goto L2c
        L2b:
            return r1
        L2c:
            int[] r3 = r3.f7170j
            r3 = r3[r0]
            int r3 = r3 + r4
            return r3
    }

    @Override // p509z3.M
    public final int c(boolean r7) {
            r6 = this;
            r0 = -1
            int r1 = r6.f7013e
            if (r1 != 0) goto L6
            goto L2d
        L6:
            R3.L r2 = r6.f7014f
            if (r7 == 0) goto Lf
            int r1 = r2.getLastIndex()
            goto L11
        Lf:
            int r1 = r1 + (-1)
        L11:
            r3 = r6
            I3.v0 r3 = (I3.v0) r3
            z3.M[] r4 = r3.l
            r5 = r4[r1]
            boolean r5 = r5.p()
            if (r5 == 0) goto L2e
            if (r7 == 0) goto L25
            int r1 = r2.getPreviousIndex(r1)
            goto L2b
        L25:
            if (r1 <= 0) goto L2a
            int r1 = r1 + (-1)
            goto L2b
        L2a:
            r1 = r0
        L2b:
            if (r1 != r0) goto L11
        L2d:
            return r0
        L2e:
            int[] r6 = r3.f7171k
            r6 = r6[r1]
            r0 = r4[r1]
            int r7 = r0.c(r7)
            int r7 = r7 + r6
            return r7
    }

    @Override // p509z3.M
    public final int e(int r8, int r9, boolean r10) {
            r7 = this;
            r0 = r7
            I3.v0 r0 = (I3.v0) r0
            int r1 = r8 + 1
            int[] r2 = r0.f7171k
            r3 = 0
            int r1 = C3.d0.e(r2, r1, r3, r3)
            r4 = r2[r1]
            z3.M[] r0 = r0.l
            r5 = r0[r1]
            int r8 = r8 - r4
            r6 = 2
            if (r9 != r6) goto L17
            goto L18
        L17:
            r3 = r9
        L18:
            int r8 = r5.e(r8, r3, r10)
            r3 = -1
            if (r8 == r3) goto L21
            int r4 = r4 + r8
            return r4
        L21:
            int r8 = r7.q(r1, r10)
        L25:
            if (r8 == r3) goto L34
            r1 = r0[r8]
            boolean r1 = r1.p()
            if (r1 == 0) goto L34
            int r8 = r7.q(r8, r10)
            goto L25
        L34:
            if (r8 == r3) goto L40
            r7 = r2[r8]
            r8 = r0[r8]
            int r8 = r8.a(r10)
            int r8 = r8 + r7
            return r8
        L40:
            if (r9 != r6) goto L47
            int r7 = r7.a(r10)
            return r7
        L47:
            return r3
    }

    @Override // p509z3.M
    public final z3.M.b f(int r5, z3.M.b r6, boolean r7) {
            r4 = this;
            I3.v0 r4 = (I3.v0) r4
            int r0 = r5 + 1
            r1 = 0
            int[] r2 = r4.f7170j
            int r0 = C3.d0.e(r2, r0, r1, r1)
            int[] r1 = r4.f7171k
            r1 = r1[r0]
            r2 = r2[r0]
            z3.M[] r3 = r4.l
            r3 = r3[r0]
            int r5 = r5 - r2
            r3.f(r5, r6, r7)
            int r5 = r6.f86506c
            int r5 = r5 + r1
            r6.f86506c = r5
            if (r7 == 0) goto L2f
            java.lang.Object[] r4 = r4.f7172m
            r4 = r4[r0]
            java.lang.Object r5 = r6.f86505b
            r5.getClass()
            android.util.Pair r4 = android.util.Pair.create(r4, r5)
            r6.f86505b = r4
        L2f:
            return r6
    }

    @Override // p509z3.M
    public final z3.M.b g(java.lang.Object r4, z3.M.b r5) {
            r3 = this;
            r0 = r4
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r1 = r0.first
            java.lang.Object r0 = r0.second
            I3.v0 r3 = (I3.v0) r3
            java.util.HashMap<java.lang.Object, java.lang.Integer> r2 = r3.f7173n
            java.lang.Object r1 = r2.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L15
            r1 = -1
            goto L19
        L15:
            int r1 = r1.intValue()
        L19:
            int[] r2 = r3.f7171k
            r2 = r2[r1]
            z3.M[] r3 = r3.l
            r3 = r3[r1]
            r3.g(r0, r5)
            int r3 = r5.f86506c
            int r3 = r3 + r2
            r5.f86506c = r3
            r5.f86505b = r4
            return r5
    }

    @Override // p509z3.M
    public final int k(int r8, int r9, boolean r10) {
            r7 = this;
            r0 = r7
            I3.v0 r0 = (I3.v0) r0
            int r1 = r8 + 1
            int[] r2 = r0.f7171k
            r3 = 0
            int r1 = C3.d0.e(r2, r1, r3, r3)
            r4 = r2[r1]
            z3.M[] r0 = r0.l
            r5 = r0[r1]
            int r8 = r8 - r4
            r6 = 2
            if (r9 != r6) goto L17
            goto L18
        L17:
            r3 = r9
        L18:
            int r8 = r5.k(r8, r3, r10)
            r3 = -1
            if (r8 == r3) goto L21
            int r4 = r4 + r8
            return r4
        L21:
            R3.L r8 = r7.f7014f
            if (r10 == 0) goto L2a
            int r1 = r8.getPreviousIndex(r1)
            goto L30
        L2a:
            if (r1 <= 0) goto L2f
        L2c:
            int r1 = r1 + (-1)
            goto L30
        L2f:
            r1 = r3
        L30:
            if (r1 == r3) goto L44
            r4 = r0[r1]
            boolean r4 = r4.p()
            if (r4 == 0) goto L44
            if (r10 == 0) goto L41
            int r1 = r8.getPreviousIndex(r1)
            goto L30
        L41:
            if (r1 <= 0) goto L2f
            goto L2c
        L44:
            if (r1 == r3) goto L50
            r7 = r2[r1]
            r8 = r0[r1]
            int r8 = r8.c(r10)
            int r8 = r8 + r7
            return r8
        L50:
            if (r9 != r6) goto L57
            int r7 = r7.c(r10)
            return r7
        L57:
            return r3
    }

    @Override // p509z3.M
    public final java.lang.Object l(int r4) {
            r3 = this;
            I3.v0 r3 = (I3.v0) r3
            int r0 = r4 + 1
            r1 = 0
            int[] r2 = r3.f7170j
            int r0 = C3.d0.e(r2, r0, r1, r1)
            r1 = r2[r0]
            z3.M[] r2 = r3.l
            r2 = r2[r0]
            int r4 = r4 - r1
            java.lang.Object r4 = r2.l(r4)
            java.lang.Object[] r3 = r3.f7172m
            r3 = r3[r0]
            android.util.Pair r3 = android.util.Pair.create(r3, r4)
            return r3
    }

    @Override // p509z3.M
    public final z3.M.d m(int r5, z3.M.d r6, long r7) {
            r4 = this;
            I3.v0 r4 = (I3.v0) r4
            int r0 = r5 + 1
            r1 = 0
            int[] r2 = r4.f7171k
            int r0 = C3.d0.e(r2, r0, r1, r1)
            r1 = r2[r0]
            int[] r2 = r4.f7170j
            r2 = r2[r0]
            z3.M[] r3 = r4.l
            r3 = r3[r0]
            int r5 = r5 - r1
            r3.m(r5, r6, r7)
            java.lang.Object[] r4 = r4.f7172m
            r4 = r4[r0]
            java.lang.Object r5 = z3.M.d.f86524r
            java.lang.Object r7 = r6.f86532a
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L28
            goto L2e
        L28:
            java.lang.Object r5 = r6.f86532a
            android.util.Pair r4 = android.util.Pair.create(r4, r5)
        L2e:
            r6.f86532a = r4
            int r4 = r6.f86545o
            int r4 = r4 + r2
            r6.f86545o = r4
            int r4 = r6.f86546p
            int r4 = r4 + r2
            r6.f86546p = r4
            return r6
    }

    public final int q(int r1, boolean r2) {
            r0 = this;
            if (r2 == 0) goto L9
            R3.L r0 = r0.f7014f
            int r0 = r0.getNextIndex(r1)
            return r0
        L9:
            int r0 = r0.f7013e
            int r0 = r0 + (-1)
            if (r1 >= r0) goto L12
            int r1 = r1 + 1
            return r1
        L12:
            r0 = -1
            return r0
    }
}
