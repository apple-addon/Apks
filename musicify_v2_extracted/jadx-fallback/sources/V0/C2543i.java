package V0;

/* JADX INFO: renamed from: V0.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2543i implements V0.W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Paint f23273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Shader f23275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V0.C2559z f23276d;

    public C2543i(android.graphics.Paint r1) {
            r0 = this;
            r0.<init>()
            r0.f23273a = r1
            r1 = 3
            r0.f23274b = r1
            return
    }

    @Override // V0.W
    public final long a() {
            r2 = this;
            android.graphics.Paint r2 = r2.f23273a
            int r2 = r2.getColor()
            long r0 = F3.m.c(r2)
            return r0
    }

    @Override // V0.W
    public final void b(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != 0) goto L5
            r2 = r0
            goto L6
        L5:
            r2 = 0
        L6:
            r2 = r2 ^ r0
            android.graphics.Paint r1 = r1.f23273a
            r1.setFilterBitmap(r2)
            return
    }

    @Override // V0.W
    public final void c(long r1) {
            r0 = this;
            int r1 = F3.m.L(r1)
            android.graphics.Paint r0 = r0.f23273a
            r0.setColor(r1)
            return
    }

    @Override // V0.W
    public final android.graphics.Paint d() {
            r0 = this;
            android.graphics.Paint r0 = r0.f23273a
            return r0
    }

    @Override // V0.W
    public final void e(int r2) {
            r1 = this;
            int r0 = r1.f23274b
            if (r0 != r2) goto L5
            return
        L5:
            r1.f23274b = r2
            android.graphics.BlendMode r2 = V0.C2535a.a(r2)
            android.graphics.Paint r1 = r1.f23273a
            r1.setBlendMode(r2)
            return
    }

    @Override // V0.W
    public final void f(android.graphics.Shader r1) {
            r0 = this;
            r0.f23275c = r1
            android.graphics.Paint r0 = r0.f23273a
            r0.setShader(r1)
            return
    }

    @Override // V0.W
    public final android.graphics.Shader g() {
            r0 = this;
            android.graphics.Shader r0 = r0.f23275c
            return r0
    }

    @Override // V0.W
    public final float getAlpha() {
            r1 = this;
            android.graphics.Paint r1 = r1.f23273a
            int r1 = r1.getAlpha()
            float r1 = (float) r1
            r0 = 1132396544(0x437f0000, float:255.0)
            float r1 = r1 / r0
            return r1
    }

    @Override // V0.W
    public final void h() {
            r1 = this;
            android.graphics.Paint r1 = r1.f23273a
            r0 = 1
            r1.setAntiAlias(r0)
            return
    }

    @Override // V0.W
    public final void i(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L6
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            goto L8
        L6:
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
        L8:
            android.graphics.Paint r1 = r1.f23273a
            r1.setStyle(r2)
            return
    }

    public final int j() {
            r2 = this;
            android.graphics.Paint r2 = r2.f23273a
            android.graphics.Paint$Cap r2 = r2.getStrokeCap()
            if (r2 != 0) goto La
            r2 = -1
            goto L12
        La:
            int[] r0 = V0.C2544j.a.f23278a
            int r2 = r2.ordinal()
            r2 = r0[r2]
        L12:
            r0 = 1
            if (r2 == r0) goto L1e
            r1 = 2
            if (r2 == r1) goto L1d
            r0 = 3
            if (r2 == r0) goto L1c
            goto L1e
        L1c:
            return r1
        L1d:
            return r0
        L1e:
            r2 = 0
            return r2
    }

    public final int k() {
            r2 = this;
            android.graphics.Paint r2 = r2.f23273a
            android.graphics.Paint$Join r2 = r2.getStrokeJoin()
            if (r2 != 0) goto La
            r2 = -1
            goto L12
        La:
            int[] r0 = V0.C2544j.a.f23279b
            int r2 = r2.ordinal()
            r2 = r0[r2]
        L12:
            r0 = 1
            if (r2 == r0) goto L1e
            r1 = 2
            if (r2 == r1) goto L1d
            r1 = 3
            if (r2 == r1) goto L1c
            goto L1e
        L1c:
            return r0
        L1d:
            return r1
        L1e:
            r2 = 0
            return r2
    }

    public final void l(V0.C2559z r1) {
            r0 = this;
            r0.f23276d = r1
            if (r1 == 0) goto L7
            android.graphics.ColorFilter r1 = r1.f23314a
            goto L8
        L7:
            r1 = 0
        L8:
            android.graphics.Paint r0 = r0.f23273a
            r0.setColorFilter(r1)
            return
    }

    public final void m(int r2) {
            r1 = this;
            r0 = 2
            if (r2 != r0) goto L6
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.SQUARE
            goto L13
        L6:
            r0 = 1
            if (r2 != r0) goto Lc
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.ROUND
            goto L13
        Lc:
            if (r2 != 0) goto L11
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
            goto L13
        L11:
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
        L13:
            android.graphics.Paint r1 = r1.f23273a
            r1.setStrokeCap(r2)
            return
    }

    public final void n(int r2) {
            r1 = this;
            if (r2 != 0) goto L5
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
            goto L13
        L5:
            r0 = 2
            if (r2 != r0) goto Lb
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.BEVEL
            goto L13
        Lb:
            r0 = 1
            if (r2 != r0) goto L11
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.ROUND
            goto L13
        L11:
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
        L13:
            android.graphics.Paint r1 = r1.f23273a
            r1.setStrokeJoin(r2)
            return
    }

    public final void o(float r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f23273a
            r0.setStrokeMiter(r1)
            return
    }

    public final void p(float r1) {
            r0 = this;
            android.graphics.Paint r0 = r0.f23273a
            r0.setStrokeWidth(r1)
            return
    }

    @Override // V0.W
    public final void r(float r3) {
            r2 = this;
            r0 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r0
            double r0 = (double) r3
            double r0 = java.lang.Math.rint(r0)
            float r3 = (float) r0
            int r3 = (int) r3
            android.graphics.Paint r2 = r2.f23273a
            r2.setAlpha(r3)
            return
    }
}
