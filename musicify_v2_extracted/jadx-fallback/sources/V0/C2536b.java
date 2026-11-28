package V0;

/* JADX INFO: renamed from: V0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2536b implements V0.InterfaceC2557x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.graphics.Canvas f23214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.graphics.Rect f23215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.graphics.Rect f23216c;

    public C2536b() {
            r1 = this;
            r1.<init>()
            android.graphics.Canvas r0 = V0.C2537c.f23218a
            r1.f23214a = r0
            return
    }

    @Override // V0.InterfaceC2557x
    public final void a(float r1, float r2) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            r0.translate(r1, r2)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void b(float r1, float r2) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            r0.scale(r1, r2)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void c(float r1, float r2, float r3, float r4, V0.W r5) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            android.graphics.Paint r5 = r5.d()
            r0.drawRect(r1, r2, r3, r4, r5)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void d(float r1, float r2, float r3, float r4, float r5, float r6, boolean r7, V0.W r8) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            android.graphics.Paint r8 = r8.d()
            r0.drawArc(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void e(V0.O r9, long r10, long r12, long r14, long r16, V0.W r18) {
            r8 = this;
            android.graphics.Rect r0 = r8.f23215b
            if (r0 != 0) goto L12
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r8.f23215b = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r8.f23216c = r0
        L12:
            android.graphics.Canvas r0 = r8.f23214a
            android.graphics.Bitmap r9 = V0.C2542h.a(r9)
            android.graphics.Rect r1 = r8.f23215b
            kotlin.jvm.internal.l.d(r1)
            r2 = 32
            long r3 = r10 >> r2
            int r3 = (int) r3
            r1.left = r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r10 = r10 & r4
            int r10 = (int) r10
            r1.top = r10
            long r6 = r12 >> r2
            int r11 = (int) r6
            int r3 = r3 + r11
            r1.right = r3
            long r6 = r12 & r4
            int r11 = (int) r6
            int r10 = r10 + r11
            r1.bottom = r10
            kotlin.Unit r10 = kotlin.Unit.f62964a
            android.graphics.Rect r8 = r8.f23216c
            kotlin.jvm.internal.l.d(r8)
            long r10 = r14 >> r2
            int r10 = (int) r10
            r8.left = r10
            long r6 = r14 & r4
            int r11 = (int) r6
            r8.top = r11
            long r2 = r16 >> r2
            int r2 = (int) r2
            int r10 = r10 + r2
            r8.right = r10
            long r2 = r16 & r4
            int r10 = (int) r2
            int r11 = r11 + r10
            r8.bottom = r11
            android.graphics.Paint r10 = r18.d()
            r0.drawBitmap(r9, r1, r8, r10)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void f(float r1, float r2, float r3, float r4, int r5) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            if (r5 != 0) goto L7
            android.graphics.Region$Op r5 = android.graphics.Region.Op.DIFFERENCE
            goto L9
        L7:
            android.graphics.Region$Op r5 = android.graphics.Region.Op.INTERSECT
        L9:
            r0.clipRect(r1, r2, r3, r4, r5)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void g() {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            r0.restore()
            return
    }

    @Override // V0.InterfaceC2557x
    public final void h(V0.O r4, long r5, V0.W r7) {
            r3 = this;
            android.graphics.Canvas r3 = r3.f23214a
            android.graphics.Bitmap r4 = V0.C2542h.a(r4)
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            android.graphics.Paint r6 = r7.d()
            r3.drawBitmap(r4, r0, r5, r6)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void i() {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            r0.enableZ()
            return
    }

    @Override // V0.InterfaceC2557x
    public final void j(V0.X r2, int r3) {
            r1 = this;
            android.graphics.Canvas r1 = r1.f23214a
            boolean r0 = r2 instanceof V0.C2545k
            if (r0 == 0) goto L15
            V0.k r2 = (V0.C2545k) r2
            android.graphics.Path r2 = r2.f23283a
            if (r3 != 0) goto Lf
            android.graphics.Region$Op r3 = android.graphics.Region.Op.DIFFERENCE
            goto L11
        Lf:
            android.graphics.Region$Op r3 = android.graphics.Region.Op.INTERSECT
        L11:
            r1.clipPath(r2, r3)
            return
        L15:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Unable to obtain android.graphics.Path"
            r1.<init>(r2)
            throw r1
    }

    @Override // V0.InterfaceC2557x
    public final void k(float r1, float r2, float r3, float r4, float r5, float r6, V0.W r7) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            android.graphics.Paint r7 = r7.d()
            r0.drawRoundRect(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void l(long r7, long r9, V0.W r11) {
            r6 = this;
            android.graphics.Canvas r6 = r6.f23214a
            r0 = 32
            long r1 = r7 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r2
            int r7 = (int) r7
            float r8 = java.lang.Float.intBitsToFloat(r7)
            long r4 = r9 >> r0
            int r7 = (int) r4
            float r7 = java.lang.Float.intBitsToFloat(r7)
            long r9 = r9 & r2
            int r9 = (int) r9
            float r10 = java.lang.Float.intBitsToFloat(r9)
            android.graphics.Paint r11 = r11.d()
            r9 = r7
            r7 = r1
            r6.drawLine(r7, r8, r9, r10, r11)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void m(float r1) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            r0.rotate(r1)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void n(U0.d r8, V0.W r9) {
            r7 = this;
            android.graphics.Canvas r0 = r7.f23214a
            android.graphics.Paint r5 = r9.d()
            float r3 = r8.f21747c
            float r4 = r8.f21748d
            float r1 = r8.f21745a
            float r2 = r8.f21746b
            r6 = 31
            r0.saveLayer(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void o(V0.X r2, V0.W r3) {
            r1 = this;
            android.graphics.Canvas r1 = r1.f23214a
            boolean r0 = r2 instanceof V0.C2545k
            if (r0 == 0) goto L12
            V0.k r2 = (V0.C2545k) r2
            android.graphics.Path r2 = r2.f23283a
            android.graphics.Paint r3 = r3.d()
            r1.drawPath(r2, r3)
            return
        L12:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Unable to obtain android.graphics.Path"
            r1.<init>(r2)
            throw r1
    }

    @Override // V0.InterfaceC2557x
    public final void p() {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            r0.disableZ()
            return
    }

    @Override // V0.InterfaceC2557x
    public final void q(float[] r2) {
            r1 = this;
            boolean r0 = com.apple.android.music.library3.librarypin.p.k(r2)
            if (r0 != 0) goto L13
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            P0.o.n(r0, r2)
            android.graphics.Canvas r1 = r1.f23214a
            r1.concat(r0)
        L13:
            return
    }

    @Override // V0.InterfaceC2557x
    public final void save() {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            r0.save()
            return
    }

    @Override // V0.InterfaceC2557x
    public final void t(float r4, long r5, V0.W r7) {
            r3 = this;
            android.graphics.Canvas r3 = r3.f23214a
            r0 = 32
            long r0 = r5 >> r0
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r1
            int r5 = (int) r5
            float r5 = java.lang.Float.intBitsToFloat(r5)
            android.graphics.Paint r6 = r7.d()
            r3.drawCircle(r0, r5, r4, r6)
            return
    }

    @Override // V0.InterfaceC2557x
    public final void u(float r1, float r2, float r3, float r4, V0.W r5) {
            r0 = this;
            android.graphics.Canvas r0 = r0.f23214a
            android.graphics.Paint r5 = r5.d()
            r0.drawOval(r1, r2, r3, r4, r5)
            return
    }
}
