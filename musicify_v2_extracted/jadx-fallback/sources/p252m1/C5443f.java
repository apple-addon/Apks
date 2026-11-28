package p252m1;

/* JADX INFO: renamed from: m1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5443f implements p252m1.InterfaceC5437c, p252m1.InterfaceC5440d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.C f64968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p252m1.InterfaceC5439d f64969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f64970c;

    public C5443f(p291o1.C r1, p252m1.InterfaceC5439d r2) {
            r0 = this;
            r0.<init>()
            r0.f64968a = r1
            r0.f64969b = r2
            return
    }

    @Override // O1.c
    public final float A1(float r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            float r0 = r0.getDensity()
            float r0 = r0 * r1
            return r0
    }

    @Override // O1.c
    public final long B(float r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            long r0 = r0.B(r1)
            return r0
    }

    @Override // O1.c
    public final long C(long r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            long r0 = r0.C(r1)
            return r0
    }

    @Override // p252m1.InterfaceC5440d0
    public final p252m1.InterfaceC5436b0 G0(int r7, int r8, java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> r9, p308oi.l<? super m1.y0.a, kotlin.Unit> r10) {
            r6 = this;
            r4 = 0
            o1.C r0 = r6.f64968a
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            m1.b0 r6 = r0.e2(r1, r2, r3, r4, r5)
            return r6
    }

    @Override // O1.c
    public final float H0(long r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            float r0 = r0.H0(r1)
            return r0
    }

    @Override // O1.c
    public final float K(long r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            float r0 = r0.K(r1)
            return r0
    }

    @Override // O1.c
    public final long U(float r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            long r0 = r0.U(r1)
            return r0
    }

    @Override // O1.c
    public final long U1(long r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            long r0 = r0.U1(r1)
            return r0
    }

    @Override // p252m1.InterfaceC5440d0
    public final p252m1.InterfaceC5436b0 e2(int r9, int r10, java.util.Map r11, androidx.compose.ui.platform.a.C0347a.c r12, p308oi.l r13) {
            r8 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r9 & r0
            if (r1 != 0) goto La
            r0 = r0 & r10
            if (r0 != 0) goto La
            goto L28
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Size("
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r1 = " x "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ") is out of range. Each dimension must be between 0 and 16777215."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            p234l1.a.b(r0)
        L28:
            m1.e r1 = new m1.e
            r7 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r1
    }

    @Override // O1.c
    public final float getDensity() {
            r0 = this;
            o1.C r0 = r0.f64968a
            float r0 = r0.getDensity()
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final O1.n getLayoutDirection() {
            r0 = this;
            o1.C r0 = r0.f64968a
            o1.E r0 = r0.f66708M
            O1.n r0 = r0.f66483c0
            return r0
    }

    @Override // p252m1.InterfaceC5474v
    public final boolean k0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // O1.c
    public final float q1(int r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            float r0 = r0.q1(r1)
            return r0
    }

    @Override // O1.c
    public final float r1(float r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            float r0 = r0.getDensity()
            float r1 = r1 / r0
            return r1
    }

    @Override // O1.c
    public final int x0(float r1) {
            r0 = this;
            o1.C r0 = r0.f64968a
            int r0 = r0.x0(r1)
            return r0
    }

    @Override // O1.c
    public final float y1() {
            r0 = this;
            o1.C r0 = r0.f64968a
            float r0 = r0.y1()
            return r0
    }
}
