package V0;

/* JADX INFO: renamed from: V0.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2545k implements V0.X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Path f23283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.RectF f23284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f23285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.graphics.Matrix f23286d;

    public C2545k() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public /* synthetic */ C2545k(int r1) {
            r0 = this;
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
            r0.<init>(r1)
            return
    }

    public C2545k(android.graphics.Path r1) {
            r0 = this;
            r0.<init>()
            r0.f23283a = r1
            return
    }

    @Override // V0.X
    public final void A(U0.e r9, V0.X.a r10) {
            r8 = this;
            android.graphics.RectF r0 = r8.f23284b
            if (r0 != 0) goto Lb
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r8.f23284b = r0
        Lb:
            android.graphics.RectF r0 = r8.f23284b
            kotlin.jvm.internal.l.d(r0)
            float r1 = r9.f21749a
            float r2 = r9.f21750b
            float r3 = r9.f21751c
            float r4 = r9.f21752d
            r0.set(r1, r2, r3, r4)
            float[] r0 = r8.f23285c
            if (r0 != 0) goto L25
            r0 = 8
            float[] r0 = new float[r0]
            r8.f23285c = r0
        L25:
            float[] r0 = r8.f23285c
            kotlin.jvm.internal.l.d(r0)
            long r1 = r9.f21753e
            r3 = 32
            long r4 = r1 >> r3
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r5 = 0
            r0[r5] = r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r4
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 1
            r0[r2] = r1
            long r1 = r9.f21754f
            long r6 = r1 >> r3
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r7 = 2
            r0[r7] = r6
            long r1 = r1 & r4
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 3
            r0[r2] = r1
            long r1 = r9.f21755g
            long r6 = r1 >> r3
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r7 = 4
            r0[r7] = r6
            long r1 = r1 & r4
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 5
            r0[r2] = r1
            long r1 = r9.f21756h
            long r6 = r1 >> r3
            int r9 = (int) r6
            float r9 = java.lang.Float.intBitsToFloat(r9)
            r3 = 6
            r0[r3] = r9
            long r1 = r1 & r4
            int r9 = (int) r1
            float r9 = java.lang.Float.intBitsToFloat(r9)
            r1 = 7
            r0[r1] = r9
            android.graphics.RectF r9 = r8.f23284b
            kotlin.jvm.internal.l.d(r9)
            float[] r0 = r8.f23285c
            kotlin.jvm.internal.l.d(r0)
            android.graphics.Path$Direction r10 = V0.C2547m.b(r10)
            android.graphics.Path r8 = r8.f23283a
            r8.addRoundRect(r9, r0, r10)
            return
    }

    @Override // V0.X
    public final void C(long r5) {
            r4 = this;
            android.graphics.Matrix r0 = r4.f23286d
            if (r0 != 0) goto Lc
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r4.f23286d = r0
            goto L12
        Lc:
            kotlin.jvm.internal.l.d(r0)
            r0.reset()
        L12:
            android.graphics.Matrix r0 = r4.f23286d
            kotlin.jvm.internal.l.d(r0)
            r1 = 32
            long r1 = r5 >> r1
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            r0.setTranslate(r1, r5)
            android.graphics.Matrix r5 = r4.f23286d
            kotlin.jvm.internal.l.d(r5)
            android.graphics.Path r4 = r4.f23283a
            r4.transform(r5)
            return
    }

    @Override // V0.X
    public final void D(float r1, float r2, float r3, float r4) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.rQuadTo(r1, r2, r3, r4)
            return
    }

    @Override // V0.X
    public final void E(U0.d r5, V0.X.a r6) {
            r4 = this;
            float r0 = r5.f21745a
            boolean r0 = java.lang.Float.isNaN(r0)
            float r1 = r5.f21748d
            float r2 = r5.f21747c
            float r3 = r5.f21746b
            if (r0 != 0) goto L20
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 != 0) goto L20
            boolean r0 = java.lang.Float.isNaN(r2)
            if (r0 != 0) goto L20
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 == 0) goto L25
        L20:
            java.lang.String r0 = "Invalid rectangle, make sure no value is NaN"
            V0.C2547m.c(r0)
        L25:
            android.graphics.RectF r0 = r4.f23284b
            if (r0 != 0) goto L30
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r4.f23284b = r0
        L30:
            android.graphics.RectF r0 = r4.f23284b
            kotlin.jvm.internal.l.d(r0)
            float r5 = r5.f21745a
            r0.set(r5, r3, r2, r1)
            android.graphics.RectF r5 = r4.f23284b
            kotlin.jvm.internal.l.d(r5)
            android.graphics.Path$Direction r6 = V0.C2547m.b(r6)
            android.graphics.Path r4 = r4.f23283a
            r4.addRect(r5, r6)
            return
    }

    @Override // V0.X
    public final void G(U0.d r5, V0.X.a r6) {
            r4 = this;
            android.graphics.RectF r0 = r4.f23284b
            if (r0 != 0) goto Lb
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r4.f23284b = r0
        Lb:
            android.graphics.RectF r0 = r4.f23284b
            kotlin.jvm.internal.l.d(r0)
            float r1 = r5.f21747c
            float r2 = r5.f21748d
            float r3 = r5.f21745a
            float r5 = r5.f21746b
            r0.set(r3, r5, r1, r2)
            android.graphics.RectF r5 = r4.f23284b
            kotlin.jvm.internal.l.d(r5)
            android.graphics.Path$Direction r6 = V0.C2547m.b(r6)
            android.graphics.Path r4 = r4.f23283a
            r4.addOval(r5, r6)
            return
    }

    @Override // V0.X
    public final int I() {
            r1 = this;
            android.graphics.Path r1 = r1.f23283a
            android.graphics.Path$FillType r1 = r1.getFillType()
            android.graphics.Path$FillType r0 = android.graphics.Path.FillType.EVEN_ODD
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // V0.X
    public final void J(float r1, float r2) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.moveTo(r1, r2)
            return
    }

    @Override // V0.X
    public final void K(float r1, float r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.cubicTo(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // V0.X
    public final void L(float r1, float r2) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.rLineTo(r1, r2)
            return
    }

    @Override // V0.X
    public final void M(float r1, float r2) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.lineTo(r1, r2)
            return
    }

    public final U0.d a() {
            r4 = this;
            android.graphics.RectF r0 = r4.f23284b
            if (r0 != 0) goto Lb
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r4.f23284b = r0
        Lb:
            android.graphics.RectF r0 = r4.f23284b
            kotlin.jvm.internal.l.d(r0)
            android.graphics.Path r4 = r4.f23283a
            r1 = 1
            r4.computeBounds(r0, r1)
            U0.d r4 = new U0.d
            float r1 = r0.left
            float r2 = r0.top
            float r3 = r0.right
            float r0 = r0.bottom
            r4.<init>(r1, r2, r3, r0)
            return r4
    }

    public final boolean b(V0.X r3, V0.X r4, int r5) {
            r2 = this;
            if (r5 != 0) goto L5
            android.graphics.Path$Op r5 = android.graphics.Path.Op.DIFFERENCE
            goto L19
        L5:
            r0 = 1
            if (r5 != r0) goto Lb
            android.graphics.Path$Op r5 = android.graphics.Path.Op.INTERSECT
            goto L19
        Lb:
            r0 = 4
            if (r5 != r0) goto L11
            android.graphics.Path$Op r5 = android.graphics.Path.Op.REVERSE_DIFFERENCE
            goto L19
        L11:
            r0 = 2
            if (r5 != r0) goto L17
            android.graphics.Path$Op r5 = android.graphics.Path.Op.UNION
            goto L19
        L17:
            android.graphics.Path$Op r5 = android.graphics.Path.Op.XOR
        L19:
            boolean r0 = r3 instanceof V0.C2545k
            java.lang.String r1 = "Unable to obtain android.graphics.Path"
            if (r0 == 0) goto L38
            V0.k r3 = (V0.C2545k) r3
            android.graphics.Path r3 = r3.f23283a
            boolean r0 = r4 instanceof V0.C2545k
            if (r0 == 0) goto L32
            V0.k r4 = (V0.C2545k) r4
            android.graphics.Path r4 = r4.f23283a
            android.graphics.Path r2 = r2.f23283a
            boolean r2 = r2.op(r3, r4, r5)
            return r2
        L32:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>(r1)
            throw r2
        L38:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            r2.<init>(r1)
            throw r2
    }

    @Override // V0.X
    public final void close() {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.close()
            return
    }

    @Override // V0.X
    public final void reset() {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.reset()
            return
    }

    @Override // V0.X
    public final void t() {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.rewind()
            return
    }

    @Override // V0.X
    public final void u(float r1, float r2) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.rMoveTo(r1, r2)
            return
    }

    @Override // V0.X
    public final void v(float r1, float r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.rCubicTo(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // V0.X
    public final void w(float r1, float r2, float r3, float r4) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.quadTo(r1, r2, r3, r4)
            return
    }

    @Override // V0.X
    public final void x(float r1, float r2, float r3, float r4) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.rQuadTo(r1, r2, r3, r4)
            return
    }

    @Override // V0.X
    public final void y(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L6
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.EVEN_ODD
            goto L8
        L6:
            android.graphics.Path$FillType r2 = android.graphics.Path.FillType.WINDING
        L8:
            android.graphics.Path r1 = r1.f23283a
            r1.setFillType(r2)
            return
    }

    @Override // V0.X
    public final void z(float r1, float r2, float r3, float r4) {
            r0 = this;
            android.graphics.Path r0 = r0.f23283a
            r0.quadTo(r1, r2, r3, r4)
            return
    }
}
